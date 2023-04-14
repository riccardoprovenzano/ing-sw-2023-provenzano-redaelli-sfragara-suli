package Controller;

import Listener.BoardListener;
import Listener.ClientListener;
import Model.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;


public class Match {
    //attributes
    public final Game model;
    private int numberOfPlayers;

    private ArrayList<ClientListener> listeners;


    //constructor
    public Match(Game model) {

        this.model = model;
        this.listeners = new ArrayList<>();

    }

    //methods

    //game stages
    public void setupPlayer(String nickname, ClientListener clientListener) throws IOException {
        listeners.add(clientListener);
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
            model.startGame(numberOfPlayers);
            linkListeners();
            model.sendBoard();
        }
    }

    public void linkListeners(){
        for(ClientListener clientL : listeners){
            addListenerToBoard(clientL);
        }
        //e tutti gli altri listener
    }

    public void setupMatch(int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
    }

    public void addListenerToBoard(ClientListener listener){
        model.getGameBoard().addListener(listener);
    }

    public void pickTiles(Coordinate coordinate, char dir, int num) {
         model.popBoard(coordinate, dir, num);
    }

    public void insertInShelf(int column, int [] toBeInserted) throws Exception {
        Player playerTurn = model.getTurn();
        HashMap<Shared, ArrayList<Player>> shared = model.getSharedGoal();

        playerTurn.getPlayerShelf().insert(column, toBeInserted, model.getSelectedTile());

        //create methods to check pattern e array loop
        for (Shared value : shared.keySet()) {
            checkSharedGoal(value);
        }

        if(playerTurn.getPlayerShelf().isFull() && model.lastRound()){ //winner found
            model.getTurn().addPoints(1);
            model.setLastRound();
        }
        if(model.lastRound() || !model.advanceTurn().isFirstPlayer()){ //next player, if there's a winner it stops at first player
            model.setTurn(model.advanceTurn());
        }else{
            for(Player player : model.getPlayers()){ //controls all personal goals and updates the score
                int points = player.getPersonalGoal().matchingTile(model.getTurn().getPlayerShelf());
                points += player.getPlayerShelf().assignPoints();
                player.addPoints(points);
            }
            model.endGame(); //game ends
        }

    }

    private void checkSharedGoal(Shared shared){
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
