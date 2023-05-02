package Network;

import javax.naming.InsufficientResourcesException;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteViewForClient extends Remote {
    boolean areYouFirst() throws RemoteException;
    String getTurn() throws RemoteException;
    void endTurn() throws RemoteException;
    void pickTiles(int x, int y, char direction, int num) throws RemoteException, InsufficientResourcesException;
    void selectedOrder(int column, int[] listOfIndex) throws RemoteException, InsufficientResourcesException;
    void receiveChatMessage(String message) throws RemoteException;
    String showChat() throws RemoteException;
}
