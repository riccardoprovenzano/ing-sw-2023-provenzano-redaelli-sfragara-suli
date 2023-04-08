
package Model;
//observable

import Listener.GameListener;

import java.util.*;

public class Game {
    private final List<Player> players;
    private Board gameBoard;
    private final Bag gameBag;
    private Player turn;
    private final HashMap<Shared, ArrayList<Player>> playersShared;
    private boolean lastRound;
    private Player winner;
    private final ArrayList<Integer> pIndex;
    private Tile[] selectedTile;
    private final ArrayList<GameListener> listeners;


    public Game(){
        listeners = new ArrayList<>();
        gameBag = new Bag();
        players = new ArrayList<>();
        playersShared = new HashMap<>();

        lastRound = false;
        winner = null;
        pIndex = new ArrayList<>();
    }

    public void startGame(int numOfPlayers){
        this.gameBoard = new Board(numOfPlayers);
        this.gameBoard.setBag(gameBag);
        this.gameBoard.refill();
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
        int index1 = (int) (Math.random() * allCGoal.length);
        int index2;
        do{
            index2 = (int) (Math.random() * allCGoal.length);
        }while(index1 != index2);

        allCGoal[index1].setRomanNumber('1');
        allCGoal[index2].setRomanNumber('2');

        playersShared.put(allCGoal[index1], new ArrayList<>());
        playersShared.put(allCGoal[index2], new ArrayList<>());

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

    public HashMap<Shared,ArrayList<Player>> getSharedGoal(){
        return this.playersShared;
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

    public void popBoard(Coordinate coordinate, char dir, int num){
        this.selectedTile = this.gameBoard.pop(coordinate,dir,num );

    }
    public Tile[] getSelectedTile(){
        return this.selectedTile;
    }

    public ArrayList<Player> getPlayersShared(Shared s){
        return this.playersShared.get(s);
    }

    public void addPlayersShared(Player player, Shared s){
        this.playersShared.get(s).add(player);
        player.addPoints(s.getPoints());
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }

    public Player advanceTurn(){
        //if it is the last player of the round, it restarts from the head of the list
        if(players.indexOf(getTurn()) == numPlayers()-1)
            return players.get(0);
        else
            return players.get(players.indexOf(getTurn())+1);
    }

    public void setTurn(Player player){
        this.turn = player;
        notifyListeners();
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

    public ArrayList<Integer> getPIndex(){
        return pIndex;
    }

    public void setPIndex(int Index){
        pIndex.add(Index);
    }
    public Board getGameBoard(){ //per MatchTest
        return this.gameBoard;
    }
    public void addListener(GameListener gameListener){
        listeners.add(gameListener);
    }
    private void notifyListeners(){
        for(GameListener listener : listeners){
            listener.newTurn(new GameView(this));
        }
    }
}
