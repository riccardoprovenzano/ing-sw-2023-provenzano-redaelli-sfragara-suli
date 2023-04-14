package Network;

import Controller.Match;
import Listener.BoardListener;
import Listener.ClientListener;
import Listener.GameListener;
import Listener.ShelfListener;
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

    public void pickTiles(int x, int y, char direction, int num){
        Coordinate c = new Coordinate(x,y);
        controller.pickTiles(c, direction, num);
    }

    public void setNickname(String nickname) throws IOException {
        controller.setupPlayer(nickname, this);
    }
    @Override
    public void removeTiles(BoardView boardView) {
        client.removeTiles(boardView);
    }

    @Override
    public void insertInShelf(ShelfView shelfView) {
        for(int i = 0; i < 6; i++){
            for(int j = 0; j < 5; j++){
                if(shelfView.getGrill()[i][j] != null)
                    System.out.print(i+ "," + j + " "+ shelfView.getGrill()[i][j].getType()+"\t");
                else
                    System.out.print("         \t");
            }
            System.out.println("");

            }

        }
        @Override
        public void newTurn(GameView gameView){
            turn = gameView.getTurn();
        }
    @Override
    public void getNewSelectedTiles(GameView gameView){
        selectedTiles = gameView.getSelectedTiles();
    }
}
