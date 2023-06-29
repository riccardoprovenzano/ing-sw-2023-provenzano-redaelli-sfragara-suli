package softeng_gc10_My_Shelfie.Model;

import softeng_gc10_My_Shelfie.Listener.ClientListener;
import softeng_gc10_My_Shelfie.Model.CommonGoals.*;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;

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
    private final LinkedHashMap<Shared, ArrayList<Player>> playersShared;
    private boolean lastRound;
    private final ArrayList<Integer> pIndex;
    private Tile[] selectedTile;
    private final LinkedHashMap<String[],Token> token;
    private final ArrayList<ClientListener> listeners;
    private String chat;
    private final LinkedHashMap<String, Integer> classification;


    //GAME related methods

    /**
     * Constructor  creates a new  instance.
     */
    public Game() {
        listeners = new ArrayList<>();
        gameBag = new Bag();
        players = new ArrayList<>();
        playersShared = new LinkedHashMap<>();
        token= new LinkedHashMap<>();
        classification=new LinkedHashMap<>();

        lastRound = false;
        pIndex = new ArrayList<>();
        chat = "-------------------------CHAT-------------------------\n";
    }

    /**
     * Setup of Board (based on the num of players chosen) and the two random common goals
     * @param numOfPlayers number of players for the game
     */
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

    /**
     * Calls method to build the leaderboard
     * Notifies the game ending
     */
    public void endGame() {
        classification();
        notifyEndGame();
    }

    //Game Test

    /**
     * Returns the game board
     * @return the game board
     */
    public Board getGameBoard(){
        return this.gameBoard;
    }
    /**
     * Returns the end game leaderboard
     * @return the end game leaderboard
     */
    public HashMap<String,Integer> getClassification(){
        return classification;
    }
    /**
     * @return chat
     */
    public String getChat(){
        return chat;
    }

    /**
     * @return is the last round? true : false
     */
    public boolean lastRound(){
        return lastRound;
    }

    /**
     * Sets lastRound to true
     */
    public void setLastRound(){
        this.lastRound = true;
    }




    //TURN related methods
    /**
     * @return the player in turn
     */
    public Player getTurn() {
        return turn;
    }

    /**
     * Sets the turn to player and notifies all clients
     * @param player to set in turn
     */
    public void setTurn(Player player) {
        this.turn = player;
        notifyAllListeners();
    }

    /**
     * Manages the advancement of the turn, if it is the last player of the round, it restarts from the head of the list
     * @return player in turn
     */
    public Player advanceTurn(){
        if(players.indexOf(getTurn()) == numPlayers()-1)
            return players.get(0);
        else
            return players.get(players.indexOf(getTurn())+1);
    }




    //PLAYERS LIST related methods

    /**
     * @return list of the players in game
     */
    public List<Player> getPlayers(){
        return players;
    }

    /**
     * @return the size of the players' list
     */
    public int numPlayers() {
        return players.size();

    }

    /**
     * Adds player to the players' list
     * @param player player to add
     */
    public void addPlayer(Player player){
        this.players.add(player);
    }

    //SHARED related methods

    /**
     * @return set of common goals and lists of the players that achieved them
     */
    public HashMap<Shared,ArrayList<Player>> getSharedGoal(){
        return this.playersShared;
    }

    /**
     * Returns players made the given common goal
     * @param s common goal
     * @return players' list that made the given common goal
     */
    public ArrayList<Player> getPlayersShared(Shared s){
        return this.playersShared.get(s);
    }

    /**
     * When a player achieves the common goal s, it adds the said player to playersShared
     * @param player who achieved the goal
     * @param s the common goal achieved
     */
    public void addPlayersShared(Player player, Shared s) {
        this.playersShared.get(s).add(player);
        Token t = s.getToken();
        player.getPlayerShelf().addSharedToken(t);
        setGameToken(s.getSmallDescr(),s.getLastToken());
        notifyListenersToken(t);
        notifyShelf();
        player.addPoints(t.getPoint());
    }

    /**
     * Notify common goals to all listeners
     */
    public void sendShared() {
        String[] sharedInfo = new String[2];
        int i=0;
        for(Shared s: playersShared.keySet()){
            sharedInfo[i] = s.getName() + s.getDescription();
            i++;
        }
        for(ClientListener listener: listeners){
            if(listener!=null)
                listener.sendShared(sharedInfo);
        }
    }

    //TOKEN related methods

    /**
     * Saves the common goals and corresponding token and notifies everyone with the last
     * @param smallDesc array of string that describes the common goal
     * @param token obtained
     */
    public void setGameToken(String[] smallDesc, Token token) {
        this.token.put(smallDesc, token);
        notifyUpdateToken();
    }

    /**
     * Notify all clients the latest obtainable token
     */
    private void notifyUpdateToken() {
        for(ClientListener listener : listeners) {
            if(listener!=null)
                listener.updateToken(token);
        }
    }

    //PICK TILES related methods

    /**
     * Checks if the number of picked tiles are more than the actual available ones
     * Saves the selected tile obtained by popping the board
     * @param coordinate from the picking started
     * @param dir the direction
     * @param num number of tiles picked
     */
    public void popBoard(Coordinate coordinate, char dir, int num) {
        if(num > turn.getPlayerShelf().getAvailableSpaces()){
            notifyException("Please pick less tiles, you don't have enough space in your shelf.", turn.getNickname());
            return;
        }

        try{
            this.selectedTile = this.gameBoard.pop(coordinate,dir,num);
            notifySingleListeners();
        }catch (NullPointerException e){
            notifyException(e.getMessage(), turn.getNickname());
        }
    }

    /**
     * Notify all clients the exception that someone threw
     * @param s error message
     * @param nickname player's nickname that made a mistake
     */
    private void notifyException(String s, String nickname) {
        for(ClientListener listener: listeners){
            if(listener!=null)
                listener.receiveException(s,nickname);
        }
    }

    /**
     * @return the last selected tiles
     */
    public Tile[] getSelectedTile(){
        return this.selectedTile;
    }


    //WINNER related methods
    /**
     * Returns and removes the player with maximum points, if they have the same points returns the first occurrence.
     * @return the player with maximum points
     */
    private Player winner() {
        Player winner = players.get(0);
        for(Player player: players){
            if(player.getPoints()>=winner.getPoints()){
                winner=player;
            }
        }
        players.remove(winner);
        return winner;
    }

    /**
     * Builds classification adding the players and their achieved points
     */
    private void classification(){
        while(players.size()>0){
            Player player = winner();
            classification.put(player.getNickname(), player.getPoints());
        }
    }


    //PERSONAL related methods

    /**
     * Sends to the player the points achieved through the personal goal
     * @param player who achieved said points
     */
    public void sendPersonalPoints(Player player) {
        player.sendPersonalPoints();
    }

    /**
     * Notify all players each their personal goal
     */
    public void sendPersonalGoal() {
        for(Player player : players){
            player.sendPersonalGoal();
        }
    }

    /**
     * @return list of already given personal goal's index
     */
    public ArrayList<Integer> getPIndex(){
        return pIndex;
    }
    public void setPIndex(int Index){
        pIndex.add(Index);
    }

    /**
     * Notify all players the initial game board
     */
    public void sendBoard() {
        gameBoard.sendBoard();
    }

    /**
     * Receives the message sent from a player and notifies all players or the selected player
     * @param s sent message
     * @param nickname player's nickname sent message
     * @param sendTo selected player to send message, if null message is sent to all players
     */
    public void receiveChatMessage(String s, String nickname, String sendTo){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        if(sendTo == null)
            s = dtf.format(now) + " "+ nickname + ": " + s + "\n";
        else
            s = dtf.format(now) + " "+ nickname +" --> "+ sendTo + ": " + s + "\n";
        chat += s;
        System.out.println(chat);
        notifyNewChatMessage(nickname, sendTo, s);
    }


    //LISTENERS related methods

    /**
     * Adds clientListener to the listeners list
     * @param clientListener ClientListener
     */
    public void addListener(ClientListener clientListener){
        listeners.add(clientListener);
    }

    /**
     * Notify all listeners the new turn
     */
    private void notifyAllListeners() {
        for(ClientListener listener : listeners){
            if(listener!=null)
                listener.newTurn(new GameView(this));
        }
    }

    /**
     * Notifies everyone or one player of a new message in chat
     * @param nickname who sent the message
     * @param sendTo who can receive it
     * @param s the message
     */
    private void notifyNewChatMessage(String nickname, String sendTo, String s) {
        if (sendTo == null) {
            for (ClientListener listener : listeners) {
                if(!listener.getNickname().equals(nickname))
                    listener.newMessage(s);
            }
        } else {
            for (ClientListener listener : listeners) {
                if (listener.getNickname().equals(sendTo))
                    listener.newMessage(s);
            }

        }
    }

    /**
     * Notify player in turn their selected tiles
     */
    private void notifySingleListeners() {
        for(ClientListener listener : listeners) {
            if (listener!=null && listener.getNickname().equals(getTurn().getNickname())) {
                listener.getNewSelectedTiles(new GameView(this));
            }
        }
    }

    /**
     * Notify all players if they made or lost a token
     * @param t lost or achieved token
     */
    private void notifyListenersToken(Token t) {
        for(ClientListener listener : listeners) {
            if (listener != null) {
                if (listener.getNickname().equals(getTurn().getNickname())) {
                    listener.youMadeNewGoal(t);
                }else{
                    listener.theyMadeNewGoal(t, getTurn().getNickname());
                }
            }
        }
    }

    /**
     * Notifies the game ending
     */
    private void notifyEndGame() {
        for(ClientListener listener : listeners) {
            if(listener!=null)
                listener.notifyClassification(classification);
        }
    }

    /**
     * Sets the common goals and their token for the first time
     */
    public void sendToken() {
        for(Shared sharedName: playersShared.keySet())
            setGameToken(sharedName.getSmallDescr(), sharedName.getLastToken());
    }

    /**
     * Notifies all players their initial shelves
     */
    public void sendShelves(){
        for(Player p : players){
            for(ClientListener listener : listeners){
                p.getPlayerShelf().notifyShelf(listener,p.getNickname(),p.isFirstPlayer());
            }
        }
    }

    /**
     * Notify all listeners the shelf's changes after an insertion sending them a ShelfView
     */
    private void notifyShelf(){
        for(ClientListener listener : listeners){
            if(listener!= null)
                listener.insertInShelf(new ShelfView(turn.getPlayerShelf(), turn.getNickname(), turn.isFirstPlayer()));
        }
    }

    /**
     * Returns the result after player in turn made an insertion in their shelf
     * @param column selected column to insert tiles
     * @param toBeInserted tiles' order
     * @param playerTurn player in turn
     * @return the result after an insertion in the shelf
     */
    public boolean insertInShelf(int column, int[] toBeInserted, Player playerTurn) {
        try{
            playerTurn.getPlayerShelf().insert(column, toBeInserted, selectedTile);
            notifyShelf();
        }catch (InsufficientResourcesException | ArrayIndexOutOfBoundsException e){
            notifyException(e.getMessage(), playerTurn.getNickname());
            return false;
        }
        return true;
    }

    /**
     * Sets the endPoint to who finished the shelf first
     * @param endPoint token
     */
    public void setEndPoint(Token endPoint){
        turn.getPlayerShelf().setEndPoint(endPoint);
        notifyShelf();
    }
}
