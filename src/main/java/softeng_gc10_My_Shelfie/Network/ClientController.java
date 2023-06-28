package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Model.Token;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * ClientController class defines an interface for both RMI and Socket ClientController
 */
public interface ClientController {
    String getNickname();
    void setState(ClientState state);
    ClientState getState();
    boolean sendJoinRequest() throws NotBoundException, FullGameException;
    boolean setNickname(String nickname);
    boolean isNotMyTurn();
    boolean iAmFirst();
    void setupMatch(int numOfPlayers);
    boolean selectedOrder(int column, int[] listOfIndex);
    void pickTiles(int x, int y, char direction, int num);
    void receiveCurrentTurn(GameView gameView);
    String getCurrentTurn();
    BoardView getBoard();
    void setPGoal(Personal pGoal);
    Personal getPGoal();
    String[] getSharedGoals();
    void setSharedGoals(String[] sharedGoals);
    int getCurrentPoints();
    ArrayList<Token> getGoalsDone();
    List<ShelfView> getShelf();
    void setPersonalPoints(int personalPoints);
    int getPersonalPoints();
    void sendChatMessage(String s, String name);
    HashMap<String[] , Token> getTokenInGame();
    void resetState(ClientState state);
    void showChat();

    void disconnect();

    boolean getGameReady();
    String[] getAllNicknames();
}
