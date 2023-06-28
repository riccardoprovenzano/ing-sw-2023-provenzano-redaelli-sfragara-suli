package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;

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

    /**
     * Constructor LinearPatterns creates a new LinearPatterns instance.
     * @param maxDiffTiles int
     * @param minLines int
     * @param direction char
     */
    public LinearPatterns(int maxDiffTiles, int minLines, char direction) {
        super();
        this.maxDiffTiles = maxDiffTiles;
        this.minLines = minLines;
        this.direction = direction;

        if (direction=='v'){
            if(minLines==3){
                setDescription("""

                        ╔═══════════════════════════════════════════════════════╗
                        ║    ╔════╗                                             ║
                        ║    ║    ║                                             ║
                        ║    ╠════╣                                             ║
                        ║    ║    ║                                             ║
                        ║    ╠════╣         ╔═══╗  Three columns each formed    ║
                        ║    ║    ║   MAX 3 ║ ╳ ║  by 6 tiles of maximum three  ║
                        ║    ╠════╣         ╚═══╝  different types. One column  ║
                        ║    ║    ║      x3        can show the same or a       ║
                        ║    ╠════╣                different combination of     ║
                        ║    ║    ║                another column.              ║
                        ║    ╠════╣                                             ║
                        ║    ║    ║                                             ║
                        ║    ╚════╝                                             ║
                        ╚═══════════════════════════════════════════════════════╝
                        """);
                String[] smallDescr = {
                                "╔═════════════════════╗",
                                "║     ╔══╗            ║" ,
                                "║     ╠══╣   MAX 3    ║" ,
                                "║     ╠══╣   ╔══╗     ║" ,
                                "║     ╠══╣   ╚══╝     ║" ,
                                "║     ╠══╣    x3      ║" ,
                                "║     ╠══╣            ║" ,
                                "║     ╚══╝            ║" ,
                                "║  COLUMNS MAX3 DIFF  ║" ,
                                "╚════════╦═══╦════════╝" ,
                                "         ╚═══╝"
                };
                setSmallDescr(smallDescr);
                setName("Columns max3 diff:");
            }
            else if (minLines==2){
                setDescription("""

                        ╔═══════════════════════════════════════════════════════╗
                        ║    ╔════╗                                             ║
                        ║    ║ >< ║                                             ║
                        ║    ╠════╣                                             ║
                        ║    ║ >< ║                                             ║
                        ║    ╠════╣                                             ║
                        ║    ║ >< ║                                             ║
                        ║    ╠════╣     x2   Two columns each formed by 6       ║
                        ║    ║ >< ║          different types of tiles.          ║
                        ║    ╠════╣                                             ║
                        ║    ║ >< ║                                             ║
                        ║    ╠════╣                                             ║
                        ║    ║ >< ║                                             ║
                        ║    ╚════╝                                             ║
                        ╚═══════════════════════════════════════════════════════╝
                        """);
                String[] smallDescr = {
                                "╔═════════════════════╗" ,
                                "║     ╔══╗            ║" ,
                                "║     ╠══╣            ║" ,
                                "║     ╠══╣            ║" ,
                                "║     ╠══╣   x2       ║" ,
                                "║     ╠══╣            ║" ,
                                "║     ╠══╣            ║" ,
                                "║     ╚══╝            ║" ,
                                "║COLUMNS WITH ALL DIFF║" ,
                                "╚════════╦═══╦════════╝" ,
                                "         ╚═══╝"
                };

                setSmallDescr(smallDescr);
                setName("Columns with all diff:");
            }
        }
        else {
            if(minLines == 4){
                setDescription("""

                        ╔═══════════════════════════════════════════════════════╗
                        ║                                                       ║
                        ║                                                       ║
                        ║               ╔═══╗                                   ║
                        ║         MAX 3 ║ ╳ ║                                   ║
                        ║               ╚═══╝        Four lines each formed     ║
                        ║ ╔════╦════╦════╦════╦════╗ by 5 tiles of maximum      ║
                        ║ ║    ║    ║    ║    ║    ║ three different types. One ║
                        ║ ╚════╩════╩════╩════╩════╝ line can show the same or  ║
                        ║                            a different combination    ║
                        ║             x4             of another line.           ║
                        ║                                                       ║
                        ║                                                       ║
                        ║                                                       ║
                        ╚═══════════════════════════════════════════════════════╝
                        """);
                String[] smallDescr = {
                                "╔═════════════════════╗" ,
                                "║                     ║" ,
                                "║     ╔══╗ MAX 3      ║" ,
                                "║     ╚══╝            ║" ,
                                "║  ╔══╦══╦══╦══╦══╗   ║" ,
                                "║  ╚══╩══╩══╩══╩══╝   ║" ,
                                "║         x4          ║" ,
                                "║                     ║" ,
                                "║    ROWS MAX3 DIFF   ║" ,
                                "╚════════╦═══╦════════╝" ,
                                "         ╚═══╝"
                };
                setSmallDescr(smallDescr);
                setName("Rows max3 diff:");
            }
            else if (minLines == 2){
                setDescription("""

                        ╔═══════════════════════════════════════════════════════╗
                        ║                                                       ║
                        ║                                                       ║
                        ║                                                       ║
                        ║                                                       ║
                        ║                            Two lines each formed      ║
                        ║ ╔════╦════╦════╦════╦════╗ by 5 different types of    ║
                        ║ ║ >< ║ >< ║ >< ║ >< ║ >< ║ tiles. One line can show   ║
                        ║ ╚════╩════╩════╩════╩════╝ the same or different      ║
                        ║                            combination of the other   ║
                        ║             x2             line.                      ║
                        ║                                                       ║
                        ║                                                       ║
                        ║                                                       ║
                        ╚═══════════════════════════════════════════════════════╝
                        """);
                String[] smallDescr = {
                                "╔═════════════════════╗" ,
                                "║                     ║" ,
                                "║                     ║" ,
                                "║         x2          ║" ,
                                "║  ╔══╦══╦══╦══╦══╗   ║" ,
                                "║  ╚══╩══╩══╩══╩══╝   ║" ,
                                "║                     ║" ,
                                "║                     ║" ,
                                "║ ROWS WITH ALL DIFF  ║" ,
                                "╚════════╦═══╦════════╝" ,
                                "         ╚═══╝"
                };
                setSmallDescr(smallDescr);
                setName("Rows with all diff:");
            }
        }

    }

    /**
     * Checks if the player did the common goal
     * @param check shelf to be checked
     * @return common goal achieved? true : false
     * @throws IllegalArgumentException functional programming to transform rows and columns in arrays
     */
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

    /**
     * check different tiles, if maximum different type tiles is respected, return true
     * in any other case, return false
     * @param matrixRow row to check
     * @return Is maximum different type tiles respected? true : false
     */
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
