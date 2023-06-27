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
    private Player winner;
    private final ArrayList<Integer> pIndex;
    private Tile[] selectedTile;
    private final LinkedHashMap<String[],Token> token;
    private final ArrayList<ClientListener> listeners;
    private String chat;
    private final LinkedHashMap<String, Integer> classification;


    //GAME related methods
    public Game() {
        listeners = new ArrayList<>();
        gameBag = new Bag();
        players = new ArrayList<>();
        playersShared = new LinkedHashMap<>();
        token= new LinkedHashMap<>();
        classification=new LinkedHashMap<>();

        lastRound = false;
        winner = null;
        pIndex = new ArrayList<>();
        chat = "-------------------------CHAT-------------------------\n";
    }

    /**
     * Setup of Board (based on the num of players chosen) and the two random Shared Goals
     * @param numOfPlayers number of players for the game
     */
    public void createGame(int numOfPlayers) {
        this.gameBoard = new Board(numOfPlayers);
        this.gameBoard.setBag(gameBag);
        this.gameBoard.refill();
        Shared[] allCGoal = new Shared[12];
        allCGoal[0] = new CornersPattern("Elements/common goal cards/samecorners.jpg");
        allCGoal[1] = new DiagonalPattern("Elements/common goal cards/diagonal.jpg");
        allCGoal[2] = new EightTilesPattern("Elements/common goal cards/eighttiles.jpg");
        allCGoal[3] = new ScalePattern("Elements/common goal cards/stairs.jpg");
        allCGoal[4] = new SquarePattern("Elements/common goal cards/twosquareoffour.jpg");
        allCGoal[5] = new VerticalHorizontalPattern(PatternType.VH_2TILES, "Elements/common goal cards/sixgroupsoftwo.jpg");
        allCGoal[6] = new VerticalHorizontalPattern(PatternType.VH_4TILES, "Elements/common goal cards/fourgroupsoffour.jpg");
        allCGoal[7] = new LinearPatterns(3,3,'v', "Elements/common goal cards/columnsmax3diff.jpg");
        allCGoal[8] = new LinearPatterns(6,2,'v', "Elements/common goal cards/columnswithalldiff.jpg");
        allCGoal[9] = new LinearPatterns(3,4,'h', "Elements/common goal cards/rowsmax3diff.jpg");
        allCGoal[10] = new LinearPatterns(5,2,'h', "Elements/common goal cards/rowswithalldiff.jpg");
        allCGoal[11] = new ChessBoardPattern("Elements/common goal cards/chessboardpattern.jpg");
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
        classification();
        notifyEndGame();
    }

    //per Test
    public Board getGameBoard(){
        return this.gameBoard;
    }
    public HashMap<String,Integer> getClassification(){
        return classification;
    }

    public String getChat(){
        return chat;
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
        this.playersShared.get(s).add(player); //aggiungo giocatore che ha realizzato lo shared
        Token t = s.getToken(); //token vinto dal player
        player.getPlayerShelf().addSharedToken(t);
        setGameToken(s.getSmallDescr(),s.getLastToken()); //aggiorno token in gioco e lo notifico
        notifyListenersToken(t); //notifico che il player ha realizzato lo shared
        notifyShelf();
        player.addPoints(t.getPoint());
    }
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
    public void setGameToken(String[] smallDesc, Token token) {
        this.token.put(smallDesc, token);
        notifyUpdateToken();
    }

    private void notifyUpdateToken() {
        for(ClientListener listener : listeners) {
            if(listener!=null)
                listener.updateToken(token);
        }
    }

    //PICK TILES related methods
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

    private void notifyException(String s, String nickname) {
        for(ClientListener listener: listeners){
            if(listener!=null)
                listener.receiveException(s,nickname);
        }
    }

    public Tile[] getSelectedTile(){
        return this.selectedTile;
    }


    //WINNER related methods
    public Player winner() {
        Player winner = players.get(0);
        for(Player player: players){
            if(player.getPoints()>=winner.getPoints()){
                winner=player;
            }
        }
        players.remove(winner);
        return winner;
    }

    public void classification(){
        int i=0;
        while(players.size()>0){
            Player player = winner();
            if(i==0){
                this.winner=player;
            }
            classification.put(player.getNickname(), player.getPoints());
            i++;
        }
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

    public void receiveChatMessage(String s, String nickname, String sendTo){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        if(sendTo == null)
            s = dtf.format(now) + " From "+ nickname + " to Everyone " + s + "\n";
        else
            s = dtf.format(now) + " From "+ nickname +" to "+ sendTo + ": " + s + "\n";
        chat += s;
        System.out.println(chat);
        notifyNewChatMessage(nickname, sendTo, s);
    }


    //LISTENERS related methods
    public void addListener(ClientListener clientListener){
        listeners.add(clientListener);
    }

    private void notifyAllListeners() {
        for(ClientListener listener : listeners){
            if(listener!=null)
                listener.newTurn(new GameView(this));
        }
    }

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

    private void notifySingleListeners() {
        for(ClientListener listener : listeners) {
            if (listener!=null && listener.getNickname().equals(getTurn().getNickname())) {
                listener.getNewSelectedTiles(new GameView(this));
            }
        }
    }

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
    private void notifyEndGame() {
        for(ClientListener listener : listeners) {
            if(listener!=null)
                listener.notifyClassification(classification);
        }
    }

    public void sendToken() {
        for(Shared sharedName: playersShared.keySet())
            setGameToken(sharedName.getSmallDescr(), sharedName.getLastToken());
    }

    public void sendShelves(){
        for(Player p : players){
            for(ClientListener listener : listeners){
                p.getPlayerShelf().notifyShelf(listener,p.getNickname(),p.isFirstPlayer(),players.size());
            }
        }
    }

    private void notifyShelf(){
        for(ClientListener listener : listeners){
            if(listener!= null)
                listener.insertInShelf(new ShelfView(turn.getPlayerShelf(), turn.getNickname(), turn.isFirstPlayer()));
        }
    }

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

    public void setEndPoint(Token endPoint){
        turn.getPlayerShelf().setEndPoint(endPoint);
        notifyShelf();
    }
}
