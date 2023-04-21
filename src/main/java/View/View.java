package View;

import Model.BoardView;
import Model.GameView;
import Model.ShelfView;
import Model.Tile;

import java.rmi.RemoteException;

public abstract class View {

    public void run() throws RemoteException {
        System.out.println("a");
    }

    public abstract void removeTiles(BoardView boardView);

    public abstract void showSelectedTiles(Tile[] tiles);

    public abstract void showShelf(ShelfView shelfView);

    public abstract void visualizeTurn(GameView gameView);
}
