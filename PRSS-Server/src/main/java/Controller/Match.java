
package Controller;

import Model.Game;
import Model.Player;
import Model.Shared;
import Model.Tile;
import network.CreateLobby;

import javax.naming.InsufficientResourcesException;


public class Match {
    //attributes
    public final Game model;
    private int numberOfPlayers;

    //constructor
    public Match(Game model) {
        this.model = model;
    }

    //methods
    public void update(Message event) {
        //in base a evento chiamo funzioni
        if (event instanceof CreateLobby){
                    setupMatch(event.getNumOfPlayer());
        }
    }

    //fasi del gioco
    public void setupPlayer(String nickname) {
        Player player = new Player(nickname, false);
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
        Shared firstShared = model.getFirstOne();
        Shared secondShared = model.getSecondOne();

        playerTurn.getPlayerShelf().insert(column, toBeInserted); //inserire tessere nella shelf
        //crea metodo per controllo pattern e ciclo array
        if(!model.getPlayersFirstShared().contains(playerTurn)){ //controlla il primo obiettivo comune e aggiorna punteggio
            if(firstShared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersFirstShared(playerTurn);
            }
        }

        if(!model.getPlayersSecondShared().contains(playerTurn)){ //controlla secondo obiettivo comune e aggiorna punteggio
            if(secondShared.checkPattern(playerTurn.getPlayerShelf())){
                model.addPlayersSecondShared(playerTurn);
            }
        }
        if(playerTurn.getPlayerShelf().isFull() && !model.lastRound()){ //vincitore trovato
            model.getTurn().addPoints(1);
            model.setLastRound();
        }
        if(!model.lastRound() || !model.advanceTurn().getFirstPlayer()){ //prossimo giocatore, se c'è un vincitore fermati al primo giocatore
            model.setTurn(model.advanceTurn());
        }else{
            for(Player player : model.getPlayers()){ //controllo tutti gli obiettivi personali e aggiorno il punteggio
                int points = player.getPersonalGoal().matchingTile(model.getTurn().getPlayerShelf());
                player.addPoints(points);
            }
            model.endGame(); //termina gioco
        }
        return true;
    }

    public Game getModel(){
        return this.model;
    }

}
