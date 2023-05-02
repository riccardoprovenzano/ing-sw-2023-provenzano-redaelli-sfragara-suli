package Network;

import Controller.Match;
import Listener.ClientListener;
import Model.*;
import Model.CommonGoals.Coordinate;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

public class RemoteView extends UnicastRemoteObject implements ClientListener, Serializable, RemoteViewForClient {
    String nickname;
    Match controller;
    Client client;

    public RemoteView(Match controller) throws RemoteException {
        super();
        this.controller = controller;
    }

    public void setClient(Client client){
        this.client = client;
    }
    @Override
    public boolean areYouFirst() throws RemoteException{
        return controller.areYouFirst(nickname);
    }

    @Override
    public String getTurn() throws RemoteException {
        return controller.getTurn().getNickname();
    }

    @Override
    public void endTurn() throws RemoteException {
        controller.advanceTurn();
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num) throws RemoteException, InsufficientResourcesException {
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    @Override
    public void selectedOrder(int column, int[] listOfIndex) throws RemoteException, InsufficientResourcesException {
        controller.insertInShelf(column, listOfIndex);
    }

    @Override
    public void receiveChatMessage(String message) throws RemoteException {
        controller.receiveChatMessage(message, nickname);
    }

    @Override
    public String getNickname(){
        return nickname;
    }
    public boolean setNickname(String nickname) throws IOException {
        this.nickname = nickname;
        return controller.setupPlayer(nickname, this);
    }
    @Override
    public void removeTiles(BoardView boardView) throws RemoteException {
        client.receiveBoard(boardView);
    }

    @Override
    public void insertInShelf(ShelfView shelfView) throws RemoteException {
        client.receiveUpdatedShelf(shelfView);
    }

    @Override
    public void addPoints(int points) throws RemoteException {
        client.receivePoints(points);
    }
    @Override
    public void addFinalPoints(int points, PointsType type) throws RemoteException {
        client.receiveFinalPoints(points, type);
    }
    @Override
    public void newTurn(GameView gameView) throws RemoteException{
        client.receiveCurrentTurn(gameView);
    }
    @Override
    public void getNewSelectedTiles(GameView gameView) throws RemoteException {
        client.receiveSelectedTiles(gameView.getSelectedTiles());
    }

    @Override
    public void youMadeNewGoal(Token t) throws RemoteException {
        client.addToken(t);
    }
    @Override
    public void theyMadeNewGoal(Token t, String player) throws RemoteException {
        client.lostToken(t, player);
    }

    @Override
    public void sendPersonalGoal(Personal pGoal) throws RemoteException {
        client.receivePersonalGoal(pGoal);
    }

    public void sendPersonalPoints(int personalPoints) throws RemoteException{
        client.receivePersonalPoints(personalPoints);
    }

    @Override
    public void sendShared(String[] shareds) throws RemoteException {
        client.receiveSharedGoals(shareds);
    }
    @Override
    public void theWinnerIs(String winner) throws RemoteException {
        client.theWinnerIs(winner);
    }

    @Override
    public void updateToken(HashMap<String, Token> token) throws RemoteException {
        client.updateToken(token);
    }

    @Override
    public void newMessage() throws RemoteException {
        client.notifyNewMessage();
    }
    @Override
    public String showChat(){
        return controller.showChat();
    }
}
