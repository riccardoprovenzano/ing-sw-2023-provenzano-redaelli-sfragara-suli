package Network;

import Model.BoardView;
import Model.GameView;
import Model.ShelfView;
import Model.Tile;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Client extends Remote {
    String getNickname() throws RemoteException;
    void sendJoinRequest() throws RemoteException;
    void removeTiles(BoardView boardView) throws RemoteException;
    void receiveSelectedTiles(Tile[] tiles) throws RemoteException;
    void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException;
    void setBoard(BoardView boardView) throws RemoteException;
    void receiveCurrentTurn(GameView gameView) throws RemoteException;

}
