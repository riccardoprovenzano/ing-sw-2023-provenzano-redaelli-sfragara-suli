package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.View.GUIManager;
import softeng_gc10_My_Shelfie.View.TextualUI;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.View.View;
import softeng_gc10_My_Shelfie.View.ViewType;


import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ClientControllerRMI extends UnicastRemoteObject implements Client, Runnable, ClientController {
    private Server serverRMI;
    private String ip;
    private final View view;
    private RemoteViewForClient rvc;
    private final ClientReceiver clientReceiver;

    /**
     * Start the view, create an instance of Client Receiver (that is the state of the client),
     * and start a thread used to check the disconnection
     * @param viewType can be GUI or CLI
     * @param viewGUI object manager of the GUI
     * @param ip ip address of the Server
     * @throws RemoteException If an error occurred in RMI connection
     */
    public ClientControllerRMI(ViewType viewType, GUIManager viewGUI, String ip) throws RemoteException {
        super();
        this.ip = ip;
        new Thread(() -> {
            try {
                this.disconnectedServer();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();

        if(viewType == ViewType.GUI)
            this.view = viewGUI;
        else
            this.view = new TextualUI(this);
        rvc = null;
        //Client.clientRMI.add(this);
        clientReceiver = new ClientReceiver(view);

        run();
    }

    /**
     * Start the view
     */
    public void run() {
        view.run();
    }
    /**
     * Return the client nickname
     * @return client nickname
     */
    @Override
    public String getNickname() {
        return clientReceiver.getNickname();
    }
    /**
     * Set the state of the client
     * @param state (can be READY or POP). Represent the phase of the client turn
     */
    public void setState(ClientState state){
        clientReceiver.setState(state);
    }
    /**
     * Return the state of the client
     * @return (can be READY or POP)
     */
    public ClientState getState(){
        return clientReceiver.getState();
    }

    /**
     * Used to join the game, by creating an RMI registry.
     * Check the state of the creation of the game, and return that to the view
     * @return true, if client has been correctly registered, false if someone else is creating the game
     * @throws NotBoundException if unable to create the connection
     * @throws FullGameException if the game already started this exception is thrown to tell the client
     * that the game is full.
     */
    public boolean sendJoinRequest() throws NotBoundException, FullGameException{
        Registry registry;
        try {
            registry = LocateRegistry.getRegistry(ip,1100);
            this.serverRMI = (Server) registry.lookup("server");
            if(serverRMI.isGameCreated() || !serverRMI.isLocked()){
                if(!serverRMI.registerClient(this))
                    throw new FullGameException("The number of players is full");
                return true;
            }
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            System.err.println("Error remote.");
        }
        return false;
    }
    /**
     * Set updated personal points il clientReceiver
     * @param points amount of points
     */
    @Override
    public void receivePoints(int points){
            clientReceiver.receivePoints(points);

    }
    /**
     * Add the final points at the score
     * @param p amount of points
     * @param type PERSONAL, ADJACENT, COMPLETESHELF
     */
    public void receiveFinalPoints(int p, PointsType type){
            clientReceiver.receiveFinalPoints(p, type);
    }

    /**
     * Set the updated board in clientReceiver
     * @param boardView safe copy of Board
     * @throws RemoteException If an error occurred in RMI connection
     */
    public void receiveBoard(BoardView boardView) throws RemoteException {
        clientReceiver.receiveBoard(boardView);
    }
    /**
     * Set previous selected tiles in clientReceiver
     * @param tiles Array of Tiles picked
     */
    public void receiveSelectedTiles(Tile[] tiles){
            clientReceiver.receiveSelectedTiles(tiles);
    }

    /**
     * Set updated shelf in clientReceiver
     * @param shelfView safe copy of Shelf
     */
    public void receiveUpdatedShelf(ShelfView shelfView){
            clientReceiver.receiveUpdatedShelf(shelfView);
    }

    /**
     * Set the updated shelf in clientReceiver
     * @param shelfView safe copy of Shelf
     * @param np number of player
     */
    public void receiveNewShelf(ShelfView shelfView, int np){
            clientReceiver.receiveNewShelf(shelfView, np);
    }

    /**
     * Used to send a client's nickname request. If nickname is accepted, and the player is the first one, user is setted as "first player"
     * @param nickname client's nickname (chosen by the user)
     * @return return true if the nickname is available
     */
    public boolean setNickname(String nickname){
        clientReceiver.setLocalNickname(nickname);
        try {
            this.rvc = serverRMI.setNickname(nickname, this);
            if(rvc != null && rvc.areYouFirst()){
                clientReceiver.setIAmFirst(true);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return rvc != null;
    }

    /**
     * Check if it's player's turn
     * @return true, if the user is the player in turn, false otherwise
     */
    public boolean isNotMyTurn() {
        try {
            return !rvc.getTurn().equals(clientReceiver.getNickname());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return true;
    }

    /**
     * Check if the client is the first player
     * @return true if the client is the first player, false otherwise
     */
    public boolean iAmFirst() {
        return clientReceiver.getIAmFirst();
    }

    /**
     * Send a setup message to the server in order to create the lobby
     * @param numOfPlayers number of players that will play this match
     */
    public void setupMatch(int numOfPlayers) {
        try {
            serverRMI.setupMatch(numOfPlayers);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Send a message to the server, telling the order of the tiles selected, and the column of the shelf where to insert the tiles.
     * @param column column of the shelf where to insert the tiles
     * @param listOfIndex list containing the order of the tiles selected
     * @return true if number of tiles selected is right, false otherwise
     */
    public boolean selectedOrder(int column, int[] listOfIndex) {
        if(clientReceiver.getSelectedTilesLength() == listOfIndex.length) {
            try {
                rvc.selectedOrder(column, listOfIndex);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            return true;
        }
        return false;
    }

    /**
     * Picking board tiles from a minimum of 1 to a maximum of 3.
     * Accepts only correct spaces: cells with a tile on it
     * @param x coordinate x
     * @param y coordinate y
     * @param direction Selection of direction ('N','S','E','W')
     * @param num How many tiles to pick
     */
    public void pickTiles(int x, int y, char direction, int num) {
        try {
            rvc.pickTiles(x,y,direction,num);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Set current turn in clientReceiver
     * @param gameView safe copy of Game
     */
    @Override
    public void receiveCurrentTurn(GameView gameView) {
       clientReceiver.receiveCurrentTurn(gameView);
    }

    /**
     * Retrieve the current player in turn of the game
     * @return the nickname of the player currently in turn
     */
    public String getCurrentTurn() {
        return clientReceiver.getCurrentTurn();
    }

    /**
     * Return if the Game has reached the first turn
     * @return if the game is ready
     */
    public boolean getGameReady(){
        return clientReceiver.getGameReady();
    }

    /**
     * Return board from clientReceiver
     * @return Board
     */
    public BoardView getBoard(){
        return clientReceiver.getBoard();
    }


    /**
     * Add a new achieved token to clientReceiver
     * @param newToken Token to add
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void addToken(Token newToken) throws RemoteException {
        clientReceiver.addToken(newToken);
    }

    /**
     * Set if another player takes the token
     * @param newToken Token lost
     * @param player Player that achieved
     */
    public void lostToken(Token newToken, String player){
            clientReceiver.lostToken(newToken, player);
    }

    /**
     *  Set personal goal in clientReceiver
     * @param pGoal Personal Goal
     */
    @Override
    public void receivePersonalGoal(Personal pGoal){
        try {
            clientReceiver.receivePersonalGoal(pGoal);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Set personal goal in clientReceiver
     * @param pGoal personal goal
     */
    public void setPGoal(Personal pGoal) {
        clientReceiver.setPGoal(pGoal);
    }

    /**
     * Set personal points in clientReceiver
     * @param personalPoints amount of points achieved
     */
    public void receivePersonalPoints(int personalPoints) {
        clientReceiver.receivePersonalPoints(personalPoints);
    }

    /**
     * Return personal goal from clientReceiver
     * @return personal goal
     */
    public Personal getPGoal(){
        return clientReceiver.getPGoal();
    }

    /**
     * Set shared goal in clientReceiver
     * @param shareds description of shared goals
     */
    public void receiveSharedGoals(String[] shareds) {
        clientReceiver.receiveSharedGoals(shareds);
    }

    /**
     * Retrieve name and the description of each common goal of the match
     * @return array of string, containing the name and the description of each common goal of the match
     */
    public String[] getSharedGoals() {
        return clientReceiver.getSharedGoals();
    }

    /**
     * Set (in the clientReceiver) the common goals that all players have to complete
     * @param sharedGoals array of string, containing the name and the description of each common goal of the match
     */
    public void setSharedGoals(String[] sharedGoals) {
       clientReceiver.setSharedGoals(sharedGoals);
    }

    /**
     * Retrieve the number of (total) points that the user currently have
     * @return number of points
     */
    public int getCurrentPoints(){
       return clientReceiver.getPoints();
    }

    /**
     * Retrieve all the Goals already done from the user
     * @return all the goals done
     */
    public ArrayList<Token> getGoalsDone(){
        return clientReceiver.getAchievement();
    }

    /**
     * Retrieve the shelf from the clientReceiver
     * @return the shelf retrieved
     */
    public List<ShelfView> getShelf() {
        return clientReceiver.getShelfViews();
    }

    /**
     * Set a new value of the personal points of a client
     * @param personalPoints number of points
     */
    public void setPersonalPoints(int personalPoints) {
       clientReceiver.setPersonalPoints(personalPoints);
    }

    /**
     * Retrieve the number of personal points that the user currently have
     * @return number of points
     */
    public int getPersonalPoints() {
        return clientReceiver.getPersonalPoints();
    }

    /**
     * Update the shared top token after someone achieve it token
     * @param token  small description and relative token to be updated
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void updateToken(HashMap<String[], Token> token) throws RemoteException {
        clientReceiver.updateToken(token);
    }

    /**
     * Return token in game
     * @return token in game
     */
    public HashMap<String[],Token> getTokenInGame(){
        return clientReceiver.getTokenInGame();
    }

    /**
     * Add the new message to local chat and notify the arrival of the new message to the user
     * @param s Message text arrived
     */
    @Override
    public void notifyNewMessage(String s) {
        clientReceiver.addToChat(s);
        view.receiveNewMessage();
    }

    /**
     * When the client want to communicate with another client, a chat message is created and sent to the remote view
     * @param s message that the client wants to send
     * @param sendTo player that the client wants to communicate with. (if null, all the players receive the message)
     */
    public void sendChatMessage(String s, String sendTo) {
        String newMessage;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        try {
            if(sendTo == null)
                newMessage = dtf.format(now) + " "+ clientReceiver.getNickname() + ": " + s + "\n";
            else
                newMessage = dtf.format(now) + " "+ clientReceiver.getNickname() +" --> "+ sendTo + ": " + s + "\n";
            clientReceiver.addToChat(newMessage);
            rvc.receiveChatMessage(s, sendTo);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to show the user the chat
     */
    public void showChat() {
       view.showChat(clientReceiver.getChat());
    }

    /**
     *
     * @param s  Description of the exception
     * @param nickname Nickname of player that rise the exception
     */
    public void receiveException(String s, String nickname){
        view.showException(s,nickname);
    }

    /**
     * Reset state after the end of the turn
     * @param s Client State
     */
    public void resetState(ClientState s){
       clientReceiver.resetState(s);
    }

    //metodo per verificare che un client sia ancora connesso, lancia RemoteException altrimenti

    /**
     * Used to verify if a client is still connected to the game
     * @return true
     */
    @Override
    public boolean iAmConnected() {
        return true;
    }
    //notifca disconnessione e disconnette il client

    /**
     * Used to notify the disconnection of a client
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void notifyDisconnection() throws RemoteException {
        view.notifyDisconnection();
        disconnect();
    }

    /**
     * Used to disconnect a client
     */
    //disconnetto client
    public void disconnect(){
        System.exit(0);
    }

    /**
     * Notify the leaderboard at the end of the game
     * @param classification ordered map of nickname - points received
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) throws RemoteException{
        view.showClassification(classification);
    }

    /**
     * Check if the server is still connected, if not disconnect itself
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void disconnectedServer() throws RemoteException {

        while(true) {
            try {
                if(serverRMI!=null)
                    serverRMI.connected();
            }catch (RemoteException e){
                view.notifyDisconnection();
                disconnect();
            }
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Retrieve the nicknames of all the clients
     * @return An array of string, containing all the nicknames of all the clients
     */
    public String[] getAllNicknames(){
        return clientReceiver.getAllNicknames();
    }

}