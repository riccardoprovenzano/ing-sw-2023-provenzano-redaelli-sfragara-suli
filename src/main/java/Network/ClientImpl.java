package Network;

import Model.*;
import org.example.View.TextualUI;
import org.example.View.View;


import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class ClientImpl extends UnicastRemoteObject implements Client, Runnable {
    Server server;
    View view = new TextualUI(this);
    String nickname;
    int points;
    ArrayList<Token> achievement = new ArrayList<>();
    BoardView board;
    public ClientImpl(Server server) throws RemoteException {
        this.server = server;
        server.registerClient(this);
    }

    @Override
    public String getNickname() throws RemoteException {
        return nickname;
    }

    public void sendJoinRequest() {

    }
    @Override
    public void receivePoints(int points){
        this.points = points;
        view.showPoints(points);
    }
    public void removeTiles(BoardView boardView){
        view.removeTiles(boardView);
    }

    public void receiveSelectedTiles(Tile[] tiles){
        view.showSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException{
        view.showShelf(shelfView);
    }

    public void setNickname(String nickname) throws IOException {
        this.nickname = nickname;
        server.setNickname(nickname);
    }

    public boolean isMyTurn() throws RemoteException {
        if(server.getTurn(this).equals(nickname))
            return true;
        return false;
    }

    public boolean iAmFirst() throws RemoteException {
        return server.areYouFirst(this);
    }

    public void setupMatch(int numOfPlayers) throws RemoteException {
        server.setupMatch(this, numOfPlayers);
    }

    public void endTurn() throws RemoteException {
        server.endTurn(this);
    }

    public void selectedOrder(int column, int[] listOfIndex) throws Exception {
        server.selectedOrder(column, listOfIndex, this);
    }

    public void pickTiles(int x, int y, char direction, int num) throws RemoteException {
        server.pickTiles(x,y,direction,num,this);
    }

    public void setBoard(BoardView boardView){
        this.board = boardView;
    }

    @Override
    public void receiveCurrentTurn(GameView gameView) throws RemoteException {
        view.visualizeTurn(gameView);
    }

    public BoardView getBoard(){
        return board;
    }

    public void run() {
        new Thread(() -> {
            try {
                view.run();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
    public void showToken(){
        view.showAllTokens(achievement);
    }

    @Override
    public void addToken(Token newToken){
        achievement.add(newToken);
        showToken();
    }

    public void lostToken(Token newToken){
        view.lostToken(newToken);
    }
}


