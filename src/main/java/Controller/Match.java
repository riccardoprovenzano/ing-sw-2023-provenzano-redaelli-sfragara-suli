package Controller;

import Model.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;


public class Match {
    //attributes
    public final Game model;
    private int numberOfPlayers;



    //constructor
    public Match(Game model) {

        this.model = model;

    }

    //methods

    //fasi del gioco
    public void setupPlayer(String nickname) throws IOException {
        //random number
        Player player = new Player(nickname, 0);
        model.addPlayer(player);
        if(model.getPlayers().size() == 1){
            model.getPlayers().get(0).setFirstPlayer();
            model.setTurn(model.getPlayers().get(0));   
        }
        if(model.getPlayers().size() == numberOfPlayers){
            model.startGame(numberOfPlayers);
        }
    }

    public void setupMatch(int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
    }

    public void pickTiles(Coordinate coordinate, char dir, int num) {
         model.popBoard(coordinate, dir, num);
    }

    public void insertInShelf(int column, int [] toBeInserted) throws Exception {
        Player playerTurn = model.getTurn();
        HashMap<Shared, ArrayList<Player>> shared = model.getSharedGoal();

        playerTurn.getPlayerShelf().insert(column, toBeInserted, model.getSelectedTile());

        //crea metodo per controllo pattern e ciclo array
        for (Shared value : shared.keySet()) {
            checkSharedGoal(value);
        }

        if(playerTurn.getPlayerShelf().isFull() && model.lastRound()){ //vincitore trovato
            model.getTurn().addPoints(1);
            model.setLastRound();
        }
        if(model.lastRound() || !model.advanceTurn().isFirstPlayer()){ //prossimo giocatore, se c'è un vincitore fermati al primo giocatore
            model.setTurn(model.advanceTurn());
        }else{
            for(Player player : model.getPlayers()){ //controllo tutti gli obiettivi personali e aggiorno il punteggio
                int points = player.getPersonalGoal().matchingTile(model.getTurn().getPlayerShelf());
                points += player.getPlayerShelf().assignPoints();
                player.addPoints(points);
            }
            model.endGame(); //termina gioco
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

}
