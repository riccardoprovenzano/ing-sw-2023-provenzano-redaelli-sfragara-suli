package softeng_gc10_My_Shelfie.Model.ModelView;

import softeng_gc10_My_Shelfie.Model.Board;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.Token;

import java.io.Serializable;

/**
 * Class that gets a smaller and immutable version of its corresponding class
 * In this case the class Board
 */

public class BoardView implements Serializable {
    private final Tile[][] spaces;
    private final Token endPoint;

    /**
     * Constructor BoardView creates a new BoardView instance.
     * @param board board to copy
     */
    public BoardView (Board board) {
        super();
        int dim = 9;
        spaces = new Tile[dim][dim];
        for(int i = 0; i< dim; i++){
            for(int j = 0; j< dim; j++){
                spaces[i][j] = board.getTile(i,j);
            }
        }
        this.endPoint = board.getEndPoint();
    }

    /**
     * @return bi-dimensional array of tiles
     */
    public Tile[][] getMatrix(){
        return spaces;
    }

    /**
     * @return token for who finishes the shelf first
     */
    public Token getEndPoint(){
        return this.endPoint;
    }
}
