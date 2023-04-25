package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;


import java.io.Serializable;

public class ChessBoardPattern extends Shared {
    private final int DIMENSION = 3;

    public ChessBoardPattern() {
        super();
        setName("ChessBoard Pattern ");
        setDescription(": five tiles of the same type forming an X");
    }

    @Override
    public boolean checkPattern(Shelf check) {
        for (int j = check.ROWS - 1; j >= (DIMENSION - 1); j--) { //ottimizzazione (le tessere si inseriscono prima in fondo)
            for (int i = 0; i < check.COLUMNS - (DIMENSION - 1); i++) {
                if (check.getTile(j, i) != null) { //controllo che in tale posizione sia presente una tessera
                    if (checkSameType(check, j, i)) { //controllo che le tessere siano disposte a X, e che non siano già state usate
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean checkSameType(Shelf check, int row, int column) { //controllo su celle a X
        TileType reference = check.getTile(row, column).getType();
        for (int i = 0; i < DIMENSION; i++) {
            if (i % 2 == 0) {
                if (check.getTile(row - i, column + (DIMENSION - 1)) == null
                        || !check.getTile(row - i, column).getType().equals(check.getTile(row - i, column + (DIMENSION - 1)).getType())
                        || !reference.equals(check.getTile(row - i, column + (DIMENSION - 1)).getType())) {
                    return false;
                }
            } else {
                if (check.getTile(row - i, column + i) == null || !reference.equals(check.getTile(row - i, column + i).getType())) {
                    return false;
                }
            }
        }
        return true;
    }

}
