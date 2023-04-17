package Model;

import java.io.Serializable;

public class ShelfView implements Serializable {
    private Shelf shelf;
    private Tile[][] grill;
    public ShelfView(Shelf shelf) {
        this.shelf = shelf;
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