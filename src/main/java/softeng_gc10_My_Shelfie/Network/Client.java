package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;

import java.io.IOException;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public interface Client extends Remote {
    List<ClientControllerSocket> clientSocket = new ArrayList<>();
    List<ClientControllerRMI> clientRMI = new ArrayList<>();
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
    void disconnect() throws RemoteException;

    void notifyClassification(LinkedHashMap<String, Integer> classification) throws RemoteException;

    default void disconnectedServer() throws RemoteException{}
    default boolean iAmConnected() throws RemoteException{return true;}
    default void notifyDisconnection() throws RemoteException{}

}
