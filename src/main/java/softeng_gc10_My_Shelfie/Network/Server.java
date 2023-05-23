package softeng_gc10_My_Shelfie.Network;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public interface Server extends Remote {
    List<ServerSocketImpl> serverSocket=new ArrayList<>();
    boolean registerClient(Client client) throws RemoteException;
    void setupMatch(Client client, int numOfPlayers) throws RemoteException;
    RemoteViewForClient setNickname(String nickname, Client client) throws RemoteException;
    boolean isGameCreated() throws RemoteException;
    boolean isLocked() throws RemoteException;

    void disconnectedClient() throws RemoteException;
    void notifyAllClients() throws RemoteException;
    void close() throws RemoteException;
    boolean connected() throws RemoteException;



}
