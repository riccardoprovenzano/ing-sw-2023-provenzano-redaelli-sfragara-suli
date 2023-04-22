package Network;

import Model.*;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Client extends Remote {
    String getNickname() throws RemoteException;
    void removeTiles(BoardView boardView) throws RemoteException;
    void receiveSelectedTiles(Tile[] tiles) throws RemoteException;
    void receiveUpdatedShelf(ShelfView shelfView) throws RemoteException;
    void setBoard(BoardView boardView) throws RemoteException;
    void receiveCurrentTurn(GameView gameView) throws RemoteException;
    void receivePoints(int points) throws RemoteException;
    void addToken(Token newToken) throws RemoteException;
    void lostToken(Token t) throws RemoteException;
    void receivePersonalGoal(Personal pGoal) throws RemoteException;
    public void receiveSharedGoals(String[] shareds) throws RemoteException;
}
