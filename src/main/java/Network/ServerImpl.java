package Network;

import Controller.Match;
import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class ServerImpl extends UnicastRemoteObject implements Server, Serializable {
    List<RemoteView> remoteViews;
    List<Client> clients;
    HashMap<Client, RemoteView> clientRemote;
    Match controller;
    private boolean createGameLock;
    public ServerImpl(Match controller) throws RemoteException {
        super();
        this.controller = controller;
        remoteViews = new ArrayList<>();
        clients = new ArrayList<>();
        clientRemote = new HashMap<>();
    }
    private Client getClientByNickname(String nickname) throws RemoteException {
        for(Client c : clients){
            if(c.getNickname().equals(nickname))
                return c;
        }
        return null;
    }

    @Override
    public boolean registerClient(Client client) throws RemoteException{
        if(clientRemote.keySet().size() == 0 || clientRemote.keySet().size() < controller.getNumberOfPlayers()){
            RemoteView rv = new RemoteView(controller);
            rv.setClient(client);
            //da togliere
            rv.setServer(this);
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
    public void removeTiles(BoardView boardView, String nickname) throws RemoteException {
        getClientByNickname(nickname).removeTiles(boardView);
    }

    @Override
    public void insertInShelf(ShelfView shelfView, String nickname) throws RemoteException {
        Client client = getClientByNickname(nickname);
        try{
            client.receiveUpdatedShelf(shelfView);
        }catch (RemoteException e){
            e.printStackTrace();
        }

    }
    @Override
    public void addPoints(int points, String nickname) throws RemoteException {
        Client client = getClientByNickname(nickname);
        client.receivePoints(points);
    }

    @Override
    public void newTurn(GameView gameView, String nickname) throws RemoteException {
        getClientByNickname(nickname).receiveCurrentTurn(gameView);
    }

    @Override
    public void getNewSelectedTiles(GameView gameView, String nickname) throws RemoteException {
        getClientByNickname(nickname).receiveSelectedTiles(gameView.getSelectedTiles());
    }

    @Override
    public void youMadeNewGoal(Token t, String nickname) throws RemoteException {
        getClientByNickname(nickname).addToken(t);
    }

    @Override
    public void theyMadeNewGoal(Token t, String nickname) throws RemoteException {
        getClientByNickname(nickname).lostToken(t);
    }

    @Override
    public void sendPersonalGoal(Personal pGoal, String nickname) throws RemoteException {
        getClientByNickname(nickname).receivePersonalGoal(pGoal);
    }

    public void sendShared(String[] shareds, String nickname) throws RemoteException {
        getClientByNickname(nickname).receiveSharedGoals(shareds);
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
        return createGameLock;
    }

    public void theWinnerIs(String winner, String nickname) throws RemoteException {
        getClientByNickname(nickname).theWinnerIs(winner);
    }

    public void youAreTheWinner(String winner, String nickname) throws RemoteException {
        getClientByNickname(nickname).youAreTheWinner(winner);
    }

}
