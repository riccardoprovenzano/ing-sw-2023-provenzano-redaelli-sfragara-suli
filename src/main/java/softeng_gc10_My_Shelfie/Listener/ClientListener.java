package softeng_gc10_My_Shelfie.Listener;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Token;

import java.util.HashMap;
import java.util.LinkedHashMap;

/**
 * ClientListener class defines an interface for both RMI and Socket RemoteView
 */
public interface ClientListener {
    void removeTiles(BoardView boardView);
    //rendere new turn un metodo che aggiorna tutte le info sul game
    void newTurn(GameView gameView);
    void getNewSelectedTiles(GameView gameView);
    void insertInShelf(ShelfView shelfView);
    String getNickname();
    void addPoints(int points);
    void addFinalPoints(int points, PointsType type);
    void youMadeNewGoal(Token t);
    void theyMadeNewGoal(Token t, String player);
    void sendPersonalGoal(Personal pGoal);
    void sendPersonalPoints(int personalPoints);
    void sendShared(String[] shareds);
    void updateToken(HashMap<String[],Token> token);
    void newMessage(String s);
    void receiveShelf(ShelfView shelfView, int np);
    void receiveException(String s, String nickname);

    default boolean iAmConnected(){return true;}
    void notifyDisconnection();
    void notifyClassification(LinkedHashMap<String, Integer> classification);

}
