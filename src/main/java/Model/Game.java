
package Model;
//observable

import java.util.*;

public class Game {

    //public final int MAX_PLAYERS = 4;
    private final List<Player> players;
    private Board gameBoard;
    private Bag gameBag;
    private Player turn;
    private Shared[] cGoal;
    private final ArrayList<ArrayList<Player>> playersShared;
    private boolean lastRound;
    private Player winner;
    private final ArrayList<Integer> pIndex;

    public Game(){
        gameBag = new Bag();
        players = new ArrayList<>();
        playersShared = new ArrayList<>();

        lastRound = false;
        winner = null;
        pIndex = new ArrayList<>();
    }

    public void startGame(int numOfPlayers){
        this.gameBoard = new Board(numOfPlayers);
        this.gameBoard.setBag(gameBag);
        this.gameBoard.refill();
        cGoal = new Shared[2];
        Shared[] allCGoal = new Shared[12];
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
        cGoal[0].setRomanNum('1');
        cGoal[1].setRomanNum('2');
    }
    public Board getBoard(){
        return this.gameBoard;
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

    public void popBoard(Coordinate coord, char direction, int num){
        this.gameBoard.pop(coord, direction, num);
    }

    public ArrayList<Player> getPlayersShared(int index){
        return this.playersShared.get(index);
    }

    public void addPlayersShared(Player player, int index){
        this.playersShared.get(index).add(player);
        player.addPoints(cGoal[index].getPoints().getPoint());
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
