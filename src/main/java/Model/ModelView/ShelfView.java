package Model.ModelView;

import Model.Shelf;
import Model.Tile;

import java.io.Serializable;

public class ShelfView implements Serializable {
    private Tile[][] grill;
    public ShelfView(Shelf shelf) {
        grill = new Tile[shelf.ROWS][shelf.COLUMNS];
        for (int i = 0; i < shelf.ROWS; i++) {
            for (int j = 0; j < shelf.COLUMNS; j++) {
                grill[i][j] = shelf.getTile(i, j);
            }
        }
    }

    public Tile[][] getGrill(){
        return grill;
        }
}