package Model;

import java.util.*;

public class Game {
    public final int MAX_PLAYERS = 4;
    public final int MIN_PLAYERS = 2;
    private List<Player> players;
    private Bag sachet;
    private Board gameBoard;
    private Player turn;
    private Shared[] cGoal;

    public Player getTurn() {};
    public int numPlayers() {};
    public void update()    {};
}
