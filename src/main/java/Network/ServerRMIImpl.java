package Network;

import Controller.Match;

import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ServerRMIImpl extends UnicastRemoteObject implements ServerRMI, Serializable {
    List<RemoteView> remoteViews;
    List<Client> clients;
    HashMap<Client, RemoteView> clientRemote;
    Match controller;
    private boolean createGameLock;
    public ServerRMIImpl(Match controller) throws RemoteException {
        super();
        this.controller = controller;
        remoteViews = new ArrayList<>();
        clients = new ArrayList<>();
        clientRemote = new HashMap<>();
    }

    @Override
    public boolean registerClient(Client client) throws RemoteException{
        if(clientRemote.keySet().size() == 0 || clientRemote.keySet().size() < controller.getNumberOfPlayers()){
            RemoteView rv = new RemoteView(controller);
            rv.setClient(client);
            clients.add(client);
            clientRemote.put(client, rv);
            System.out.println("Registered "+ client);
            return true;
        }
        return false;
    }

    @Override
    public RemoteViewForClient setNickname(String nickname, Client client) throws RemoteException {
        if(controller.checkExistingPlayer(nickname))
            return null;

        try {
            clientRemote.get(client).setNickname(nickname);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return clientRemote.get(client);

    }
    public void setupMatch(Client client, int numOfPlayers) throws RemoteException{
        controller.setupMatch(numOfPlayers);
    }


    @Override
    public boolean isGameCreated() throws RemoteException {
        return controller.isGameCreated();
    }

    @Override
    public synchronized boolean isLocked() throws RemoteException {
        if(!createGameLock){
            createGameLock = true;
            return false;
        }
        return true;
    }

}
