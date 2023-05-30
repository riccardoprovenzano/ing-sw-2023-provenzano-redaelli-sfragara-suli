package softeng_gc10_My_Shelfie.Controller;

import softeng_gc10_My_Shelfie.Listener.ClientListener;
import softeng_gc10_My_Shelfie.Model.*;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class Match implements Serializable {
    //attributes
    public final Game model;
    private int numberOfPlayers;
    private final ArrayList<ClientListener> waitingListeners;
    private boolean someoneHasFinished;
    private boolean createGameLock;

    ExecutorService executor;

    //constructor
    public Match(Game model) {
        this.model = model;
        this.waitingListeners = new ArrayList<>();
        this.numberOfPlayers = 0;
        this.someoneHasFinished = false;
        executor = Executors.newSingleThreadExecutor();
    }

    //methods

    //game stages
    public boolean setupPlayer(String nickname, ClientListener clientListener) {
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
            model.getPlayers().get(0).setCouch();
            model.setTurn(model.getPlayers().get(0));
        }

        return true;
    }

    public void checkStartGame(){
        if(model.getPlayers().size() == numberOfPlayers){
            startGame();
        }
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

    private void startGame() {
        model.createGame(numberOfPlayers);
        linkListeners();
        model.sendToken();
        model.sendShelves();
        model.sendPersonalGoal();
        model.sendShared();
        model.sendBoard();
        model.setTurn(model.getTurn());


    }

    public boolean areYouFirst(String nickname){
        if(model.getPlayers().size()==0)
            return true;
        else
            return model.getPlayers().get(0).getNickname().equals(nickname);
    }

    public void linkListeners(){
        List<Player> players = model.getPlayers();
        for(ClientListener listener : waitingListeners){
            model.getGameBoard().addListener(listener);
            model.addListener(listener);
            for (Player player : players) {
                player.getPlayerShelf().addListener(listener);
                if (listener.getNickname().equals(player.getNickname())) {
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

    public void pickTiles(Coordinate coordinate, char dir, int num) {
        executor.submit(() -> model.popBoard(coordinate, dir, num));
    }

    public void insertInShelf(int column, int [] toBeInserted) {
        final Player playerTurn = model.getTurn();
        executor.submit(() -> {

            HashMap<Shared, ArrayList<Player>> shared = model.getSharedGoal();

            model.insertInShelf(column, toBeInserted, playerTurn);
            model.sendPersonalPoints(playerTurn);

            //create methods to check pattern e array loop
            for (Shared value : shared.keySet()) {
                checkSharedGoal(value);
            }

            if(!someoneHasFinished && playerTurn.getPlayerShelf().isFull()){ //winner found
                model.getTurn().addFinalPoints(1, PointsType.COMPLETESHELF);
                model.setEndPoint(model.getGameBoard().takeEndPoint());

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
            System.out.println("END EXECUTE");
        });
        System.out.println("END METHOD");
    }

    public void advanceTurn() {
        if(model.lastRound() && model.advanceTurn().isFirstPlayer()){
            model.endGame();
        }else{
            model.setTurn(model.advanceTurn());
        }

    }

    public void receiveChatMessage(String m, String nickname) {
        executor.submit(() -> model.receiveChatMessage(m,nickname));

    }

    private void checkSharedGoal(Shared shared){
        Player playerTurn = model.getTurn();
        if(!model.getPlayersShared(shared).contains(playerTurn)){
            if(shared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersShared(playerTurn, shared);
            }
        }
    }
    public void showChat(String nickname){
        executor.submit(() -> model.showChat(nickname));
    }
    public Player getTurn(){
        return model.getTurn();
    }

    public synchronized boolean isLocked() {
        if(!createGameLock){
            createGameLock = true;
            return false;
        }
        return true;
    }
}
