
package Model;
//observable

import java.util.*;

public class Game {
    private final List<Player> players;
    private Board gameBoard;
    private Player turn;
    private Shared[] allCGoal;
    private Shared[] cGoal;
    private ArrayList<Player>[] playersShared;
    private boolean lastRound;
    private Player winner;
    private ArrayList<Integer> pIndex;


    public Game(){
        players = new ArrayList<>();
        playersShared = new ArrayList[2];
        playersShared[0] = new ArrayList<Player>();
        playersShared[1] = new ArrayList<Player>();
        lastRound = false;
        winner = null;
        pIndex = new ArrayList<Integer>();
    }

    public void startGame(int numOfPlayers){
        this.gameBoard = new Board(numOfPlayers);
        cGoal = new Shared[2];
        allCGoal = new Shared[12];
        allCGoal[0] = new CornersPattern(numOfPlayers);
        allCGoal[1] = new DiagonalPattern(numOfPlayers);
        allCGoal[2] = new EightTilesPattern(numOfPlayers);
        allCGoal[3] = new ScalePattern(numOfPlayers);
        allCGoal[4] = new SquarePattern(numOfPlayers);
        allCGoal[5] = new VerticalHorizontalPattern(PatternType.VH_2TILES,numOfPlayers);
        allCGoal[6] = new VerticalHorizontalPattern(PatternType.VH_4TILES,numOfPlayers);
        allCGoal[7] = new LinearPatterns(3,3,'v',numOfPlayers);
        allCGoal[8] = new LinearPatterns(6,2,'v',numOfPlayers);
        allCGoal[9] = new LinearPatterns(3,4,'h',numOfPlayers);
        allCGoal[10] = new LinearPatterns(5,2,'h',numOfPlayers);
        allCGoal[11] = new ChessBoardPattern(numOfPlayers);
        int index1 = (int) (Math.random() * cGoal.length);
        int index2;
        do{
            index2 = (int) (Math.random() * cGoal.length);
        }while(index1 != index2);
        cGoal[0] = allCGoal[index1];
        cGoal[1] = allCGoal[index2];

        //istanzia personal Goal (Alba)

    }

    public void endGame(){
        winner();
    }

    public Player getTurn() {
        return turn;
    }

    public List<Player> getPlayers(){
        return players;
    }

    public Shared[] getSharedGoal(){
        return this.cGoal;
    }

    public int numPlayers() {
        return players.size();
    }

    public boolean lastRound(){
        return lastRound;
    }

    public void setLastRound(){
        this.lastRound = true;
    }

    public void popBoard(int...coordinates){
        this.gameBoard.pop(coordinates);
    }

    public ArrayList<Player>[] getPlayersShared(){
        return this.playersShared;
    }

    public void addPlayersShared(Player player, int index){
        this.playersShared[index].add(player);
        player.addPoints(cGoal[0].getPoints(playersShared[index].indexOf(player)));
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }

    public Player advanceTurn(){
        //se è l'ultimo giocatore della lista ricomincio dal primo
        if(players.indexOf(getTurn()) == numPlayers()-1)
            return players.get(0);
        else
            return players.get(players.indexOf(getTurn())+1);
    }

    public void setTurn(Player player){
        this.turn = player;
    }

    public void winner(){
        this.winner = players.get(0);
        for(Player player: players){
            if(player.getPoints()>=winner.getPoints()){
                this.winner=player;
            }
        }
    }

    public Player getWinner(){
        return this.winner;
    }

    public ArrayList<Integer> getpIndex(){
        return pIndex;
    }

    public void setpIndex(int Index){
        pIndex.add(Index);
    }

}
