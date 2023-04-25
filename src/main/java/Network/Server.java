package Network;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Server extends Remote {
    //primi metodi servono per la configurazione della partita
    boolean registerClient(Client client) throws RemoteException;
    String getTurn(Client client) throws RemoteException;

    boolean areYouFirst(Client client) throws RemoteException;

    void setupMatch(Client client, int numOfPlayers) throws RemoteException;

    void endTurn(Client client) throws RemoteException;

    void pickTiles(int x, int y, char direction, int num, Client client) throws RemoteException, InsufficientResourcesException;

    boolean setNickname(String nickname) throws RemoteException;

    void selectedOrder(int column, int[] listOfIndex, Client client) throws RemoteException, InsufficientResourcesException;

    String getNickname(Client client) throws RemoteException;

    void removeTiles(BoardView boardView, String nickname) throws RemoteException;

    void insertInShelf(ShelfView shelfView, String nickname) throws RemoteException, InsufficientResourcesException;
    void addPoints(int points, String nickname) throws RemoteException;
    void newTurn(GameView gameView, String nickname) throws RemoteException;

    void getNewSelectedTiles(GameView gameView, String nickname) throws RemoteException;

    void youMadeNewGoal(Token t,String nickname) throws RemoteException;
    void theyMadeNewGoal(Token t, String nickname) throws RemoteException;
    void sendPersonalGoal(Personal pGoal, String nickname) throws RemoteException;
    void sendShared(String[] shareds, String nickname) throws RemoteException;
    boolean isGameCreated() throws RemoteException;
    boolean isLocked() throws RemoteException;

    void theWinnerIs(String winner, String nickname) throws RemoteException;

    void youAreTheWinner(String winner, String nickname) throws RemoteException;
}
