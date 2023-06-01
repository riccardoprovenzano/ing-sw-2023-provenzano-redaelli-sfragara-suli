package softeng_gc10_My_Shelfie.View;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.LinkedHashMap;
import java.util.List;


public abstract class View {
    //TEXTUAL UI
    public void winnerPanel(String winner) throws RemoteException {}
    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints) {
    }
    public void showException(String s, String nickname) {
    }
    public void notifyDisconnection() {}
    public void showClassification(LinkedHashMap<String, Integer> classification)  {}
    public void showSelectedTiles(Tile[] tiles) {}
    public void updateScene(){}

    //GUI MANAGER
    public void createScene(){}
    public void updateBoard(){}
    public void updateShelf(List<ShelfView> shelfViews){}
    public void updateTokenShared(Token t, String nickname){}
    public void notifyTurn() {}

    //BOTH
    public abstract void run();
    public abstract void showChat(String chat);
    public abstract void showPoints(int points);
    public abstract void lostToken(Token newToken, String player);






    //public void receiveChat(String chat) {}
    //Might be useful
}
