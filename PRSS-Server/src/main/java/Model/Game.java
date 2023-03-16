package Model;

import java.util.*;

public class Game {
    public final int MAX_PLAYERS = 4;
    private List<Player> players;
    private Bag bag;
    private Board gameBoard;
    private Player turn;
    private Shared[] cGoal;

    public Game(Board gameBoard, Bag bag, List<Player> players){
        this.gameBoard = gameBoard;
        this.bag = bag;
        this.players = players;
    }
    public Player getTurn() {
        return turn;
    };
    public int numPlayers() {
        return players.size();
    };
    public void update() {

    };


}
