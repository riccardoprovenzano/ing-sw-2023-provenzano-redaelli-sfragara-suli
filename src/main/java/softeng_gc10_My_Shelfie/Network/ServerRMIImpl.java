package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Controller.Match;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ServerRMIImpl extends UnicastRemoteObject implements Server, Serializable {
    List<RemoteViewRMI> remoteViewRMIS;
    List<Client> clients;
    HashMap<Client, RemoteViewRMI> clientRemote;
    int numOfPlayers;
    Match controller;
    ServerSocketImpl serverSocket;
    public ServerRMIImpl(Match controller) throws RemoteException {
        this.controller = controller;
        remoteViewRMIS = new ArrayList<>();
        clients = new ArrayList<>();
        clientRemote = new HashMap<>();
    }

    public void setServerSocket(ServerSocketImpl serverSocket){
        this.serverSocket = serverSocket;
    }
    @Override
    public boolean registerClient(Client client){
        if(clientRemote.keySet().size() + serverSocket.getRMVSize() == 0 || clientRemote.keySet().size() + serverSocket.getRMVSize() < controller.getNumberOfPlayers()){
            RemoteViewRMI rv = null;
            try {
                rv = new RemoteViewRMI(controller);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            assert rv != null;
            rv.setClient(client);
            clients.add(client);
            clientRemote.put(client, rv);
            return true;
        }
        return false;
    }

    @Override
    public RemoteViewForClient setNickname(String nickname, Client client) {
        if(controller.checkExistingPlayer(nickname))
            return null;
        clientRemote.get(client).setNickname(nickname);

        return clientRemote.get(client);

    }

    public void setupMatch(Client client, int numOfPlayers){
        this.numOfPlayers = numOfPlayers;
        controller.setupMatch(numOfPlayers);
    }
    @Override
    public boolean isGameCreated() {
        return controller.isGameCreated();
    }

    @Override
    public boolean isLocked() throws RemoteException{
        return controller.isLocked();
    }

    //DISCONNECTION MANAGEMENT: ogni 2 secondi controllo se qualche client si è disconnesso
    public void disconnectedClient() throws RemoteException {
        while (true) {
            for (Client client : clientRemote.keySet()) {
                if (!clientRemote.get(client).iAmConnected()) {
                    clients.remove(client);
                    clientRemote.remove(client);
                    serverSocket.close(); //chiudo Server Socket e tutti i client Socket
                    notifyAllClients();
                    return;
                }
            }
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void notifyAllClients() throws RemoteException {
        while(clients.size()>0) {
            for (Client c : clients) {
                clients.remove(c);
                try {
                    c.notifyDisconnection();
                } catch (RemoteException e) {
                    if (clients.size() == 0) {
                        System.exit(0);
                    }
                }
            }
        }
    }

    public void close() {
        for(Client client: clients){
            try{
                clients.remove(client);
                client.disconnect();
            }catch (RemoteException e){
                if(clients.size()==0){
                    System.exit(0);
                }
            }
        }
    }

    @Override
    public boolean connected() throws RemoteException {
        return true;
    }

}
