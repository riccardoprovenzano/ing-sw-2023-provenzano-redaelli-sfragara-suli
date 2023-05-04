package Network;

import Controller.Match;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ServerRMIImpl extends UnicastRemoteObject implements ServerRMI, Serializable {
    List<RemoteViewRMI> remoteViewRMIS;
    List<Client> clients;
    HashMap<Client, RemoteViewRMI> clientRemote;
    Match controller;
    private boolean createGameLock;
    public ServerRMIImpl(Match controller) throws RemoteException {
        this.controller = controller;
        remoteViewRMIS = new ArrayList<>();
        clients = new ArrayList<>();
        clientRemote = new HashMap<>();
    }

    @Override
    public boolean registerClient(Client client){
        if(clientRemote.keySet().size() == 0 || clientRemote.keySet().size() < controller.getNumberOfPlayers()){
            RemoteViewRMI rv = null;
            try {
                rv = new RemoteViewRMI(controller);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            rv.setClient(client);
            clients.add(client);
            clientRemote.put(client, rv);
            System.out.println("Registered "+ client);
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
        controller.setupMatch(numOfPlayers);
    }


    @Override
    public boolean isGameCreated() {
        return controller.isGameCreated();
    }

    @Override
    public synchronized boolean isLocked() throws RemoteException{
        if(!createGameLock){
            createGameLock = true;
            return false;
        }
        return true;
    }

}
