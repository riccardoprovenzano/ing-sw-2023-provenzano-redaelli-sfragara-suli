package Controller;

import Model.Game;
import Model.Player;
import Model.Shared;
import Model.Tile;
import Network.*;

import java.io.IOException;


public class Match {
    //attributes
    public final Game model;
    private int numberOfPlayers;


    //constructor
    public Match(Game model) {

        this.model = model;

    }

    public Game getModel(){
        return this.model;
    }

    //methods
    public void update( Message event) throws Exception {
        //in base a evento chiamo funzioni
        if (event instanceof CreateLobby) {
            if(event.getEvent().equals(Events.INSERT_NUM_PLAYERS)){
                setupMatch(((CreateLobby) event).getNumOfPlayers());
            }
        } else if (event instanceof StringMessage) {
            if(event.getEvent().equals(Events.INSERT_NICKNAME)){
                setupPlayer(((StringMessage) event).getMessage());
            }
        } else if (event instanceof RequestPickTiles) {
            if(event.getEvent().equals(Events.PICK_TILES)){
                pickTiles(((RequestPickTiles) event).getPicked());
            }

        } else if (event instanceof InsertionRequest) {
            if(event.getEvent().equals(Events.INSERT_TILES)){
                insertInShelf(((InsertionRequest) event).getColumn(), ((InsertionRequest) event).getSortedTiles());
            }
        } else {
            System.err.println("error input");
        }
    }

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

    private void setupMatch(int numberOfPlayers) {
        this.numberOfPlayers = numberOfPlayers;
    }

    public void pickTiles(int... coord) {
         model.popBoard(coord);
    }

    public void insertInShelf(int column, Tile... toBeInserted) throws Exception {
        Player playerTurn = model.getTurn();
        Shared [] shared = model.getSharedGoal();

        playerTurn.getPlayerShelf().insert(column, toBeInserted);

        //crea metodo per controllo pattern e ciclo array
        for(int i = 0; i<shared.length; i++){
            checkSharedGoal(shared[i],i);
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

    private void checkSharedGoal(Shared shared, int index){
        Player playerTurn = model.getTurn();
        if(!model.getPlayersShared(index).contains(playerTurn)){
            if(shared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersShared(playerTurn, index);
            }
        }
    }

}
