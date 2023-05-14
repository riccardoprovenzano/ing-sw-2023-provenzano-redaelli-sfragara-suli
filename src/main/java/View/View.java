package View;

import Model.*;
import Model.ModelView.ShelfView;

import java.io.IOException;
import java.util.List;


public abstract class View {
    //TEXTUALUI
    public abstract void run();
    public abstract void showSelectedTiles(Tile[] tiles);
    public abstract void updateShelf(List<ShelfView> shelfView) throws IOException, InterruptedException;
    public abstract void showPoints(int points);

    //public void showAllTokens(Token achievement) {}
    public void lostToken(Token newToken, String player) {
    }
    //si salva per il momento
    public void winnerPanel(String winner){
    }
    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints) {
    }
    public void showException(String s, String nickname) {
    }
    public void updatePanel(){
    }

    //public void receiveChat(String chat) {}
    //Might be useful
}
