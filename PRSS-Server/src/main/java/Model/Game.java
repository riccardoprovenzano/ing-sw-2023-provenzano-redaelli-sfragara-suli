
package Model;
//observable

import java.util.*;

public class Game {
    public final int MAX_PLAYERS = 4;
    private final List<Player> players;
    private Board gameBoard;
    private Player turn;
    private final Shared[] allCGoal;
    private final Shared[] cGoal;
    private ArrayList<Player> playersFirstShared;
    private ArrayList<Player> playersSecondShared;

    private boolean winner;


    public Game(){
        players = new ArrayList<>();
        playersFirstShared = new ArrayList<>();
        playersSecondShared = new ArrayList<>();
        winner = false;
    }

    public void endGame(){
        //stabilire il vincitore
    }
    public void startGame(int numOfPlayers){
        this.gameBoard = new Board(numOfPlayers);
        //anche per punteggi obiettivi comuni
    }
    public Player getTurn() {
        return turn;
    }

    public List<Player> getPlayers(){
        return players;
    }

    public void popBoard(int...coordinates){

        this.gameBoard.pop(coordinates);
    }

    public Shared getFirstOne(){
        return this.cGoal[0];
    }

    public Shared getSecondOne(){
        return this.cGoal[1];
    }
    public Player advanceTurn(){ //proposta: ritorna il giocatore successivo
        //se è l'ultimo giocatore della lista ricomincio dal primo
        if(players.indexOf(getTurn()) == numPlayers()-1)
            return players.get(0);
        else
            return players.get(players.indexOf(getTurn())+1);
    }
    public void setTurn(Player player){
        this.turn = player;
    }
    public int numPlayers() {
        return players.size();
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }
    public void update() {

    }

    public ArrayList<Player> getPlayersFirstShared(){
        return this.playersFirstShared;
    }
    public void addPlayersFirstShared(Player player){
        this.playersFirstShared.add(player);
        player.addPoints(cGoal[0].getPoints(playersFirstShared.indexOf(player)));
    }
    public ArrayList<Player> getPlayersSecondShared(){
        return this.playersSecondShared;
    }
    public void addPlayersSecondShared(Player player){
        this.playersSecondShared.add(player);
        player.addPoints(cGoal[1].getPoints(playersSecondShared.indexOf(player)));
    }
    public boolean getWinner(){
        return winner;
    }
    public void setWinner(boolean winner){
        this.winner = winner;
    }
}
