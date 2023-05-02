package Controller;

import Listener.ClientListener;
import Model.*;
import Model.CommonGoals.Coordinate;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Match implements Serializable {
    //attributes
    public final Game model;
    private int numberOfPlayers;
    private final ArrayList<ClientListener> waitingListeners;

    private boolean someoneHasFinished;


    //constructor
    public Match(Game model) {
        this.model = model;
        this.waitingListeners = new ArrayList<>();
        this.numberOfPlayers = 0;
        this.someoneHasFinished = false;
    }

    //methods

    //game stages
    public boolean setupPlayer(String nickname, ClientListener clientListener) throws IOException {
        if(checkExistingPlayer(nickname))
            return false;
        waitingListeners.add(clientListener);
        int randLine;
        do{
            randLine = (int) (Math.random() * 12);
            }while(model.getPIndex().contains(randLine));
        model.setPIndex(randLine);
        Player player = new Player(nickname, randLine);
        model.addPlayer(player);
        if(model.getPlayers().size() == 1){
            model.getPlayers().get(0).setFirstPlayer();
            model.setTurn(model.getPlayers().get(0));   
        }
        if(model.getPlayers().size() == numberOfPlayers){
            startGame();
        }
        return true;
    }
    public boolean checkExistingPlayer(String nickname){
        for(Player p : model.getPlayers()) {
            if(p.getNickname().equals(nickname))
                return true;
        }
        return false;
    }

    public int getNumberOfPlayers()
    {
        return numberOfPlayers;
    }

    private void startGame() throws RemoteException {
        model.createGame(numberOfPlayers);
        linkListeners();
        model.sendToken();
        model.sendBoard();
        model.sendPersonalGoal();
        model.sendShared();
        model.setTurn(model.getTurn());
    }

    public boolean areYouFirst(String nickname){
        return model.getPlayers().get(0).getNickname().equals(nickname);
    }

    public void linkListeners(){
        List<Player> players = model.getPlayers();
        for(ClientListener listener : waitingListeners){
            model.getGameBoard().addListener(listener);
            model.addListener(listener);
            for (Player player : players) {
                if (listener.getNickname().equals(player.getNickname())) {
                    player.getPlayerShelf().addListener(listener);
                    player.addListener(listener);
                }

            }
        }
    }

    public void setupMatch(int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
    }

    public boolean isGameCreated(){
        return numberOfPlayers != 0;
    }

    public void pickTiles(Coordinate coordinate, char dir, int num) throws RemoteException, InsufficientResourcesException {
         model.popBoard(coordinate, dir, num);
    }

    public void insertInShelf(int column, int [] toBeInserted) throws InsufficientResourcesException, RemoteException {
        Player playerTurn = model.getTurn();
        HashMap<Shared, ArrayList<Player>> shared = model.getSharedGoal();

        playerTurn.getPlayerShelf().insert(column, toBeInserted, model.getSelectedTile());
        model.sendPersonalPoints(playerTurn);

        //create methods to check pattern e array loop
        for (Shared value : shared.keySet()) {
            checkSharedGoal(value);
        }

        if(!someoneHasFinished && playerTurn.getPlayerShelf().isFull()){ //winner found
            model.getTurn().addFinalPoints(1, PointsType.COMPLETESHELF);
            model.getTurn().getPlayerShelf().setEndPoint(model.getGameBoard().takeEndPoint());

            model.setLastRound();
            someoneHasFinished = true;
        }

        if(model.lastRound() && model.advanceTurn().isFirstPlayer()) {
            for(Player player : model.getPlayers()){ //controls all personal goals and updates the score
                int personalPoints = player.getPersonalGoal().matchingTile(player.getPlayerShelf());
                player.addFinalPoints(personalPoints, PointsType.PERSONAL);
                int adjacentPoints = player.getPlayerShelf().assignPoints();
                player.addFinalPoints(adjacentPoints, PointsType.ADJACENT);
            }
            //model.endGame(); //game ends
        }


    }

    public void advanceTurn() throws RemoteException {
        if(model.lastRound() && model.advanceTurn().isFirstPlayer()){
            model.endGame();
        }else{
            model.setTurn(model.advanceTurn());
        }

    }

    public void receiveChatMessage(String m, String nickname) throws RemoteException {
        model.receiveChatMessage(m,nickname);
    }

    private void checkSharedGoal(Shared shared) throws RemoteException {
        Player playerTurn = model.getTurn();
        if(!model.getPlayersShared(shared).contains(playerTurn)){
            if(shared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersShared(playerTurn, shared);
            }
        }
    }
    public String showChat(){
        return model.showChat();
    }
    public Player getTurn(){
        return model.getTurn();
    }

}
