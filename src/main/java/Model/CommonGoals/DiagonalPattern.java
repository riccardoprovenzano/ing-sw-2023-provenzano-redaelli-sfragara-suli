package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;

import java.io.Serializable;

public class DiagonalPattern extends Shared {

    public DiagonalPattern() {
        super();
        setName("Diagonal Pattern ");
        setDescription(": five tiles of the same type forming a diagonal. ");
    }
    //Pattern: cinque tessere dello stesso tipo che formano una diagonale

    //controllo le diagonali decrescenti: da (1,0) a (5,4) e da (0,0) a (4,4)
    private boolean checkDiagonalDec(Shelf check, TileType type, int x) {
        int j = 0;
        for (int i = x; i < check.ROWS - 1 + x; i++) { //scorri la diagonale decrescente
            if (check.getTile(i, j) != null) {
                if (!check.getTile(i, j).getType().equals(type)) {
                    return false;
                }
            } else {
                return false;
            }
            j++;
        }
        return true;
    }

    //controllo le diagonali crescenti: da (5,0) a (1,4) e da  (4,0) a (0,4)
    private boolean checkDiagonalAsc(Shelf check, TileType type, int x) {
        int j = 0;
        for (int i = x; i > x - check.ROWS + 1; i--) { //scorri la diagonale crescente
            if (check.getTile(i, j) != null) {
                if (!check.getTile(i, j).getType().equals(type)) {
                    return false;
                }
            } else {
                return false;
            }
            j++;
        }
        return true;
    }

    @Override
    public boolean checkPattern(Shelf check) {
        if (check.getTile(0, 0) != null) { //se è vuota non faccio nessun check su quella diagonale
            if (checkDiagonalDec(check, check.getTile(0, 0).getType(), 0)) {
                return true;
            } //se ritorna false, provo con un'altra diagonale
        }
        if (check.getTile(1, 0) != null) {
            if (checkDiagonalDec(check, check.getTile(1, 0).getType(), 1)) {
                return true;
            }
        }
        if (check.getTile(4, 0) != null) {
            if (checkDiagonalAsc(check, check.getTile(4, 0).getType(), 4)) {
                return true;
            }
        }
        if (check.getTile(5, 0) != null) {
            return checkDiagonalAsc(check, check.getTile(5, 0).getType(), 5);
        }
        return false;
    }
}
