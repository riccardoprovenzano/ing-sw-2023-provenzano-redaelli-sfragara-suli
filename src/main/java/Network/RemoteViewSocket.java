package Network;

import Controller.Match;
import Listener.ClientListener;
import Model.CommonGoals.Coordinate;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Model.Personal;
import Model.PointsType;
import Model.Token;
import Network.Messages.*;

import javax.naming.InsufficientResourcesException;
import java.io.*;
import java.net.Socket;
import java.rmi.RemoteException;
import java.util.HashMap;


public class RemoteViewSocket extends Thread implements ClientListener
        {
    private Match controller;
    private Socket socket;
    private ObjectInputStream in = null;
    private ObjectOutputStream out = null;

    private String nickname;

    public RemoteViewSocket(Match controller, Socket socket, ObjectOutputStream out) {
        this.out = out;
        this.controller = controller;
        this.socket = socket;
        this.start();
    }

    @Override
    public void run(){
        try {
            in = new ObjectInputStream(new DataInputStream(new BufferedInputStream(socket.getInputStream())));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        while(true){
            try {
                Message msg = (Message) in.readObject();
                msg.execute(this);
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }


    @Override
    public void removeTiles(BoardView boardView) {
        try {
            out.writeObject(new BoardViewMessage(boardView));
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void newTurn(GameView gameView) {

    }


    @Override
    public void insertInShelf(ShelfView shelfView) {

    }

    @Override
    public String getNickname() {
        return nickname;
    }

    @Override
    public void addPoints(int points) {
        try {
            out.writeObject(new UpdatePointsMessage(points));
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addFinalPoints(int points, PointsType type) {

    }

    @Override
    public void youMadeNewGoal(Token t) {

    }

    @Override
    public void theyMadeNewGoal(Token t, String player) {

    }

    @Override
    public void sendPersonalGoal(Personal pGoal) {

    }

    @Override
    public void sendPersonalPoints(int personalPoints) {

    }

    @Override
    public void sendShared(String[] shareds) {

    }

    @Override
    public void theWinnerIs(String nickname) {

    }

    @Override
    public void updateToken(HashMap<String[], Token> token) {

    }

    @Override
    public void newMessage() {

    }

    @Override
    public void receiveShelf(ShelfView shelfView, int np) {

    }

    public void receiveOtherShelf(ShelfView shelfView) {

    }

    @Override
    public void receiveException(String s, String nickname) {

    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
        try {
            out.writeBoolean(!controller.checkExistingPlayer(nickname));
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if(controller.areYouFirst(nickname))
        {
            System.out.println("ddd");
            try {
                out.writeObject(new setFirstPlayerMessage());
                out.flush();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
        controller.setupPlayer(nickname, this);
    }

    public void setupMatch(int numOfPlayers) {
        controller.setupMatch(numOfPlayers);
    }
    public void areYouFirst(String nickname){
        try{
            out.writeBoolean(controller.areYouFirst(nickname));
            out.flush();
        }catch(IOException e){
           e.printStackTrace();
        }

    }

    public void isNotMyTurn() {
        try {
            out.writeBoolean(!controller.getTurn().getNickname().equals(nickname));
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void pickTiles(int x, int y, char direction, int num) {
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    public void selectedOrder(int column, int[] listOfIndex){
        controller.insertInShelf(column, listOfIndex);
    }

    public void endTurn(){
        controller.advanceTurn();
    }

    public void receiveChatMessage(String message) {
        controller.receiveChatMessage(message, nickname);
    }

    @Override
    public void getNewSelectedTiles(GameView gameView) {
        try {
            out.writeObject(new PickTilesMessage(gameView.getSelectedTiles()));
            out.flush();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public void showChat(){
        try {
            out.writeObject(new ShowChatMessage(controller.showChat()));
            out.flush();
        }catch(IOException e){
           e.printStackTrace();
        }
    }
}
