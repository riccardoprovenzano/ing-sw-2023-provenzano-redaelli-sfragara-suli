package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.Tile;
import Model.TileType;

import java.io.Serializable;

public class CornersPattern extends Shared {
    public CornersPattern() {
        super();
        setName("Corners Pattern ");
        setDescription(": four tiles of the same type in the four corners of the bookshelf. ");
    }

    @Override
    public boolean checkPattern(Shelf check) {
        Tile reference = check.getTile(0, 0); // prendo il tipo di tessera in posizione 0
        if (reference == null) {
            return false;
        }
        TileType referenceType = check.getTile(0, 0).getType();
        if (check.getTile(check.ROWS - 1, check.COLUMNS - 1) != null && check.getTile(check.ROWS - 1, check.COLUMNS - 1).getType().equals(referenceType)) { //controllo che la tessera in posizione 5,6 sia uguale a quella in 0,0
            if (check.getTile(check.ROWS - 1, 0) != null && check.getTile(check.ROWS - 1, 0).getType().equals(referenceType)) {//controllo che la tessera in posizione 0,6 sia uguale a quella in 0,0
                if (check.getTile(0, check.COLUMNS - 1) != null && check.getTile(0, check.COLUMNS - 1).getType().equals(referenceType)) {//controllo che la tessera in posizione 5,0 sia uguale a quella in 0,0
                    return true;
                }
            }
        }
        return false;
    }
}


