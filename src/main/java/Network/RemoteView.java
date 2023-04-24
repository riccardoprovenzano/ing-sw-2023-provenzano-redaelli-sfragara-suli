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

public class RemoteView implements ClientListener, Serializable {

    BoardView board;
    String nickname;
    Match controller;
    String turn;
    Server server;

    public RemoteView(Match controller){
        this.controller = controller;
    }

    public void setServer(Server server){
        this.server = server;
    }

    public Player getTurn(){
        return controller.getTurn();
    }

    public void endTurn() throws RemoteException {
        controller.advanceTurn();
    }

    public void pickTiles(int x, int y, char direction, int num) throws RemoteException, InsufficientResourcesException {
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    public boolean setNickname(String nickname) throws IOException {
        this.nickname = nickname;
        return controller.setupPlayer(nickname, this);
    }

    public void selectedOrder(int column, int[] listOfIndex) throws InsufficientResourcesException, RemoteException {
        controller.insertInShelf(column, listOfIndex);
    }

    public boolean areYouFirst(){
        return controller.areYouFirst(nickname);
    }

    public void setupMatch(int numOfPlayers){
        controller.setupMatch(numOfPlayers);
    }

    @Override
    public String getNickname(){
        return nickname;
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
