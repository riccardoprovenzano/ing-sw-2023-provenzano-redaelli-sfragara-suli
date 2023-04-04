package Controller;

import Model.Game;
import Model.Player;
import Model.Shared;
import Model.Tile;
import Network.*;

import javax.naming.InsufficientResourcesException;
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
    public void update(Message event) throws Exception {
        //in base a evento chiamo funzioni

        if (event instanceof CreateLobby) {
            setupMatch(((CreateLobby) event).getNumOfPlayers());
        } else if (event instanceof StringMessage) {
            setupPlayer(((StringMessage) event).getMessage());
        } else if (event instanceof RequestPickTiles) {
            pickTiles(((RequestPickTiles) event).getPicked());
        } else if (event instanceof InsertionRequest) {
            insertInShelf(((InsertionRequest) event).getColumn(), ((InsertionRequest) event).getSortedTiles());
        } else {
            throw new Exception("error input");
        }
    }

    //fasi del gioco
    public void setupPlayer(String nickname) throws IOException {

        int numLines = 12;
        int randomIndex;
        do {
            randomIndex = (int) (Math.random() * numLines) + 1;
        }while(model.getpIndex().contains(randomIndex));
        model.setpIndex(randomIndex);

        Player player = new Player(nickname,randomIndex); //gives it as a parameter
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

    public boolean insertInShelf(int column, Tile... toBeInserted) throws InsufficientResourcesException {
        Player playerTurn = model.getTurn();
        Shared [] shared = model.getSharedGoal();

        playerTurn.getPlayerShelf().insert(column, toBeInserted);

        //crea metodo per controllo pattern e ciclo array
        for(int i = 0; i<shared.length; i++){
            checkSharedGoal(shared[i],i);
        }

        if(playerTurn.getPlayerShelf().isFull() && !model.lastRound()){ //vincitore trovato
            model.getTurn().addPoints(1);
            model.setLastRound();
        }
        if(!model.lastRound() || !model.advanceTurn().isFirstPlayer()){ //prossimo giocatore, se c'è un vincitore fermati al primo giocatore
            model.setTurn(model.advanceTurn());
        }else{
            for(Player player : model.getPlayers()){ //controllo tutti gli obiettivi personali e aggiorno il punteggio
                int points = player.getPersonalGoal().matchingTile(model.getTurn().getPlayerShelf());
                points += player.getPlayerShelf().assignPoints();
                player.addPoints(points);
            }
            model.endGame(); //termina gioco
        }
        return true;
    }

    private void checkSharedGoal(Shared shared, int index){
        Player playerTurn = model.getTurn();
        if(!model.getPlayersShared()[index].contains(playerTurn)){
            if(shared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersShared(playerTurn, index);
            }
        }
    }

}