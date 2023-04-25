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
import java.util.List;
import java.util.Objects;

public class ServerImpl extends UnicastRemoteObject implements Server, Serializable {
    List<RemoteView> remoteViews;
    List<Client> clients;
    Match controller;
    //da sistemare il synchronized
    private boolean createGameLock;
    public ServerImpl(Match controller) throws RemoteException {
        super();
        this.controller = controller;
        remoteViews = new ArrayList<>();
        clients = new ArrayList<>();
    }

    private RemoteView getCurrentRemoteView(Client client) throws RemoteException {
        for(RemoteView remoteView : remoteViews){
            if(remoteView.getNickname().equals(client.getNickname()))
                return remoteView;
        }
        return null;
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
        if(clients.size() == 0 || clients.size() < controller.getNumberOfPlayers()){
            clients.add(client);
            System.out.println("Registered "+ client);
            return true;
        }
        return false;
    }

    @Override
    public String getTurn(Client client) throws RemoteException {
        return Objects.requireNonNull(getCurrentRemoteView(client)).getTurn().getNickname();
    }

    @Override
    public boolean areYouFirst(Client client) throws RemoteException {
        return getCurrentRemoteView(client).areYouFirst();
    }

    @Override
    public void setupMatch(Client client, int numOfPlayers) throws RemoteException {
        getCurrentRemoteView(client).setupMatch(numOfPlayers);
    }


    @Override
    public void endTurn(Client client) throws RemoteException {
        getCurrentRemoteView(client).endTurn();
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num, Client client) throws RemoteException, InsufficientResourcesException {
        getCurrentRemoteView(client).pickTiles(x,y,direction,num);
    }

    @Override
    public boolean setNickname(String nickname) throws RemoteException {
        boolean outcome;
        //controllo sul nickname
        RemoteView rv = new RemoteView(controller);
        rv.setServer(this);
        try {
            outcome =  rv.setNickname(nickname);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if(outcome){
            remoteViews.add(rv);
        }
        return outcome;

    }

    @Override
    public void selectedOrder(int column, int[] listOfIndex, Client client) throws RemoteException, InsufficientResourcesException {
        //try {
            getCurrentRemoteView(client).selectedOrder(column,listOfIndex);
        //} catch (Exception e) {
        //    e.printStackTrace();
        //    throw new RuntimeException(e);
        //}
    }

    @Override
    public String getNickname(Client client) throws RemoteException {
        return getCurrentRemoteView(client).getNickname();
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
