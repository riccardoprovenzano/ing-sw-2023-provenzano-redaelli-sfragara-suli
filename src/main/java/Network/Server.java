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

    void setupMatch(Client client, int numOfPlayers) throws RemoteException;

    RemoteViewForClient setNickname(String nickname, Client client) throws RemoteException;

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
