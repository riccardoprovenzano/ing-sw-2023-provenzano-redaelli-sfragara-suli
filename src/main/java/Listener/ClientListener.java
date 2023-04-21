package Listener;

import Model.BoardView;
import Model.GameView;
import Model.ShelfView;
import Model.Token;

import java.rmi.RemoteException;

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
}
