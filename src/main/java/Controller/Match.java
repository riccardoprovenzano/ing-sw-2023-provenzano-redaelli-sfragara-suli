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
    private ArrayList<ClientListener> waitingListeners;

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
        model.sendBoard();
        model.sendPersonalGoal();
        model.sendShared();
        model.setTurn(model.getTurn());
    }

    public boolean areYouFirst(String nickname){
        if(model.getPlayers().get(0).getNickname().equals(nickname))
            return true;
        return false;
    }

    public void linkListeners(){
        List<Player> players = model.getPlayers();
        for(ClientListener listener : waitingListeners){
            model.getGameBoard().addListener(listener);
            model.addListener(listener);
            for(int i=0; i<players.size(); i++){
                if(listener.getNickname().equals(players.get(i).getNickname())) {
                    players.get(i).getPlayerShelf().addListener(listener);
                    players.get(i).addListener(listener);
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

        //create methods to check pattern e array loop
        for (Shared value : shared.keySet()) {
            checkSharedGoal(value);
        }

        if(!someoneHasFinished && playerTurn.getPlayerShelf().isFull()){ //winner found
            model.getTurn().addPoints(1);
            System.out.println("sono qui " +playerTurn.getNickname() +" "+ playerTurn.getPoints());

            model.setLastRound();
            someoneHasFinished = true;
        }

        if(model.lastRound() && model.advanceTurn().isFirstPlayer()) {
            for(Player player : model.getPlayers()){ //controls all personal goals and updates the score
                int points = player.getPersonalGoal().matchingTile(player.getPlayerShelf());
                points += player.getPlayerShelf().assignPoints();
                player.addPoints(points);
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

    private void checkSharedGoal(Shared shared) throws RemoteException {
        Player playerTurn = model.getTurn();
        if(!model.getPlayersShared(shared).contains(playerTurn)){
            if(shared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersShared(playerTurn, shared);
            }
        }
    }

    public Player getTurn(){
        return model.getTurn();
    }

}
