package Model.ModelView;

import Model.Shelf;
import Model.Tile;
import Model.Token;
import java.io.Serializable;
import java.util.*;

public class ShelfView implements Serializable {
    private final Tile[][] grill;
    private final Token endPoint;
   private final String nickname;

    //private final List<Token> sharedTokens;

    public ShelfView(Shelf shelf, String nickname) {
        grill = new Tile[shelf.ROWS][shelf.COLUMNS];
        for (int i = 0; i < shelf.ROWS; i++) {
            for (int j = 0; j < shelf.COLUMNS; j++) {
                grill[i][j] = shelf.getTile(i, j);
            }
        }
        this.endPoint = shelf.getEndPoint();
        this.nickname = nickname;
        //this.sharedTokens = shelf.getSharedTokens();
    }
    public String getNickname(){
        return nickname;
    }

    public Tile[][] getGrill(){
        return grill;
    }

    public Token getEndPoint() {
        return endPoint;
    }
    //public List<Token> getSharedTokens() {
       // return sharedTokens;
    //}
}