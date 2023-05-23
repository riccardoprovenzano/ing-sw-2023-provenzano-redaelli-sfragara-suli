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
    //TEXTUALUI
    public void run() {}
    public abstract void showSelectedTiles(Tile[] tiles);
    public abstract void updateShelf(List<ShelfView> shelfView) throws IOException, InterruptedException;

    public abstract void showPoints(int points);

    //public void showAllTokens(Token achievement) {}
    public void lostToken(Token newToken, String player) {
    }
    //si salva per il momento
    public void winnerPanel(String winner) throws RemoteException {
    }
    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints) {
    }
    public void showException(String s, String nickname) {
    }
    public abstract void updateScene();

    public void notifyDisconnection() {
    }

    public void showClassification(LinkedHashMap<String, Integer> classification) throws RemoteException {

    }

    //public void receiveChat(String chat) {}
    //Might be useful
}
