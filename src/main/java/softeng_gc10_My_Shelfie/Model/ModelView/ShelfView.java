package softeng_gc10_My_Shelfie.Model.ModelView;

import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;
import java.io.Serializable;
import java.util.List;

/**
 * Class that gets a smaller and immutable version of its corresponding class
 * In this case the class Shelf
 */

public class ShelfView implements Serializable {
    private final Tile[][] grill;
    private final Token endPoint;
    private final String nickname;
    private final boolean isFirst;
    private final List<Token> sharedTokens;

    /**
     * Constructor ShelfView creates a new ShelfView instance.
     * @param shelf shelf to copy
     * @param nickname player's nickname to who belong the shelf
     * @param isFirst boolean
     */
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

    /**
     * @return player's nickname
     */
    public String getNickname(){
        return nickname;
    }

    /**
     * @return array bi-dimensional of tiles
     */
    public Tile[][] getGrill(){
        return grill;
    }

    /**
     * @return end token
     */
    public Token getEndPoint() {
        return endPoint;
    }

    /**
     * @return boolean
     */
    public boolean isFirst(){
        return this.isFirst;
    }

    /**
     * @return list of achieved common goal's token
     */
    public List<Token> getSharedTokens() {
        return sharedTokens;
    }
}