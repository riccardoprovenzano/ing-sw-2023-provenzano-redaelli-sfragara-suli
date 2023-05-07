package Network;

import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Model.Personal;
import Model.PointsType;
import Model.Tile;
import Model.Token;

import javax.naming.InsufficientResourcesException;
import java.rmi.NotBoundException;
import java.util.ArrayList;
import java.util.HashMap;

public interface ClientController {
    String getNickname();
    void setState(ClientState state);
    ClientState getState();
    boolean sendJoinRequest() throws NotBoundException, FullGameException;
    boolean setNickname(String nickname);
    void setLocalNickname(String nickname);
    boolean isNotMyTurn();
    boolean iAmFirst();
    void setupMatch(int numOfPlayers);
    void endTurn();
    boolean selectedOrder(int column, int[] listOfIndex) throws InsufficientResourcesException;
    void pickTiles(int x, int y, char direction, int num) throws InsufficientResourcesException;
    void receiveCurrentTurn(GameView gameView);
    BoardView getBoard();
    void setPGoal(Personal pGoal);
    Personal getPGoal();
    String[] getSharedGoals();
    void setSharedGoals(String[] sharedGoals);
    int getCurrentPoints();
    ArrayList<Token> getGoalsDone();
    ShelfView getShelf();
    void setPersonalPoints(int personalPoints);
    int getPersonalPoints();
    void sendChatMessage(String s);
    String showChat();
    HashMap<String , Token> getTokenInGame();
}
