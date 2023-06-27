package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Controller.Match;
import softeng_gc10_My_Shelfie.Listener.ClientListener;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Token;

import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RemoteViewRMI extends UnicastRemoteObject implements ClientListener, Serializable, RemoteViewForClient{
    String nickname;
    Match controller;
    Client client;




    public RemoteViewRMI(Match controller) throws RemoteException {
        super();
        this.controller = controller;
    }

    /**
     * Inizialise the variable Client
     * @param client used to connect each Client to his RemoteView
     */
    public void setClient(Client client){
        this.client = client;
    }

    /**
     * Check if you are the first player
     * @return return true if you are the first player, false otherwise
     */
    @Override
    public boolean areYouFirst(){
        return controller.areYouFirst(nickname);
    }

    /**
     * Check who is the player in turn
     * @return return the nickname of the player in turn
     */
    @Override
    public String getTurn() {
        return controller.getTurn().getNickname();
    }

    /**
     * Picking board tiles from a minimum of 1 to a maximum of 3.
     * Accepts only correct spaces: cells with a tile on it
     * @param x row of the tile where to start picking
     * @param y column of the tile where to start picking
     * @param direction Selection direction ('N','S','E','W')
     * @param num number of tiles you want to pick
     */
    @Override
    public void pickTiles(int x, int y, char direction, int num) {
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    /**
     * Insert the tiles in the shelf in the order you want (and also in a specific column)
     * @param column column where to insert the tiles
     * @param listOfIndex order of the tiles you want to insert.
     */
    @Override
    public void selectedOrder(int column, int[] listOfIndex) {
        controller.insertInShelf(column, listOfIndex);
    }

    /**
     * Receive a message from his client, and notify the controller
     * @param message message sent from the client
     * @param sendTo name of the client to which the message is addressed (if null, the message is sent to all the clients)
     */
    @Override
    public void receiveChatMessage(String message, String sendTo) {
        controller.receiveChatMessage(message, nickname, sendTo);
    }

    /**
     * Retrieve the nickname of a specific pair Client-RemoteView
     * @return return the nickname of the RemoteView.
     */
    @Override
    public String getNickname(){
        return nickname;
    }

    /**
     * Used in startup phase, to set the nickname (that must be unique) of a pair of Client-RemoteView
     * @param nickname nickname chosen by the client
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
        RemoteViewRMI rmr = this;
        controller.setupPlayer(nickname, rmr);
        controller.checkStartGame();
    }

    /**
     * Used to send the new Board to the clients (after each pick done)
     * @param boardView new state of the board
     */
    @Override
    public void removeTiles(BoardView boardView) {
        try {
            client.receiveBoard(boardView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to send the new shelf (of a specific user) after an insertion
     * @param shelfView new state of the shelf (of a specific user)
     */
    @Override
    public void insertInShelf(ShelfView shelfView)  {
        try {
            client.receiveUpdatedShelf(shelfView);
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Used to send the shelf at the beginning of the game
     * @param shelfView clean shelf to send to the player
     * @param np number of players
     */
    public void receiveShelf(ShelfView shelfView, int np){
        try {
            client.receiveNewShelf(shelfView, np);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to add points to a specific user, after he gains them
     * @param points number points to be added
     */
    @Override
    public void addPoints(int points) {
        try {
            client.receivePoints(points);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to add points to a specific user (those points are checked and gived just at the end of the game)
     * @param points number of points to be added
     * @param type type of the points (PERSONAL, ADJACENT, COMPLETESHELF)
     */
    @Override
    public void addFinalPoints(int points, PointsType type) {
        try {
            client.receiveFinalPoints(points, type);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     *  Notify the beginning of a new turn
     * @param gameView keeps information about player in turn, selected tiles
     */
    @Override
    public void newTurn(GameView gameView) {
        try {
            client.receiveCurrentTurn(gameView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used after a pick from the board, to give the user the tiles he picked
     * @param gameView keeps information about player in turn, selected tiles
     */
    @Override
    public void getNewSelectedTiles(GameView gameView) {
        try {
            client.receiveSelectedTiles(gameView.getSelectedTiles());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Notifies the user that he has done a new common Goal
     * @param t type of goal he made
     */
    @Override
    public void youMadeNewGoal(Token t) {
        try {
            client.addToken(t);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Notifies the user that someone else has done a new common Goal
     * @param t type of goal someone else made
     * @param player nickname of the player who made the Gaol
     */
    @Override
    public void theyMadeNewGoal(Token t, String player) {
        try {
            client.lostToken(t, player);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to update the points given by a common Goal after someone did it
     * @param token  map of common goal updated
     */
    @Override
    public void updateToken(HashMap<String[], Token> token) {
        try {
            client.updateToken(token);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used at the beginning of the game, to send the player his personal goal
     * @param pGoal personal goal that the player has to do
     */
    @Override
    public void sendPersonalGoal(Personal pGoal) {
        try {
            client.receivePersonalGoal(pGoal);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Points sent at the end of a turn, if the player made his personal goal
     * @param personalPoints number of points done
     */
    public void sendPersonalPoints(int personalPoints) {
        try {
            client.receivePersonalPoints(personalPoints);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to send at the beginning of the game the list of common goal (name + description)
     * @param shareds list of common goal
     */
    @Override
    public void sendShared(String[] shareds) {
        try {
            client.receiveSharedGoals(shareds);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Used to notify to the client that he received a new message
     * @param s string of the message received
     */
    @Override
    public void newMessage(String s) {
        try {
            client.notifyNewMessage(s);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /**
     * Notifies the client for a bad request (ex. picked more tiles than he can)
     * @param s descritpion of the bad request
     * @param nickname nickname of the player that made that request
     */
    public void receiveException(String s, String nickname){
        try{
            client.receiveException(s,nickname);
        }catch (RemoteException e){
            e.printStackTrace();
        }


    }

    /**
     * Used to check if a client is still connected
     * @return true, if still connected, false otherwise
     */
    public boolean iAmConnected(){
        try{
            client.iAmConnected();
            return true;
        }catch (RemoteException e){
            return false;
        }
    }

    /**
     * Notify a disconnection, and disconnect the client himself
     */
    @Override
    public void notifyDisconnection() {
        try {
            client.notifyDisconnection();
        }catch (RemoteException e){
            e.printStackTrace();
        }
    }

    /**
     *  Notify the leaderboard at the end of the game
     * @param classification ordered map of nickname - points received
     */
    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) {
        try {
            client.notifyClassification(classification);
        } catch (RemoteException ignored) {
        }
    }

}
