package softeng_gc10_My_Shelfie.View;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;

import java.rmi.RemoteException;
import java.util.LinkedHashMap;
import java.util.List;


public abstract class View {
    /**
     * View abstract class defines for both CLI and GUI
     */

    //TEXTUAL UI
    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints) {}
    public void notifyDisconnection() {}
    public void showSelectedTiles(Tile[] tiles) {}
    public void updateScene(){}
    public void showPoints(int points){}

    //GUI MANAGER
    public void createScene(){}
    public void updateBoard(){}
    public void updateShelf(List<ShelfView> shelfViews){}
    public void updateTokenShared(Token t, String nickname){}
    public void notifyTurn() {}

    //BOTH
    public abstract void showException(String s, String nickname);
    public abstract void run();
    public abstract void showChat(String chat);
    public abstract void receiveNewMessage();
    public abstract void lostToken(Token newToken, String player);
    public abstract void showClassification(LinkedHashMap<String,Integer> classification) throws RemoteException;
}
