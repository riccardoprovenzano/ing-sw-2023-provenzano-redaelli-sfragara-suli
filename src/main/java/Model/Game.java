
package Model;
//observable

import Listener.ClientListener;
import Model.CommonGoals.*;
import Model.ModelView.GameView;

import javax.naming.InsufficientResourcesException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.*;

public class Game implements Serializable {
    private final List<Player> players;
    private Board gameBoard;
    private final Bag gameBag;
    private Player turn;
    private final HashMap<Shared, ArrayList<Player>> playersShared;
    private boolean lastRound;
    private Player winner;
    private final ArrayList<Integer> pIndex;
    private Tile[] selectedTile;
    private final ArrayList<ClientListener> listeners;
    private Token token;


    public Game() throws RemoteException {
        super();
        listeners = new ArrayList<>();
        gameBag = new Bag();
        players = new ArrayList<>();
        playersShared = new HashMap<>();

        lastRound = false;
        winner = null;
        pIndex = new ArrayList<>();
    }

    public void createGame(int numOfPlayers) throws RemoteException {
        this.gameBoard = new Board(numOfPlayers);
        this.gameBoard.setBag(gameBag);
        this.gameBoard.refill();
        Shared[] allCGoal = new Shared[12];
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
        int index1 = (int) (Math.random() * allCGoal.length);
        int index2;
        do{
            index2 = (int) (Math.random() * allCGoal.length);
        }while(index1 == index2);

        allCGoal[index1].setsPoints(numOfPlayers,allCGoal[index1].getName());
        allCGoal[index2].setsPoints(numOfPlayers,allCGoal[index2].getName());

        playersShared.put(allCGoal[index1], new ArrayList<>());
        playersShared.put(allCGoal[index2], new ArrayList<>());

    }

    //GAME related methods
    public void endGame() throws RemoteException {
        winner();
        notifyEndGame();
    }
    public Board getGameBoard(){ //per MatchTest
        return this.gameBoard;
    }
    public boolean lastRound(){
        return lastRound;
    }
    public void setLastRound(){
        this.lastRound = true;
    }




    //TURN related methods
    public Player getTurn() {
        return turn;
    }
    public void setTurn(Player player) throws RemoteException {
        this.turn = player;
        notifyAllListeners();
    }
    public Player advanceTurn(){
        //if it is the last player of the round, it restarts from the head of the list
        if(players.indexOf(getTurn()) == numPlayers()-1)
            return players.get(0);
        else
            return players.get(players.indexOf(getTurn())+1);
    }




    //PLAYERS LIST related methods
    public List<Player> getPlayers(){
        return players;
    }
    public int numPlayers() {
        return players.size();

    }
    public void addPlayer(Player player){
        this.players.add(player);
    }




    //SHARED related methods
    public HashMap<Shared,ArrayList<Player>> getSharedGoal(){
        return this.playersShared;
    }
    public ArrayList<Player> getPlayersShared(Shared s){
        return this.playersShared.get(s);
    }
    public HashMap<Shared, ArrayList<Player>> getPlayersShared() {
        return this.playersShared;
    }
    public void addPlayersShared(Player player, Shared s) throws RemoteException {
        this.playersShared.get(s).add(player);
        Token t = s.getToken();
        setGameToken(t);
        notifyListenersToken(t);
        player.addPoints(token.getPoint());
        //add notify
    }



    //TOKEN related methods
    public void setGameToken(Token token) throws RemoteException {
        this.token = token;
        notifyAllListeners();
    }
    public Token getGameToken() {
        return token;
    }

    //PICK TILES related methods
    public void popBoard(Coordinate coordinate, char dir, int num) throws RemoteException, InsufficientResourcesException {
        if(num> turn.getPlayerShelf().getAvailableSpaces()){
            throw new InsufficientResourcesException();
        }
        this.selectedTile = this.gameBoard.pop(coordinate,dir,num );
        notifySingleListeners();
    }
    public Tile[] getSelectedTile(){
        return this.selectedTile;
    }



    //WINNER related methods
    public void winner() throws RemoteException {
        this.winner = players.get(0);
        for(Player player: players){
            if(player.getPoints()>=winner.getPoints()){
                this.winner=player;
            }
        }
        System.out.println("The winner is... "+winner.getNickname());
    }
    public Player getWinner(){
        return this.winner;
    }




    //PINDEX related methods
    public ArrayList<Integer> getPIndex(){
        return pIndex;
    }
    public void setPIndex(int Index){
        pIndex.add(Index);
    }

    public void sendBoard() throws RemoteException {
        gameBoard.sendBoard();
    }


    //LISTENERS related methods
    public void addListener(ClientListener clientListener){
        listeners.add(clientListener);
    }

    private void notifyAllListeners() throws RemoteException {
        for(ClientListener listener : listeners){
            listener.newTurn(new GameView(this));
        }
    }

    private void notifySingleListeners() throws RemoteException {
        for(ClientListener listener : listeners) {
            if (listener.getNickname().equals(getTurn().getNickname())) {
                listener.getNewSelectedTiles(new GameView(this));
            }
        }
    }

    private void notifyListenersToken(Token t) throws RemoteException {
        for(ClientListener listener : listeners) {
            if (listener.getNickname().equals(getTurn().getNickname())) {
                listener.youMadeNewGoal(t);
            }else{
                listener.theyMadeNewGoal(t);
            }
        }
    }

    public void sendPersonalGoal() throws RemoteException {
        for(Player player : players){
            player.sendPersonalGoal();
        }
    }

    public void sendShared() throws RemoteException {
        String[] sharedInfo = new String[2];
        int i=0;
        for(Shared s: playersShared.keySet()){
            sharedInfo[i] = s.getName() + s.getDescription();
            i++;
        }
        for(ClientListener listener: listeners){
            listener.sendShared(sharedInfo);
        }
    }

    public void notifyEndGame() throws RemoteException {
        for(ClientListener listener : listeners) {
            if (listener.getNickname().equals(winner.getNickname())) {
                listener.youAreTheWinner(getTurn().getNickname());
            }else{
                listener.theWinnerIs(getTurn().getNickname());
            }
        }
    }
}
