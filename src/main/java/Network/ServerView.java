package Network;

import Listener.BoardListener;
import Listener.GameListener;
import Listener.ShelfListener;
import Model.*;

public class ServerView implements BoardListener, ShelfListener, GameListener {

    BoardView board;
    String nickname;
    Player turn;

    Tile[] selectedTiles;

    public ServerView(String nickname){
        this.nickname = nickname;
    }

    @Override
    public void removeTiles(BoardView boardView) {
        this.board = boardView;
        System.out.println("Beccati sta board aggiornata");
        Tile[][] spaces = boardView.getMatrix();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(spaces[i][j]!= null && spaces[i][j].isSettable())
                    System.out.print(i+","+j+" "+spaces[i][j].getType()+"\t");
                else
                    System.out.print("         \t");
            }
            System.out.println("");
        }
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
