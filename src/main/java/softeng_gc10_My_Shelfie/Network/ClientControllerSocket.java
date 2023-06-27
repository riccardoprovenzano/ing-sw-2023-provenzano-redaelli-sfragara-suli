package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Messages.*;
import softeng_gc10_My_Shelfie.View.*;
import softeng_gc10_My_Shelfie.View.TextualUI;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;


public class ClientControllerSocket implements ClientController, Client {
    private final String address;
    private final int port;
    private Socket socket = null;
    private ObjectInputStream in = null;
    private ObjectOutputStream out = null;
    private final View view;
    private final ClientReceiver clientReceiver;

    /**
     * Start the view, as a new thread, and create an instance of Client Receiver (that is the state of the client)
     * @param address ip address of the Server
     * @param port port of the Server
     * @param typeView can be GUI or CLI
     * @param viewGui object manager of the GUI
     */
    public ClientControllerSocket(String address, int port, ViewType typeView , GUIManager viewGui) {
        this.address = address;
        this.port = port;
        if(typeView.equals(ViewType.CLI)){
            this.view = new TextualUI(this);
        }else{
            this.view = viewGui;
        }

        clientReceiver = new ClientReceiver(view);
        //Client.clientSocket.add(this);
        if(typeView.equals(ViewType.CLI)){
            new Thread(() ->view.run()).start();
        }else
            view.run();

    }

    /**
     * Always waiting for a message, when a message arrives it is executed with his execute() method
     */
    public void run(){
        while(true){
            try {
                Message msg = (Message) in.readObject();
                msg.execute(this);
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Someone disconnected. Game over.");
                System.exit(1);
            }
        }
    }

    /**
     * Set the state of the client
     * @param state (can be READY or POP). Represent the phase of the client turn
     */
    @Override
    public void setState(ClientState state) {
        clientReceiver.setState(state);
    }

    /**
     * Return the state of the client
     * @return (can be READY or POP)
     */
    @Override
    public ClientState getState() {
        return clientReceiver.getState();
    }

    /**
     * Used to join the game, by creating a socket to the Server.
     * Check the state of the creation of the game, and return that to the view
     * outcome: 1 (client registered), 0 (someone else is creating the lobby), -2 (game already started)
     * @return true, if client has been correctly registered, false if someone else is creating the game
     * @throws NotBoundException if unable to create the connection (invalid address or port)
     * @throws FullGameException if the game already started this exception is thrown to tell the client
     * that the game is full.
     */
    @Override
    public boolean sendJoinRequest() throws NotBoundException, FullGameException {
        try {
            socket = new Socket(address, port);

            in = new ObjectInputStream(socket.getInputStream());

            out = new ObjectOutputStream(socket.getOutputStream());

        } catch (IOException e) {
            throw new NotBoundException();
        }

        try {
            int outcome = in.readInt();
            if(outcome==1) //client registered
                return true;
            else if (outcome==0) //someone else is creating the lobby
                return false;
            else if (outcome==-2){ //game already started
                in.close();
                out.close();
                socket.close();
                throw new FullGameException("The number of players is full");
            }

        } catch (IOException e) {
            System.err.println("Unable to read from Stream");
            return false;
        }
        return false;
    }

    /**
     * Used to send a client's nickname request. If nickname is accepted, and the player is the first one, user is setted as "first player"
     * @param nickname client's nickname (chosen by the user)
     * @return return true if the nickname is available
     */
    @Override
    public boolean setNickname(String nickname) {
        clientReceiver.setLocalNickname(nickname);
        try {
            out.writeObject(new SetNicknameMessage(nickname));
            out.reset();
            out.flush();
            int r = in.readInt();
            if(r == 2)
                clientReceiver.setIAmFirst(true);
            return r == 1 || r == 2;
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
        return true;
    }

    /**
     * Check if it's player's turn
     * @return true, if the user is the player in turn, false otherwise
     */
    @Override
    public boolean isNotMyTurn() {
        return !clientReceiver.getCurrentTurn().equals(clientReceiver.getNickname());
    }

    /**
     * Check if the client is the first player, and start a thread for accepting all the messages from the Server
     * @return true if the client is the first player, false otherwise
     */
    @Override
    public boolean iAmFirst() {
        new Thread(this::run).start();
        return clientReceiver.getIAmFirst();
    }

    /**
     * Send a setup message to the server in order to create the lobby
     * @param numOfPlayers number of players that will play this match
     */
    @Override
    public void setupMatch(int numOfPlayers) {
        try {
            out.writeObject(new SetupGameMessage(numOfPlayers));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

    }

    /**
     * Send a message to the server, telling the order of the tiles selected, and the column of the shelf where to insert the tiles.
     * @param column column of the shelf where to insert the tiles
     * @param listOfIndex list containing the order of the tiles selected
     * @return true if number of tiles selected is right, false otherwise
     */
    @Override
    public boolean selectedOrder(int column, int[] listOfIndex) {
        if(clientReceiver.getSelectedTilesLength() == listOfIndex.length) {
            try {
                out.writeObject(new ChooseOrderMessage(column, listOfIndex));
                out.reset();
                out.flush();
            } catch (IOException e) {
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
     * @param direction  Selection of direction ('N','S','E','W')
     * @param num How many tiles to pick
     */
    @Override
    public void pickTiles(int x, int y, char direction, int num) {
        Message pickTilesMessage = new PickTilesMessage(x, y, direction, num);
        try{
            out.writeObject(pickTilesMessage);
            out.reset();
            out.flush();
        }catch (IOException e){
            //try {
                //out.writeObject(new NotifyDisconnectionMessage());
                e.printStackTrace();
            //}catch (IOException ex){
            //    System.exit(1);
            //}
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
     * Return the client nickname
     * @return client nickname
     */
    @Override
    public String getNickname() {
        return clientReceiver.getNickname();
    }

    /**
     * Set the updated board in clientReceiver
     * @param boardView safe copy of Board
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveBoard(BoardView boardView) throws RemoteException {
        clientReceiver.receiveBoard(boardView);
    }

    /**
     * Set previous selected tiles in clientReceiver
     * @param tiles Array of Tiles picked
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveSelectedTiles(Tile[] tiles) throws RemoteException {
        clientReceiver.receiveSelectedTiles(tiles);
    }

    /**
     * Set updated shelf in clientReceiver
     * @param shelfView safe copy of Shelf
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException {
        clientReceiver.receiveUpdatedShelf(shelfView);
    }

    /**
     * Return if the Game has reached the first turn
     * @return if the game is ready
     */
    public boolean getGameReady(){
        return clientReceiver.getGameReady();
    }

    /**
     * Set updated personal points il clientReceiver
     * @param points amount of points
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receivePoints(int points) throws RemoteException {
        clientReceiver.receivePoints(points);
    }

    /**
     * Add the final points at the score
     * @param points amount of points
     * @param type PERSONAL, ADJACENT, COMPLETESHELF
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveFinalPoints(int points, PointsType type) throws RemoteException {
        clientReceiver.receiveFinalPoints(points, type);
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
     * @param t Token lost
     * @param player Player that achieved
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void lostToken(Token t, String player) throws RemoteException {
        clientReceiver.lostToken(t,player);
    }

    /**
     * Set personal goal in clientReceiver
     * @param pGoal Personal Goal
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receivePersonalGoal(Personal pGoal) throws RemoteException {
        clientReceiver.receivePersonalGoal(pGoal);
    }

    /**
     * Set personal points in clientReceiver
     * @param personalPoints amount of points achieved
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receivePersonalPoints(int personalPoints) throws RemoteException {
       clientReceiver.receivePersonalPoints(personalPoints);
    }

    /**
     * Set shared goal in clientReceiver
     * @param shareds description of shared goals
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveSharedGoals(String[] shareds) throws RemoteException {
        clientReceiver.receiveSharedGoals(shareds);
    }

    /**
     * Update the shared top token after someone achieve it token
     * @param token small description and relative token to be updated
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
    @Override
    public HashMap<String[], Token> getTokenInGame() {
        return clientReceiver.getTokenInGame();
    }

    /**
     * Reset state after the end of the turn
     * @param state Client State
     */
    @Override
    public void resetState(ClientState state) {
       clientReceiver.resetState(state);
    }

    /**
     * Add the new message to local chat and notify the arrival of the new message to the user
     * @param s Message text arrived
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void notifyNewMessage(String s) throws RemoteException {
        clientReceiver.addToChat(s);
        view.receiveNewMessage();
    }

    /**
     * Set the updated shelf in clientReceiver
     * @param shelfView safe copy of Shelf
     * @param np number of player
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveNewShelf(ShelfView shelfView, int np) throws RemoteException {
        clientReceiver.receiveNewShelf(shelfView, np);

    }

    /**
     *
     * @param s Description of the exception
     * @param nickname Nickname of player that rise the exception
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void receiveException(String s, String nickname) throws RemoteException {
        view.showException(s,nickname);
    }

    /**
     * Return board from clientReceiver
     * @return Board
     */
    @Override
    public BoardView getBoard() {
        return clientReceiver.getBoard();
    }

    /**
     * Set personal goal in clientReceiver
     * @param pGoal personal goal
     */
    @Override
    public void setPGoal(Personal pGoal) {
        clientReceiver.setPGoal(pGoal);
    }

    /**
     * Return personal goal from clientReceiver
     * @return personal goal
     */
    @Override
    public Personal getPGoal() {
        return clientReceiver.getPGoal();
    }

    /**
     * Retrieve name and the description of each common goal of the match
     * @return  array of string, containing the name and the description of each common goal of the match
     */
    @Override
    public String[] getSharedGoals() {
        return clientReceiver.getSharedGoals();
    }

    /**
     * Set (in the clientReceiver) the common goals that all players have to complete
     * @param sharedGoals array of string, containing the name and the description of each common goal of the match
     */
    @Override
    public void setSharedGoals(String[] sharedGoals) {
        clientReceiver.setSharedGoals(sharedGoals);
    }

    /**
     * Retrieve the number of (total) points that the user currently have
     * @return number of points
     */
    @Override
    public int getCurrentPoints() {
        return clientReceiver.getPoints();
    }

    /**
     * Retrieve the current player in turn of the game
     * @return the nickname of the player currently in turn
     */
    public String getCurrentTurn(){
        return clientReceiver.getCurrentTurn();
    }

    /**
     * Retrieve all the Goals already done from the user
     * @return all the goals done
     */
    @Override
    public ArrayList<Token> getGoalsDone() {
        return clientReceiver.getAchievement();
    }

    /**
     * Retrieve the shelf from the clientReceiver
     * @return the shelf retrieved
     */
    @Override
    public List<ShelfView> getShelf() {
        return clientReceiver.getShelfViews();
    }

    /**
     * Set a new value of the personal points of a client
     * @param personalPoints number of points
     */
    @Override
    public void setPersonalPoints(int personalPoints) {
        clientReceiver.setPersonalPoints(personalPoints);
    }

    /**
     * Retrieve the number of personal points that the user currently have
     * @return number of points
     */
    @Override
    public int getPersonalPoints() {
        return clientReceiver.getPersonalPoints();
    }

    /**
     * When the client want to communicate with another client, a chat message is created and sent to the server
     * @param s message that the client wants to send
     * @param sendTo player that the client wants to communicate with. (if null, all the players receive the message)
     */
    @Override
    public void sendChatMessage(String s, String sendTo) {
        String newMessage;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
            if (sendTo == null)
                newMessage = dtf.format(now) + " " + clientReceiver.getNickname() + ": " + s + "\n";
            else
                newMessage = dtf.format(now) + " " + clientReceiver.getNickname() + " --> " + sendTo + ": " + s + "\n";
            clientReceiver.addToChat(newMessage);
            try {
                out.writeObject(new RequestChatMessage(s, sendTo));
                out.reset();
                out.flush();
            } catch (IOException e) {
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
     * Used to verify if a client is still connected to the game
     * @return true
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public boolean iAmConnected() throws RemoteException {
        return true;
    }

    /**
     * Used to notify the disconnection of a client
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void notifyDisconnection() throws RemoteException {
        System.err.println("Someone disconnected.");
        disconnect();
    }

    /**
     *  Notify the leaderboard at the end of the game
     * @param classification ordered map of nickname - points received
     * @throws RemoteException If an error occurred in RMI connection
     */
    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) throws RemoteException {
        view.showClassification(classification);
    }

    @Override
    public void disconnectedServer() throws RemoteException {

    }

    /**
     * Used to disconnect a client
     */
    @Override
    public void disconnect() {
        System.exit(0);
    }

    /**
     * Retrieve the nicknames of all the clients
     * @return An array of string, containing all the nicknames of all the clients
     */
    public String[] getAllNicknames(){
        return clientReceiver.getAllNicknames();
    }

}
