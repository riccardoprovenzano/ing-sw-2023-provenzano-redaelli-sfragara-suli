package Network;

import Controller.Match;
import Model.*;
import View.TextualUI;
import View.View;

import java.io.IOException;

public class Client extends Thread {
    RemoteView server;
    View view = new TextualUI(this);
    String nickname;

    BoardView board;
    public Client(RemoteView remoteView){
        server = remoteView;
    }

    public void sendJoinRequest() {

    }

    public void removeTiles(BoardView boardView){
        view.removeTiles(boardView);
    }

    public void receiveSelectedTiles(Tile[] tiles){
        view.showSelectedTiles(tiles);
    }

    public void receiveUpdatedShelf(ShelfView shelfView){
        view.showShelf(shelfView);
    }

    public void setNickname(String nickname) throws IOException {
        this.nickname = nickname;
        server.setNickname(nickname);
    }

    public boolean isMyTurn(){
        if(server.getTurn().getNickname().equals(nickname))
            return true;
        return false;
    }

    public void endTurn(){
        server.endTurn();
    }

    public void selectedOrder(int column, int[] listOfIndex) throws Exception {
        server.selectedOrder(column, listOfIndex);
    }

    public void pickTiles(int x, int y, char direction, int num){
        server.pickTiles(x,y,direction,num);
    }

    public void setBoard(BoardView boardView){
        this.board = boardView;
    }

    public BoardView getBoard(){
        return board;
    }

    @Override
    public void run() {
        new Thread(() -> view.run()).start();
    }
}
