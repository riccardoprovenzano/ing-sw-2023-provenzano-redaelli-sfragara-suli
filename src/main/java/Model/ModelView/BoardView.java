package Model.ModelView;

import Model.Board;
import Model.Tile;
import Model.Token;

import java.io.Serializable;

public class BoardView implements Serializable {
    private final Tile[][] spaces;
    private final Token endPoint;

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

    public Tile[][] getMatrix(){
        return spaces;
    }
    public Token getEndPoint(){
        return this.endPoint;
    }
}
