package softeng_gc10_My_Shelfie.Network;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Server class defines an interface for both RMI server
 */
public interface Server extends Remote {
    boolean registerClient(Client client) throws RemoteException;
    void setupMatch(int numOfPlayers) throws RemoteException;
    RemoteViewForClient setNickname(String nickname, Client client) throws RemoteException;
    boolean isGameCreated() throws RemoteException;
    boolean isLocked() throws RemoteException;
    void disconnectedClient() throws RemoteException;
    void notifyAllClients() throws RemoteException;
    void close() throws RemoteException;
    boolean connected() throws RemoteException;

}
