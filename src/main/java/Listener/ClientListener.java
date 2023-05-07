package Listener;

import Model.*;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.rmi.RemoteException;
import java.util.HashMap;

public interface ClientListener {
    void removeTiles(BoardView boardView);
    //rendere new turn un metodo che aggiorna tutte le info sul game
    void newTurn(GameView gameView);
    void getNewSelectedTiles(GameView gameView);
    void insertInShelf(ShelfView shelfView) throws InsufficientResourcesException;
    String getNickname();
    void addPoints(int points);
    void addFinalPoints(int points, PointsType type);
    void youMadeNewGoal(Token t);
    void theyMadeNewGoal(Token t, String player);
    void sendPersonalGoal(Personal pGoal);
    void sendPersonalPoints(int personalPoints);
    void sendShared(String[] shareds);
    void theWinnerIs(String nickname);
    void updateToken(HashMap<String, Token> token);
    void newMessage();
    public void receiveOtherShelf(ShelfView shelfView);
}
