package Network;

import Controller.Match;
import Listener.ClientListener;
import Model.*;

import java.io.IOException;

public class RemoteView implements ClientListener {

    BoardView board;
    String nickname;
    Match controller;
    Player turn;

    Tile[] selectedTiles;
    Client client;

    public RemoteView(Match controller){
        this.controller = controller;
    }

    public void setClient(Client client){
        this.client = client;
    }

    public Player getTurn(){
        return controller.getTurn();
    }

    public void endTurn(){
        controller.advanceTurn();
    }

    public void pickTiles(int x, int y, char direction, int num){
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    public void setNickname(String nickname) throws IOException {
        controller.setupPlayer(nickname, this);
    }

    public void selectedOrder(int column, int[] listOfIndex) throws Exception {
        controller.insertInShelf(column, listOfIndex);
    }

    @Override
    public String getNickname(){
        return client.nickname;
    }
    @Override
    public void removeTiles(BoardView boardView) {
        client.removeTiles(boardView);
    }

    @Override
    public void insertInShelf(ShelfView shelfView) {
        client.receiveUpdatedShelf(shelfView);
    }
    @Override
    public void newTurn(GameView gameView){
            turn = gameView.getPlayerInTurn();
        }
    @Override
    public void getNewSelectedTiles(GameView gameView){
        client.receiveSelectedTiles(gameView.getSelectedTiles());
    }
}
