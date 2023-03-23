package Model;

import java.util.*;
import java.lang.IllegalArgumentException;

public class LinearPatterns extends Shared{
    //maximum number of different tiles for each line
    private int maxDiffTiles;

    //minimum number of distinct lines
    private int minLines;

    //Lines orientation's indicator
    private char direction;

    //constructor
    public LinearPatterns(int maxDiffTiles,int minLines, char direction){
        this.maxDiffTiles = maxDiffTiles;
        this.minLines = minLines;
        this.direction = direction;
    }

    @Override
    public boolean checkPattern(Shelf check) throws IllegalArgumentException{
        int countLines = 0;
        Tile[][] toBeChecked= check.getGrill();

        switch (direction){
            //horizontal case
            case 'h':
            {
                //watching for null, if row incomplete the algorithm stops
                for(int i=ROWS-1;i>0;i--) {
                    for(int j=0;j<COLUMNS;j++)
                    {
                        if(toBeChecked[i][j] == null)
                            return false;
                    }

                //row complete confirmed and checking if we respect the maximum different tile types condition, and if so increases lines counter
                if(areMaxDiff(Arrays.copyOfRange(toBeChecked[i], 0, COLUMNS)))
                    countLines++;
                //goal scored
                if (countLines >= minLines)
                    return true;
                }
            }

            //vertical case
            case 'v':
            {
                for(int i=0;i<COLUMNS;i++)
                {
                    //check if column is complete and valid to be checked, if not goes on with the others columns
                    if(check.getFirstFree(i)==-1) {

                        //info: apparently .map... needs a not mutable variable in the context
                        int finalI = i;

                        //checks if maximum different tiles condition is respected, if so increases lines counter
                        if(areMaxDiff(Arrays.stream(toBeChecked).map(column -> column[finalI]).toArray(Tile[]::new)))
                            countLines++;

                        //goal scored
                        if (countLines >= minLines)
                            return true;
                    }
                }

            }
            default:
                throw new IllegalArgumentException();

        }

    }

    //method to check different tiles, if maximum different type tiles is respected, return true
    //in any other case, return false
    public boolean areMaxDiff(Tile[] matrixRow)
    {
        //counts different tile types
        long countDiff = Arrays.stream(matrixRow)
                .map(Tile::getType)
                .distinct()
                .count();

        //confronts the counter with game's condition and returns true if respected
        if((maxDiffTiles==5 || maxDiffTiles==6) && countDiff==maxDiffTiles)
            return true;
        else return maxDiffTiles == 3 && countDiff <= maxDiffTiles;
        }
    }
