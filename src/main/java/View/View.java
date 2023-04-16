package View;

import Model.BoardView;
import Model.ShelfView;
import Model.Tile;

public abstract class View {

    public void run(){
        System.out.println("a");
    }

    public abstract void removeTiles(BoardView boardView);

    public abstract void showSelectedTiles(Tile[] tiles);

    public abstract void showShelf(ShelfView shelfView);
}
