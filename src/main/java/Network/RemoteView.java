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

public class RemoteView extends UnicastRemoteObject implements ClientListener, Serializable, RemoteViewForClient {
    String nickname;
    Match controller;
    Client client;
    //da togliere
    Server server;

    public RemoteView(Match controller) throws RemoteException {
        super();
        this.controller = controller;
    }

    public void setClient(Client client){
        this.client = client;
    }

    public void setServer(Server server){
        this.server = server;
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
    public void selectedOrder(int column, int[] listOfIndex) throws InsufficientResourcesException, RemoteException {
        controller.insertInShelf(column, listOfIndex);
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
        server.removeTiles(boardView, nickname);
    }

    @Override
    public void insertInShelf(ShelfView shelfView) throws RemoteException, InsufficientResourcesException {
        server.insertInShelf(shelfView, nickname);
    }

    @Override
    public void addPoints(int points) throws RemoteException {
        server.addPoints(points, nickname);
    }

    @Override
    public void newTurn(GameView gameView){
        try {
            server.newTurn(gameView, nickname);
        } catch (RemoteException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    @Override
    public void getNewSelectedTiles(GameView gameView) throws RemoteException {
        server.getNewSelectedTiles(gameView,nickname);
    }

    public void youMadeNewGoal(Token t) throws RemoteException {
        server.youMadeNewGoal(t, nickname);
    }
    public void theyMadeNewGoal(Token t) throws RemoteException {
        server.theyMadeNewGoal(t, nickname);
    }

    @Override
    public void sendPersonalGoal(Personal pGoal) throws RemoteException {
        server.sendPersonalGoal(pGoal, nickname);
    }

    public void sendShared(String[] shareds) throws RemoteException {
        server.sendShared(shareds, nickname);
    }

    public void theWinnerIs(String winner) throws RemoteException {
        server.theWinnerIs(winner, nickname);
    }

    public void youAreTheWinner(String winner) throws RemoteException {
        server.youAreTheWinner(winner,nickname);
    }
}
