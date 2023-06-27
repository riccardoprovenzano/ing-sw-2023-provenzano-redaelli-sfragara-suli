package softeng_gc10_My_Shelfie.Model.ModelView;

import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import java.io.Serializable;
import java.util.List;

public class ShelfView implements Serializable {
    private final Tile[][] grill;
    private final Token endPoint;
    private final String nickname;
    private final boolean isFirst;

    private final List<Token> sharedTokens;

    public ShelfView(Shelf shelf, String nickname,boolean isFirst) {
        grill = new Tile[shelf.ROWS][shelf.COLUMNS];
        for (int i = 0; i < shelf.ROWS; i++) {
            for (int j = 0; j < shelf.COLUMNS; j++) {
                grill[i][j] = shelf.getTile(i, j);
            }
        }
        this.endPoint = shelf.getEndPoint();
        this.nickname = nickname;
        this.isFirst = isFirst;
        this.sharedTokens = shelf.getSharedTokens();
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
    public boolean isFirst(){
        return this.isFirst;
    }
    public List<Token> getSharedTokens() {
        return sharedTokens;
    }
}