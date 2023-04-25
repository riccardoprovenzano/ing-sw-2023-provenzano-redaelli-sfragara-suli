package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.Tile;

import java.io.Serializable;
import java.util.*;
import java.lang.IllegalArgumentException;

public class LinearPatterns extends Shared {
    //maximum number of different tiles for each line
    private final int maxDiffTiles;

    //minimum number of distinct lines
    private final int minLines;

    //Lines orientation's indicator
    private final char direction;

    //constructor
    public LinearPatterns(int maxDiffTiles, int minLines, char direction) {
        super();
        this.maxDiffTiles = maxDiffTiles;
        this.minLines = minLines;
        this.direction = direction;
        String dir;
        int dim;

        if (direction=='v'){
            dir = "vertical";
            dim = 6;
        }
        else {
            dir = "horizontal";
            dim = 5;
        }

        setName("Linear Patter with " + minLines+" "+ dir + " lines with maximum " + maxDiffTiles + " different types ");
        setDescription(": "+minLines +" "+ dir +" each formed by " + dim + " tiles of maximum " + maxDiffTiles + " different types.\n"
                        +"One column can show the same or a different combination of another column.");
    }

    @Override
    public boolean checkPattern(Shelf check) throws IllegalArgumentException {
        int countLines = 0;
        Tile[][] toBeChecked = check.getGrill();

        //horizontal case
        if (direction == 'h') {
            //watching for null, if row incomplete the algorithm stops
            for (int i = check.ROWS - 1; i > 0; i--) {
                for (int j = 0; j < check.COLUMNS; j++) {
                    if (toBeChecked[i][j] == null)
                        return false;
                }

                //row complete confirmed and checking if we respect the maximum different tile types condition, and if so increases lines counter
                if (areMaxDiff(Arrays.copyOfRange(toBeChecked[i], 0, check.COLUMNS)))
                    countLines++;
                //goal scored
                if (countLines >= minLines)
                    return true;
            }
        }

        //vertical case
        else {
            for (int i = 0; i < check.COLUMNS; i++) {
                //check if column is complete and valid to be checked, if not goes on with the others columns
                if (check.getFirstFree(i) == -1) {

                    //info: apparently .map... needs a not mutable variable in the context
                    int finalI = i;

                    //checks if maximum different tiles condition is respected, if so increases lines counter
                    if (areMaxDiff(Arrays.stream(toBeChecked).map(column -> column[finalI]).toArray(Tile[]::new)))
                        countLines++;

                    //goal scored
                    if (countLines >= minLines)
                        return true;
                }
            }
        }
        return false;
    }


    //method to check different tiles, if maximum different type tiles is respected, return true
    //in any other case, return false
    private boolean areMaxDiff(Tile[] matrixRow) {
        //counts different tile types
        long countDiff = Arrays.stream(matrixRow)
                .map(Tile::getType)
                .distinct()
                .count();

        //confronts the counter with game's condition and returns true if respected
        if ((maxDiffTiles == 5 || maxDiffTiles == 6) && countDiff == maxDiffTiles)
            return true;
        else return maxDiffTiles == 3 && countDiff <= maxDiffTiles;
    }
}
