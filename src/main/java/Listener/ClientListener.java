package Listener;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.rmi.RemoteException;
import java.util.HashMap;

public interface ClientListener {
    void removeTiles(BoardView boardView) throws RemoteException;
    //rendere new turn un metodo che aggiorna tutte le info sul game
    void newTurn(GameView gameView) throws RemoteException;
    void getNewSelectedTiles(GameView gameView) throws RemoteException;
    void insertInShelf(ShelfView shelfView) throws RemoteException, InsufficientResourcesException;
    String getNickname();
    void addPoints(int points) throws RemoteException;
    void addFinalPoints(int points, PointsType type) throws RemoteException;
    void youMadeNewGoal(Token t) throws RemoteException;
    void theyMadeNewGoal(Token t, String player) throws RemoteException;
    void sendPersonalGoal(Personal pGoal) throws RemoteException;
    void sendPersonalPoints(int personalPoints) throws RemoteException;
    void sendShared(String[] shareds) throws RemoteException;
    void theWinnerIs(String nickname) throws RemoteException;

    void updateToken(HashMap<String, Token> token) throws RemoteException;
    void newMessage() throws RemoteException;
}
