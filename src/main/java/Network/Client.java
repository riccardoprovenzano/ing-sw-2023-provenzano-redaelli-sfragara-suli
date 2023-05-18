package Network;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import java.io.IOException;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.HashMap;

public interface Client extends Remote {
    String getNickname() throws RemoteException;
    void receiveBoard(BoardView boardView) throws RemoteException;
    void receiveSelectedTiles(Tile[] tiles) throws RemoteException;
    void receiveUpdatedShelf(ShelfView shelfView) throws IOException, InterruptedException;
    void receiveCurrentTurn(GameView gameView) throws RemoteException;
    void receivePoints(int points) throws RemoteException;
    void receiveFinalPoints(int points, PointsType type) throws RemoteException;
    void addToken(Token newToken) throws RemoteException;
    void lostToken(Token t, String player) throws RemoteException;
    void receivePersonalGoal(Personal pGoal) throws RemoteException;
    void receivePersonalPoints(int personalPoints) throws RemoteException;
    void receiveSharedGoals(String[] shareds) throws RemoteException;
    void theWinnerIs(String winner) throws RemoteException;
    void updateToken(HashMap<String[], Token> token) throws RemoteException;
    HashMap<String[],Token> getTokenInGame() throws RemoteException;
    void notifyNewMessage() throws RemoteException;
    void receiveNewShelf(ShelfView shelfView, int np) throws IOException, InterruptedException;
    void receiveException(String s, String nickname) throws RemoteException;
    void sendChat(String chat) throws RemoteException;
    //methods for disconnection
    boolean iAmConnected() throws RemoteException;
    void notifyDisconnection() throws RemoteException;
    void disconnect() throws RemoteException;
}
