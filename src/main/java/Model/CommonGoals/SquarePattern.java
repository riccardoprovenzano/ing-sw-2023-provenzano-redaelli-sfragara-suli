package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;

import java.io.Serializable;

public class SquarePattern extends Shared implements Serializable {
    private final int DIMENSION = 2;
    private final int TOT_CHECK = 2;
    private boolean[][] alreadyChecked; //array per capire quali tessere mi hanno già dato corrispondenze
    private int count;

    public SquarePattern() {
        super();
        setName("Square Pattern ");
        setDescription(": two groups each containing 4 tiles of the same type in a 2x2 square.\n" +
                        "The tiles of one square can be different from those of the other square");
        count = 0;
    }

    @Override
    public boolean checkPattern(Shelf check) {
        count =0;
        alreadyChecked = new boolean[check.ROWS][check.COLUMNS];
        for (int i = check.ROWS - 1; i >= DIMENSION - 1; i--) {
            for (int j = 0; j < check.COLUMNS - (DIMENSION - 1); j++) {
                if (check.getTile(i, j) != null) { //controllo che in tale posizione sia presente una tessera
                    if (checkSameType(check, i, j)) { //controllo che la tessera si uguale a quella adiacente (sopra) ad essa, e che non siano già state usate
                        count++; //aumento il numero di occorrenze
                        if (count == TOT_CHECK) {
                            return true;
                        }
                        setChecked(i, j);
                    }

                }
            }
        }
        return false;
    }

    private boolean checkSameType(Shelf check, int row, int column) {//controllo su celle adiacenti (sul quadrato 2x2)
        TileType reference = check.getTile(row, column).getType();
        for (int j = 0; j < DIMENSION; j++) {
            for (int i = 0; i < DIMENSION - 1; i++) {
                if (check.getTile(row - j, column + i + 1) == null || check.getTile(row - j, column + i) == null ||
                        !check.getTile(row - j, column + i).getType().equals(check.getTile(row - j, column + i + 1).getType()) ||
                        !reference.equals(check.getTile(row - j, column + i).getType()) ||
                        alreadyChecked[row - j][column + i] || alreadyChecked[row - j][column + i + 1]) {

                    return false;

                }
            }
        }

        return checkAdiacentTiles(check,row, column, reference);
    }

    private void setChecked(int row, int column) { //setto le celle come già usate
        for (int j = 0; j < DIMENSION; j++) {
            for (int i = 0; i < DIMENSION; i++) {
                alreadyChecked[row - j][column + i] = true;
            }
        }
    }


    private boolean checkAdiacentTiles(Shelf check, int row, int column, TileType reference){
        if(column > 0) {
            for (int i = 0; i < DIMENSION; i++) {
                if (check.getTile(row - i, column  - 1) != null && check.getTile(row - i, column - 1).getType().equals(reference))
                    return false;
            }
        }
        if(row < check.ROWS - 1){
            for (int i = 0; i < DIMENSION; i++) {
                if (check.getTile(row + 1, column + i) != null && check.getTile(row + 1, column + i).getType().equals(reference))
                    return false;
            }
        }
        if(row > 0){
            for (int i = 0; i < DIMENSION; i++) {
                if (check.getTile(row - DIMENSION, column +i) != null && check.getTile(row - DIMENSION, column + i).getType().equals(reference))
                    return false;
            }
        }
        if(column + DIMENSION< check.COLUMNS-1){
            for (int i = 0; i < DIMENSION; i++) {
                if (check.getTile(row - i, column + DIMENSION) != null && check.getTile(row - i, column + DIMENSION).getType().equals(reference))
                    return false;
            }
        }
        return true;
    }
}