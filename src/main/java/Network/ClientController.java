package Network;

import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Model.Personal;
import Model.Token;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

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
    void sendChatMessage(String s);
    HashMap<String[] , Token> getTokenInGame();
    void resetState(ClientState state);
    void showChat();
    //method close connection
    void close() throws RemoteException;

    void disconnect();
}
