package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.View.View;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ClientReceiver {
    private String [] playersNickname = null;
    private String chat;
    private boolean iAmFirst;
    private final View view;
    private String nickname;
    private final ArrayList<Token> achievement;
    private BoardView board;
    private HashMap<String[], Token> tokenInGame;
    private ClientState turnState;
    private String currentTurn;
    private String[] sharedGoals;
    private Personal pGoal;
    private int selectedTilesLength;
    private int points;
    private int personalPoints;
    private final List<ShelfView> shelfViews;
    private boolean gameReady;


    /**
     * Constructor ClientReceiver creates a new ClientReceiver instance.
     */
    public ClientReceiver(View view){
        this.chat = "----------------CHAT----------------\n";
        iAmFirst = false;
        gameReady = false;
        turnState = ClientState.READY;
        this.points = 0;
        this.achievement = new ArrayList<>();
        this.shelfViews = new ArrayList<>();
        this.view = view;
    }
    /**
     * Sets client's nickname
     * @param nickname client's nickname
     */
    public void setLocalNickname(String nickname){
        this.nickname = nickname;
    }
    /**
     * Returns client's nickname
     * @return client's nickname
     */
    public String getNickname(){
        return this.nickname;
    }

    /**
     * Sets iAmFirst if it's first player
     * @param iAmFirst true or false if the client is first player or not
     */
    public void setIAmFirst(boolean iAmFirst){
        this.iAmFirst = iAmFirst;
    }
    /**
     * Returns true if client is the first player, otherwise false
     * @return true or false if the client is first player or not
     */
    public boolean getIAmFirst(){
        return this.iAmFirst;
    }

    /**
     * Sets turnState with a client state
     * @param state ClientState
     */
    public void setState(ClientState state) {
        this.turnState = state;
    }
    /**
     * Returns selected tiles' length
     * @return selected tiles' length
     */
    public int getSelectedTilesLength(){
        return this.selectedTilesLength;
    }

    /**
     * Returns the player in turn's nickname
     * @return player in turn's nickname
     */
    public String getCurrentTurn(){
        return this.currentTurn;
    }
    /**
     * Returns true if the game is ready, otherwise false
     * @return true or false if the game is ready or not
     */
    public boolean getGameReady(){
        return gameReady;
    }

    /**
     * Returns client's turnState
     * @return client's state
     */
    public ClientState getState() {
        return this.turnState;
    }
    /**
     * Sets client's personal goal
     * @param pGoal client's personal goal
     */
    public void setPGoal(Personal pGoal) {
        this.pGoal = pGoal;
    }

    /**
     * Returns client's personal goal
     * @return client's personal goal
     */
    public Personal getPGoal() {
        return this.pGoal;
    }
    /**
     * Returns game board
     * @return game boardView
     */
    public BoardView getBoard() {
        return board;
    }

    /**
     * Returns list with achieved token by client
     * @return token achieved by client
     */
    public ArrayList<Token> getAchievement() {
        return achievement;
    }
    /**
     * Set the common goals that all players have to complete
     * @return array of string, containing the name and the description of each common goal of the match
     */
    public String[] getSharedGoals() {
        return sharedGoals;
    }
    /**
     * Sets the common goals that all players have to complete
     * @param sharedGoals array of string, containing the name and the description of each common goal of the match
     */
    public void setSharedGoals(String[] sharedGoals) {
        this.sharedGoals = sharedGoals;
    }

    /**
     * Returns client's points
     * @return client's points
     */
    public int getPoints() {
        return points;
    }

    /**
     * Sets client's points
     * @param points amount of point to be set
     */
    public void setPoints(int points) {
        this.points = points;
    }
    /**
     * Retrieve the number of personal points that the user currently have
     * @return number of points
     */
    public int getPersonalPoints() {
        return personalPoints;
    }
    /**
     * Set a new value of the personal points of a client
     * @param personalPoints number of points
     */
    public void setPersonalPoints(int personalPoints) {
        this.personalPoints = personalPoints;
    }

    /**
     * Returns list of all players' shelf views
     * @return all players' shelf views
     */
    public List<ShelfView> getShelfViews() {
        return shelfViews;
    }

    /**
     * Returns hash map of common goals' description and first achievable token
     * @return common goals and first achievable token
     */
    public HashMap<String[], Token> getTokenInGame() {
        return tokenInGame;
    }

    /**
     * When a board is received, this method update the scene
     * @param boardView safe copy of board
     */
    public void receiveBoard(BoardView boardView) {
        this.board = boardView;
        if(gameReady) {
            view.updateScene();
            view.updateBoard();
        }
    }
    /**
     * Sets client's points
     * @param points points to set
     */
    public void receivePoints(int points)  {
        this.points = points;
    }

    /**
     * When the game reach the end, final points are added and shown to the player
     * @param points number of points to add
     * @param type type of points to add
     */
    public void receiveFinalPoints(int points, PointsType type) {
        this.points += points;
        view.showFinalPoints(points, type, this.points);
    }

    /**
     * Used to show the player the tiles he selected
     * @param tiles array of tiles selected
     */
    public void receiveSelectedTiles(Tile[] tiles) {
        selectedTilesLength = tiles.length;
        view.showSelectedTiles(tiles);
    }

    /**
     * Update the shelf view of the player after an edit
     * @param shelfView shelf view to be updated
     */
    public void receiveUpdatedShelf(ShelfView shelfView) {
        if(shelfView != null)
            for(ShelfView s : this.shelfViews){
                if(s.getNickname().equals(shelfView.getNickname()))
                    shelfViews.set(shelfViews.indexOf(s),shelfView);
            }
        if(gameReady){
            view.updateShelf(shelfViews);
        }
    }

    /**
     * Used to set the shelf at the beginning of the game
     * @param shelfView empty shelf of the player
     */
    public void receiveNewShelf(ShelfView shelfView) {
        boolean flag = false;
        if(shelfView != null)
            for(ShelfView s : this.shelfViews){
                if (s.getNickname().equals(shelfView.getNickname())) {
                    flag = true;
                    break;
                }
            }
        if(!flag) {
            assert shelfView != null;
            if (shelfView.getNickname().equals(nickname))
                shelfViews.add(0, shelfView);
            else
                shelfViews.add(shelfView);
        }
    }

    /**
     * Used to set the name of the player currently in turn
     * @param gameView safe copy of the game
     */
    public void receiveCurrentTurn(GameView gameView) {
        this.currentTurn = gameView.getPlayerInTurn();
        //GUI
        if(!gameReady)
            view.createScene();
        else
            view.notifyTurn();
        gameReady = true;
        //CLI
        view.updateScene();

    }
    /**
     * Add a new achieved token
     * @param newToken Token to add
     */
    public void addToken(Token newToken) {
        achievement.add(newToken);
        if(gameReady) {
            view.updateTokenShared(newToken, nickname);
        }
    }


    /**
     * Set if another player takes the token
     * @param t Token lost
     * @param player Player that achieved
     */
    public void lostToken(Token t, String player) {
        view.lostToken(t, player);
        view.updateTokenShared(t,player);
    }


    public void receivePersonalPoints(int personalPoints) {
        this.personalPoints = personalPoints;
    }

    /**
     * Sets sharedGoal with the common goals in game
     * @param shareds common goals
     */
    public void receiveSharedGoals(String[] shareds) {
        this.sharedGoals = shareds;
    }

    /**
     * Sets pGoal with client's personal goal
     * @param pGoal personal goal
     * @throws RemoteException if an error occurred in RMI connection
     */
    public void receivePersonalGoal(Personal pGoal) throws RemoteException {
        this.pGoal = pGoal;
    }

    /**
     * Reset state after the end of the turn
     * @param state Client State
     */
    public void resetState(ClientState state) {
        if(state.equals(ClientState.READY))
            setState(ClientState.POP);
        else
            setState(ClientState.READY);
    }

    /**
     * add the message to the chat
     * @param s message
     */
    public void addToChat(String s) {
        chat += s;
    }

    /**
     *Return player's chat
     * @return player's chat
     */
    public String getChat(){
      return chat;
    }

    /**
     * Update the shared top token after someone achieve it
     * @param token small description and relative token to be updated
     */
    public void updateToken(HashMap<String[], Token> token) {
        this.tokenInGame = token;
    }

    /**
     * Retrieve the nicknames of all the clients
     * @return an array of string, containing all the nicknames of all the clients
     */
    public String[] getAllNicknames(){
        if(playersNickname == null) {
            playersNickname = new String[shelfViews.size()];
            int i = 0;
            for (ShelfView sv : shelfViews) {
                playersNickname[i] = sv.getNickname();
                i++;
            }
        }
        return playersNickname;
    }
}
