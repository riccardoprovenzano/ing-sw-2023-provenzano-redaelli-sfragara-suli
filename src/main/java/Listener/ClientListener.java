package Listener;

import Model.BoardView;
import Model.GameView;
import Model.ShelfView;

public interface ClientListener {
    void removeTiles(BoardView boardView);
    void newTurn(GameView gameView);
    void getNewSelectedTiles(GameView gameView);
    void insertInShelf(ShelfView shelfView);
    String getNickname();
}
