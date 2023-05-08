package Model;

import Listener.ClientListener;
import Model.CommonGoals.*;
import Model.ModelView.GameView;

import javax.naming.InsufficientResourcesException;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
    private final HashMap<String,Token> token;
    private final ArrayList<ClientListener> listeners;
    private String chat;


    //GAME related methods
    public Game() {
        listeners = new ArrayList<>();
        gameBag = new Bag();
        players = new ArrayList<>();
        playersShared = new HashMap<>();
        token= new HashMap<>();

        lastRound = false;
        winner = null;
        pIndex = new ArrayList<>();
        chat = "-------------------------CHAT-------------------------\n";
    }
    public void createGame(int numOfPlayers) {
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
    public void endGame() {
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
    public void setTurn(Player player) {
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
    public void addPlayersShared(Player player, Shared s) {
        this.playersShared.get(s).add(player);
        Token t = s.getToken();
        setGameToken(s.getName(),s.getLastToken());
        notifyListenersToken(t);
        player.addPoints(t.getPoint());
        //add notify
    }
    public void sendShared() {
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

    //TOKEN related methods
    public void setGameToken(String sharedName, Token token) {
        this.token.put(sharedName, token);
        notifyUpdateToken();
    }

    private void notifyUpdateToken() {
        for(ClientListener listener : listeners) {
            listener.updateToken(token);
        }
    }

    //PICK TILES related methods
    public void popBoard(Coordinate coordinate, char dir, int num) {
        if(num> turn.getPlayerShelf().getAvailableSpaces()){
            notifyException("Please pick less tiles, you don't have enough space in your shelf.", turn.getNickname());
            return;
            //throw new InsufficientResourcesException("Please pick less tiles, you don't have enough space in your shelf.");
        }
        try{
            this.selectedTile = this.gameBoard.pop(coordinate,dir,num);
            notifySingleListeners();
        }catch (NullPointerException e){
            notifyException(e.getMessage(), turn.getNickname());
        }


    }

    private void notifyException(String s, String nickname) {
        for(ClientListener listener: listeners){
            listener.receiveException(s,nickname);
        }
    }

    public Tile[] getSelectedTile(){
        return this.selectedTile;
    }


    //WINNER related methods
    public void winner() {
        this.winner = players.get(0);
        for(Player player: players){
            if(player.getPoints()>=winner.getPoints()){
                this.winner=player;
            }
        }
        System.out.println("The winner is... " + winner.getNickname());
    }


    //PERSONAL related methods
    public void sendPersonalPoints(Player player) {
        player.sendPersonalPoints();
    }
    public void sendPersonalGoal() {
        for(Player player : players){
            player.sendPersonalGoal();
        }
    }
    public ArrayList<Integer> getPIndex(){
        return pIndex;
    }
    public void setPIndex(int Index){
        pIndex.add(Index);
    }

    public void sendBoard() {
        gameBoard.sendBoard();
    }

    public void receiveChatMessage(String s, String nickname){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        chat += dtf.format(now) + " "+ nickname + ": " + s + "\n";
        notifyNewChatMessage(nickname);
    }


    //LISTENERS related methods
    public void addListener(ClientListener clientListener){
        listeners.add(clientListener);
    }

    private void notifyAllListeners() {
        for(ClientListener listener : listeners){
            listener.newTurn(new GameView(this));
        }
    }

    private void notifyNewChatMessage(String nickname) {
        for(ClientListener listener : listeners) {
            if(!listener.getNickname().equals(nickname))
                listener.newMessage();
        }
    }

    private void notifySingleListeners() {
        for(ClientListener listener : listeners) {
            if (listener.getNickname().equals(getTurn().getNickname())) {
                listener.getNewSelectedTiles(new GameView(this));
            }
        }
    }

    private void notifyListenersToken(Token t) {
        for(ClientListener listener : listeners) {
            if (listener.getNickname().equals(getTurn().getNickname())) {
                listener.youMadeNewGoal(t);
            }else{
                listener.theyMadeNewGoal(t, getTurn().getNickname());
            }
        }
    }
    private void notifyEndGame() {
        for(ClientListener listener : listeners) {
            listener.theWinnerIs(winner.getNickname());
        }
    }

    public void sendToken() {
        for(Shared sharedName: playersShared.keySet())
            setGameToken(sharedName.getName(),sharedName.getLastToken());
    }

    public String showChat() {
        return chat;
    }

    public void sendOtherShelf() {
        //da migliorare salvando le ShelfView non modificate
        for(ClientListener listener : listeners) {
            for (Player player : players) {
                if (!listener.getNickname().equals(turn.getNickname()) && !player.getNickname().equals(turn.getNickname())) {
                    player.getPlayerShelf().notifyListeners();
                }
            }
        }
        for(ClientListener listener : listeners){
            for(Player player : players){
                if(!player.getNickname().equals(listener.getNickname())){
                    player.getPlayerShelf().notifyOtherShelf(listener, player.getNickname());
                }
            }
        }
    }

    public void insertInShelf(int column, int[] toBeInserted, Player playerTurn) {
        try{
            playerTurn.getPlayerShelf().insert(column, toBeInserted, selectedTile);
            sendOtherShelf();
        }catch (InsufficientResourcesException | ArrayIndexOutOfBoundsException e){
            notifyException(e.getMessage(), playerTurn.getNickname());
        }
    }
}
