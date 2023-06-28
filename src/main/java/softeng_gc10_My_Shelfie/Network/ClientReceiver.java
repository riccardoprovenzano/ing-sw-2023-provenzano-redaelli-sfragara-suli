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

    public void setLocalNickname(String nickname){
        this.nickname = nickname;
    }

    public String getNickname(){
        return this.nickname;
    }

    public void setIAmFirst(boolean iAmFirst){
        this.iAmFirst = iAmFirst;
    }

    public boolean getIAmFirst(){
        return this.iAmFirst;
    }
    public void setState(ClientState state) {
        this.turnState = state;
    }

    public int getSelectedTilesLength(){
        return this.selectedTilesLength;
    }

    public String getCurrentTurn(){
        return this.currentTurn;
    }
    public boolean getGameReady(){
        return gameReady;
    }
    public ClientState getState() {
        return this.turnState;
    }

    public void setPGoal(Personal pGoal) {
        this.pGoal = pGoal;
    }
    public Personal getPGoal() {
        return this.pGoal;
    }

    public BoardView getBoard() {
        return board;
    }

    public ArrayList<Token> getAchievement() {
        return achievement;
    }

    public String[] getSharedGoals() {
        return sharedGoals;
    }

    public void setSharedGoals(String[] sharedGoals) {
        this.sharedGoals = sharedGoals;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getPersonalPoints() {
        return personalPoints;
    }

    public void setPersonalPoints(int personalPoints) {
        this.personalPoints = personalPoints;
    }

    public List<ShelfView> getShelfViews() {
        return shelfViews;
    }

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
     * Update the shelfview of the player after an edit
     * @param shelfView shelfview to be updated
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
     * @param np number of players
     */
    public void receiveNewShelf(ShelfView shelfView, int np) {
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
     * @param shareds
     * **/
    public void receiveSharedGoals(String[] shareds) {
        this.sharedGoals = shareds;
    }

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
     *
     * @return return player's chat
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
     * @return An array of string, containing all the nicknames of all the clients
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
