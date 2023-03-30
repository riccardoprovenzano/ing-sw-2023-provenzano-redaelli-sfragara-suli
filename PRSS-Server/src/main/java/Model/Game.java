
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

   /* public Game(Board gameBoard, List<Player> players){
        this.gameBoard = gameBoard;
        this.players = players;
        for (Player player : players) {
            if (player.getFirstPlayer()) {
                turn = player;
                break;
            }
        }
        cGoal = new Shared[2];
        allCGoal = new Shared[12];
        allCGoal[0] = new CornersPattern();
        allCGoal[1] = new DiagonalPattern();
        allCGoal[2] = new EightTilesPattern();
        allCGoal[3] = new ScalePattern();
        allCGoal[4] = new SquarePattern();
        allCGoal[5] = new VerticalHorizontalPattern(PatternType.VH_2TILES);
        allCGoal[6] = new VerticalHorizontalPattern(PatternType.VH_4TILES);
        allCGoal[7] = new LinearPatterns(3,3,'v');
        allCGoal[8] = new LinearPatterns(6,2,'v');
        allCGoal[9] = new LinearPatterns(3,4,'h');
        allCGoal[10] = new LinearPatterns(5,2,'h');
        allCGoal[11] = new ChessBoardPattern();
        int index1 = (int) (Math.random() * cGoal.length);
        int index2;
        do{
            index2 = (int) (Math.random() * cGoal.length);
        }while(index1 != index2);
        cGoal[0] = allCGoal[index1];
        cGoal[1] = allCGoal[index2];
        playersFirstShared = new ArrayList<>();
        playersSecondShared = new ArrayList<>();
        winner = false;
    } */
    public Game(){
        players = new ArrayList<>();
        cGoal = new Shared[2];
        allCGoal = new Shared[12];
        allCGoal[0] = new CornersPattern();
        allCGoal[1] = new DiagonalPattern();
        allCGoal[2] = new EightTilesPattern();
        allCGoal[3] = new ScalePattern();
        allCGoal[4] = new SquarePattern();
        allCGoal[5] = new VerticalHorizontalPattern(PatternType.VH_2TILES);
        allCGoal[6] = new VerticalHorizontalPattern(PatternType.VH_4TILES);
        allCGoal[7] = new LinearPatterns(3,3,'v');
        allCGoal[8] = new LinearPatterns(6,2,'v');
        allCGoal[9] = new LinearPatterns(3,4,'h');
        allCGoal[10] = new LinearPatterns(5,2,'h');
        allCGoal[11] = new ChessBoardPattern();
        int index1 = (int) (Math.random() * cGoal.length);
        int index2;
        do{
            index2 = (int) (Math.random() * cGoal.length);
        }while(index1 != index2);
        cGoal[0] = allCGoal[index1];
        cGoal[1] = allCGoal[index2];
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
    }
    public ArrayList<Player> getPlayersSecondShared(){
        return this.playersSecondShared;
    }
    public void addPlayersSecondShared(Player player){
        this.playersSecondShared.add(player);
    }
    public boolean getWinner(){
        return winner;
    }
    public void setWinner(boolean winner){
        this.winner = winner;
    }
}
