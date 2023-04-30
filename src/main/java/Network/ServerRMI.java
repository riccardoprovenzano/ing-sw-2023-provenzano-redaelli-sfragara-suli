package Network;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServerRMI extends Remote {
    boolean registerClient(Client client) throws RemoteException;
    void setupMatch(Client client, int numOfPlayers) throws RemoteException;
    RemoteViewForClient setNickname(String nickname, Client client) throws RemoteException;
    boolean isGameCreated() throws RemoteException;
    boolean isLocked() throws RemoteException;
}
