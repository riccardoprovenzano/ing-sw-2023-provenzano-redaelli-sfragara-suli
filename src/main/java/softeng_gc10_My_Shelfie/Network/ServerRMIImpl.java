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

    /**
     * Constructor ServerRMIImpl creates a new ServerRMIImpl instance.
     * @param controller controller reference
     */
    public ServerRMIImpl(Match controller) throws RemoteException {
        this.controller = controller;
        remoteViewRMIS = new ArrayList<>();
        clients = new ArrayList<>();
        clientRemote = new HashMap<>();
    }
    /**
     * Sets server socket
     * @param serverSocket server socket
     */
    public void setServerSocket(ServerSocketImpl serverSocket){
        this.serverSocket = serverSocket;
    }
    /**
     * Registers a new client, creating its remote view and adding the client to server's list client
     * and both client and remote view to client remote
     * @param client client to register
     * @return true if the procedure ends successful, otherwise false
     */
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

    /**
     * Check if the nickname given is available, if it is, then is set.
     * @param nickname nickname chosen by the user
     * @param client client to be connected to the nickname
     * @return null if the nickname is already taken, the RemoteView of the client otherwise.
     */
    @Override
    public RemoteViewForClient setNickname(String nickname, Client client) {
        if(controller.checkExistingPlayer(nickname))
            return null;
        clientRemote.get(client).setNickname(nickname);

        return clientRemote.get(client);

    }

    /**
     * Set the number of players
     * @param numOfPlayers number of players to be set for the game.
     */
    public void setupMatch(int numOfPlayers){
        this.numOfPlayers = numOfPlayers;
        controller.setupMatch(numOfPlayers);
    }

    /**
     * Check if the game has already been created
     * @return true if the game is already been created, false otherwise.
     */
    @Override
    public boolean isGameCreated() {
        return controller.isGameCreated();
    }

    /**
     * Check if someone is creating the game
     * @return true if someone is still creating the game, false otherwise
     */
    @Override
    public boolean isLocked() throws RemoteException{
        return controller.isLocked();
    }

    /**
     * Check if some client is disconnected, then return
     * @throws RemoteException exception that can be thrown by "notifyAllClients()"
     */
    public void disconnectedClient() throws RemoteException {
        while (true) {
            for (Client client : clientRemote.keySet()) {
                if (!clientRemote.get(client).iAmConnected()) {
                    clients.remove(client);
                    clientRemote.remove(client);
                    serverSocket.close(); //close Server Socket and all socket clients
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

    /**
     * Notify all the clients in case of a disconnection
     * @throws RemoteException exception that can be thrown by "notifyDisconnection()"
     */
    public void notifyAllClients() throws RemoteException{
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

    /**
     * Method use to close the server, it disconnects all the clients, and then disconnect itself
     */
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

    /**
     * Method used to check if a client is still connected
     * @return true
     * @throws RemoteException if an error occurred in RMI connection
     */
    @Override
    public boolean connected() throws RemoteException {
        return true;
    }

}
