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
        new Thread(() -> {
            try {
                controller.advanceTurn();
            } catch (RemoteException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }).start();
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num) throws RemoteException {
        new Thread(() -> {
            Coordinate c = new Coordinate(x,y);
                    try {
                        controller.pickTiles(c, direction, num);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        throw new RuntimeException(e);
                    } catch (InsufficientResourcesException e) {
                        throw new RuntimeException(e);
                    }
                }
        ).start();

    }

    @Override
    public void selectedOrder(int column, int[] listOfIndex) throws RemoteException {
        new Thread(() -> {
            try {
                controller.insertInShelf(column, listOfIndex);
            } catch (RemoteException | InsufficientResourcesException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
        ).start();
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
    public void theyMadeNewGoal(Token t) throws RemoteException {
        client.lostToken(t);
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

}
