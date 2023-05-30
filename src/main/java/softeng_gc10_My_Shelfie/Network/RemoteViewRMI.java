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

    public void setClient(Client client){
        this.client = client;
    }
    @Override
    public boolean areYouFirst(){
        return controller.areYouFirst(nickname);
    }

    @Override
    public String getTurn() {
        return controller.getTurn().getNickname();
    }

    @Override
    public void endTurn() {
        controller.advanceTurn();
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num) {
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    @Override
    public void selectedOrder(int column, int[] listOfIndex) {
        controller.insertInShelf(column, listOfIndex);
    }

    @Override
    public void receiveChatMessage(String message) {
        controller.receiveChatMessage(message, nickname);
    }

    @Override
    public String getNickname(){
        return nickname;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
        RemoteViewRMI rmr = this;
        controller.setupPlayer(nickname, rmr);
        controller.checkStartGame();
    }
    @Override
    public void removeTiles(BoardView boardView) {
        try {
            client.receiveBoard(boardView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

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
    public void receiveShelf(ShelfView shelfView, int np){
        try {
            client.receiveNewShelf(shelfView, np);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addPoints(int points) {
        try {
            client.receivePoints(points);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void addFinalPoints(int points, PointsType type) {
        try {
            client.receiveFinalPoints(points, type);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void newTurn(GameView gameView) {
        try {
            client.receiveCurrentTurn(gameView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void getNewSelectedTiles(GameView gameView) {
        try {
            client.receiveSelectedTiles(gameView.getSelectedTiles());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void youMadeNewGoal(Token t) {
        try {
            client.addToken(t);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void theyMadeNewGoal(Token t, String player) {
        try {
            client.lostToken(t, player);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendPersonalGoal(Personal pGoal) {
        try {
            client.receivePersonalGoal(pGoal);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendPersonalPoints(int personalPoints) {
        try {
            client.receivePersonalPoints(personalPoints);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendShared(String[] shareds) {
        try {
            client.receiveSharedGoals(shareds);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void updateToken(HashMap<String[], Token> token) {
        try {
            client.updateToken(token);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void newMessage() {
        try {
            client.notifyNewMessage();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void showChat(String nickname){
        controller.showChat(nickname);
    }

    @Override
    public void sendChat(String chat) {
        try {
            client.sendChat(chat);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }

    public void receiveException(String s, String nickname){
        try{
            client.receiveException(s,nickname);
        }catch (RemoteException e){
            e.printStackTrace();
        }


    }

    public boolean iAmConnected(){
        try{
            client.iAmConnected();
            return true;
        }catch (RemoteException e){
            return false;
        }
    }

    @Override
    public void notifyDisconnection() {
        try {
            client.notifyDisconnection();
        }catch (RemoteException e){
            e.printStackTrace();
        }
    }

    @Override
    public void notifyClassification(LinkedHashMap<String, Integer> classification) {
        try {
            client.notifyClassification(classification);
        } catch (RemoteException ignored) {
        }
    }

    @Override
    public void theWinnerIs(String winner) {
        /*try {
            client.theWinnerIs(winner);
        } catch (RemoteException ignored) {
        }*/
    }
}
