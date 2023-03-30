
package Controller;

import Model.Game;
import Model.Player;
import Model.Shared;

import javax.naming.InsufficientResourcesException;

//riempire la board quando non ci sono tessere adiacenti
public class Match {
    //attributes
    public final Game model;

    //constructor
    public Match(Game model) {
        this.model = model;
    }

    //methods
    public boolean turn(Events evt) {
        return true;
    }
    //fasi del gioco
    public void setupPlayer(String nickname) {
        Player player = new Player(nickname, false);
        model.addPlayer(player);
        //model.setTurn(model.getPlayers().get(0));
    }
    public void setupMatch(int numberOfPlayer) {
        model.startGame(numberOfPlayer);
    }
    public void pickTiles(int... coord) {
        model.popBoard(coord);
    }

    public boolean insertInShelf(int column, Model.Tile[] toBeInserted) throws InsufficientResourcesException {
        Player turn = model.getTurn();
        Shared firstShared = model.getFirstOne();
        Shared secondShared = model.getSecondOne();

        turn.getPlayerShelf().insert(column, toBeInserted); //inserire tessere nella shelf
        if(!model.getPlayersFirstShared().contains(turn)){ //controlla il primo obiettivo comune e aggiorna punteggio
            if(firstShared.checkPattern(turn.getPlayerShelf())){
                model.addPlayersFirstShared(turn);
                turn.addPoints(model.getPoints()); //gestire punteggio obiettivi comuni
            }
        }

        if(!model.getPlayersSecondShared().contains(turn)){ //controlla secondo obiettivo comune e aggiorna punteggio
            if(secondShared.checkPattern(turn.getPlayerShelf())){
                model.addPlayersSecondShared(turn);
                turn.addPoints(model.getPoints());
            }
        }
        if(turn.getPlayerShelf().isFull() && !model.getWinner()){ //vincitore trovato
            model.getTurn().addPoints(1);
            model.setWinner(true);
        }
        if(!model.getWinner() || !model.advanceTurn().getFirstPlayer()){ //prossimo giocatore, se c'è un vincitore fermati al primo giocatore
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
