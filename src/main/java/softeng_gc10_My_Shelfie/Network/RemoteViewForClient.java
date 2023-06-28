package softeng_gc10_My_Shelfie.Network;

import java.rmi.Remote;
import java.rmi.RemoteException;
/**
 * RemoteViewForClient class defines an interface for both RMI and Socket RemoteViewForClient
 */
public interface RemoteViewForClient extends Remote {

    boolean areYouFirst() throws RemoteException;
    String getTurn() throws RemoteException;
    void pickTiles(int x, int y, char direction, int num) throws RemoteException;
    void selectedOrder(int column, int[] listOfIndex) throws RemoteException;
    void receiveChatMessage(String message, String sendTo) throws RemoteException;
    void receiveException(String s, String nickname) throws RemoteException;
}
