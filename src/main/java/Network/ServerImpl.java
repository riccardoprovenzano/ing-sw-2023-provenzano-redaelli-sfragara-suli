package Network;

import Controller.Match;
import Model.BoardView;
import Model.GameView;
import Model.Player;
import Model.ShelfView;

import java.io.IOException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class ServerImpl extends UnicastRemoteObject implements Server, Serializable {
    List<RemoteView> remoteViews;
    List<Client> clients;
    Match controller;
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
    public void registerClient(Client client) {
        clients.add(client);
    }

    @Override
    public String getTurn(Client client) throws RemoteException {
        return getCurrentRemoteView(client).getTurn().getNickname();
    }

    @Override
    public void endTurn(Client client) throws RemoteException {
        getCurrentRemoteView(client).endTurn();
    }

    @Override
    public void pickTiles(int x, int y, char direction, int num, Client client) throws RemoteException {
        getCurrentRemoteView(client).pickTiles(x,y,direction,num);
    }

    @Override
    public void setNickname(String nickname) throws IOException, RemoteException {
        //controllo sul nickname
        RemoteView rv = new RemoteView(controller);
        rv.setServer(this);
        rv.setNickname(nickname);
        remoteViews.add(rv);
    }

    @Override
    public void selectedOrder(int column, int[] listOfIndex, Client client) throws RemoteException {
        try {
            getCurrentRemoteView(client).selectedOrder(column,listOfIndex);
        } catch (Exception e) {
            System.out.println("Selected order ServerImpl");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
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
        System.out.println(client.getNickname());

        try{
            client.receiveUpdatedShelf(shelfView);
        }catch (RemoteException e){
            System.out.println("pippo");
            e.printStackTrace();
        }

    }

    @Override
    public void newTurn(GameView gameView, String nickname) throws RemoteException {
        getClientByNickname(nickname).receiveCurrentTurn();
    }

    @Override
    public void getNewSelectedTiles(GameView gameView, String nickname) throws RemoteException {
        getClientByNickname(nickname).receiveSelectedTiles(gameView.getSelectedTiles());
    }
}
