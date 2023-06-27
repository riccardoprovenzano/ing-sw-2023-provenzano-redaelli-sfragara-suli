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
import softeng_gc10_My_Shelfie.Network.Messages.*;

import java.io.*;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashMap;


public class RemoteViewSocket extends Thread implements ClientListener
{
    private final Match controller;
    private final Socket socket;
    private ObjectInputStream in = null;
    private ObjectOutputStream out = null;
    private String nickname;
    private final ServerSocketImpl serverSocket;
    private boolean clientDeprecated;

    /**
     * Open the OutputStream and check if the game is:
     * Full, Opened but in creation phase, Opened and usable
     * Then notify the result to the client
     * @param controller controller reference
     * @param socket socket instance
     * @param serverSocket serverSocket reference
     */
    public RemoteViewSocket(Match controller, Socket socket, ServerSocketImpl serverSocket) {
        this.serverSocket = serverSocket;
        clientDeprecated = false;
        try {
            this.out = new ObjectOutputStream(socket.getOutputStream());
            boolean locked = controller.isLocked();
            boolean connected = controller.isGameCreated() || !locked;
            if(connected){
                if(!controller.isGameFull())
                    out.writeInt(1);
                else {
                    System.out.println("GAME FULL");
                    out.writeInt(-2);
                    clientDeprecated = true;
                }
            }
            else if (locked) {
                out.writeInt(0); //server locked, someone else is creating the game
                clientDeprecated = true;
            }
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.controller = controller;
        this.socket = socket;
        this.start();
    }

    /**
     * Always waiting for an incoming Message that will be executed with execute() method
     */
    @Override
    public void run(){
        try {
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        while(true){
            try {
                Message msg = (Message) in.readObject();
                msg.execute(this);
            } catch (IOException e) {
                if(!clientDeprecated) {
                    serverSocket.notifyServerRMI(); //passo per il serverSocket e notifico serverRMI
                    System.err.println("Someone disconnected. Game over.");
                    System.exit(1);
                }
            } catch (ClassNotFoundException e) {

                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Send to client the updated board via socket
     * @param boardView safe copy of Board
     */
    @Override
    public void removeTiles(BoardView boardView) {
        try {
            out.writeObject(new BoardViewMessage(boardView));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Send to client the new Turn notification
     * @param gameView safe copy of Game
     */
    @Override
    public void newTurn(GameView gameView) {
        try{
            out.writeObject(new NewTurnMessage(gameView));
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Send to client the Updated Shelf after an insertion
     * @param shelfView safe copy of Shelf
     */
    @Override
    public void insertInShelf(ShelfView shelfView) {
        try{
            out.writeObject(new UpdateShelfMessage(shelfView));
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * @return Player nickname
     */
    @Override
    public String getNickname() {
        return nickname;
    }

    /**
     * Send client the amount of point to add to his scoreboard
     * @param points how many points to add
     */
    @Override
    public void addPoints(int points) {
        try {
            out.writeObject(new UpdatePointsMessage(points));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Send client the amount of point to add at the end of the game
     * @param points how many points to add
     * @param type PERSONAL, ADJACENT, COMPLETESHELF
     */
    @Override
    public void addFinalPoints(int points, PointsType type) {
        try {
            out.writeObject(new FinalPointsMessage(points, type));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Notify the client for completing a Goal (assigning him the corresponding token)
     * @param t Token picked from shared goal card
     */
    @Override
    public void youMadeNewGoal(Token t) {
        try {
            out.writeObject(new AddTokenMessage(t));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Notify the client that someone else has done a common Goal
     * @param t Token that other player took
     * @param player Player that made the goal
     */
    @Override
    public void theyMadeNewGoal(Token t, String player) {
        try{
            out.writeObject(new LostTokenMessage(t, player));
            out.reset();
            out.flush();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Send to client his personal goal
     * @param pGoal Personal Object
     */
    @Override
    public void sendPersonalGoal(Personal pGoal) {
        try{
            out.writeObject(new PersonalGoalMessage(pGoal));
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Send to client his entirely score
     * @param personalPoints player's amount of points
     */
    @Override
    public void sendPersonalPoints(int personalPoints) {
        try{
            out.writeObject(new PersonalPointsMessage(personalPoints));
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Send to client the name and description of the shared cards in game
     * @param shareds Name + Description of shared
     */
    @Override
    public void sendShared(String[] shareds) {
        try{
            out.writeObject(new SharedMessage(shareds));
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Update the shared top token after someone achieve it
     * @param token Small description and relative token to be updated
     */
    @Override
    public void updateToken(HashMap<String[], Token> token) {
        try {
            out.writeObject(new UpdateTokenMessage(token));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Notify that a new chat message has arrived
     * @param s Actual String message sent from a Player
     */
    @Override
    public void newMessage(String s) {
        try {
            out.writeObject(new NewChatMessage(s));
            out.reset();
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Send to client at the beginning of the game the empty shelf
     * @param shelfView safe copy of Shelf
     * @param np Number of players
     */
    @Override
    public void receiveShelf(ShelfView shelfView, int np) {
        try {
            out.writeObject(new FirstShelfViewMessage(shelfView, np));
            out.reset();
            out.flush();
        }catch(IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Notify client for a bad client request
     * @param s String of error
     * @param nickname How made the request
     */
    @Override
    public void receiveException(String s, String nickname) {
        try {
            out.writeObject(new ExceptionMessage(s, nickname));
            out.reset();
            out.flush();
        }catch(IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Check if the nickname is already in use (in this case send 0),
     * otherwise save him as a new player and if he is the first send 2, else 1
     * @param nickname Nickname chose by player
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
        try {
            if(controller.checkExistingPlayer(nickname))
                out.writeInt(0);
            else {
                controller.setupPlayer(nickname, this);
                if(controller.areYouFirst(nickname))
                    out.writeInt(2);
                else
                    out.writeInt(1);
                controller.checkStartGame();
            }
            out.reset();
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Set only the number of players for the game
     * @param numOfPlayers number of player selected
     */
    public void setupMatch(int numOfPlayers) {
        controller.setupMatch(numOfPlayers);
    }

    /**
     * Communicate with controller the user choice in picking tiles
     * @param x coordinate x
     * @param y coordinate y
     * @param direction direction starting from coordinate selected by user (N, S, E, W)
     * @param num how many tiles to pick
     */
    public void pickTiles(int x, int y, char direction, int num) {
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    /**
     * Communicate with controller where to insert tiles in personal shelf
     * @param column shelf's column
     * @param listOfIndex tiles order
     */
    public void selectedOrder(int column, int[] listOfIndex){
        controller.insertInShelf(column, listOfIndex);
    }

    /**
     * Communicate with controller that the player's has sent a message
     * @param message Message body
     * @param sendTo Sender nickname (null for broadcast)
     */
    public void receiveChatMessage(String message, String sendTo) {
        controller.receiveChatMessage(message, nickname, sendTo);
    }

    /**
     * Send to client the message with the tiles he picked
     * @param gameView safe copy of Game
     */
    @Override
    public void getNewSelectedTiles(GameView gameView) {
        try {
            out.writeObject(new PickTilesMessage(gameView.getSelectedTiles()));
            out.reset();
            out.flush();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Notify to client that someone disconnected
     */
    @Override
    public void notifyDisconnection() {
        try {
            out.writeObject(new NotifyDisconnectionMessage());
            out.reset();
            out.flush();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Notify the leaderboard at the end of the game
     * @param classification ordered map of nickname - points received
     */
    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) {
        try{
            out.writeObject(new WinnerMessage(classification));
            out.reset();
            out.flush();
        }catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }

    }


}
