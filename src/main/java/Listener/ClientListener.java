package Listener;

import Model.*;

import java.rmi.RemoteException;
import java.util.Set;

public interface ClientListener {
    void removeTiles(BoardView boardView) throws RemoteException;
    //rendere new turn un metodo che aggiorna tutte le info sul game
    void newTurn(GameView gameView);
    void getNewSelectedTiles(GameView gameView) throws RemoteException;
    void insertInShelf(ShelfView shelfView) throws RemoteException;
    String getNickname();
    void addPoints(int points) throws RemoteException;
    void youMadeNewGoal(Token t) throws RemoteException;
    void theyMadeNewGoal(Token t) throws RemoteException;
    void sendPersonalGoal(Personal pGoal) throws RemoteException;
    void sendShared(String[] shareds) throws RemoteException;
}
