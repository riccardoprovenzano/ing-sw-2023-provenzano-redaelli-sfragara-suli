package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.TileType;

import java.io.Serializable;

public class SquarePattern extends Shared implements Serializable {
    private final int DIMENSION = 2;
    private boolean[][] alreadyChecked;
    private int count;
    /**
     * Constructor SquarePattern creates a new SquarePattern instance.
     */
    public SquarePattern() {
        super();
        setName("Square Pattern:");
        setDescription("""

                ╔═══════════════════════════════════════════════════════╗
                ║                                                       ║
                ║                                                       ║
                ║                                                       ║
                ║                                                       ║
                ║    ╔════╦════╗  Two groups each containing 4 tiles of ║
                ║    ║ ══ ║ ══ ║  the same type in a 2x2 square.        ║
                ║    ╠════╬════╣  The tiles of one square can be        ║
                ║    ║ ══ ║ ══ ║  different from those of the other     ║
                ║    ╚════╩════╝  square.                               ║
                ║                                                       ║
                ║        x2                                             ║
                ║                                                       ║
                ║                                                       ║
                ╚═══════════════════════════════════════════════════════╝
                """);
        String[] smallDescr = {
                        "╔═════════════════════╗" ,
                        "║                     ║" ,
                        "║      ╔═══╦═══╗      ║" ,
                        "║      ║ ═ ║ ═ ║      ║" ,
                        "║   x2 ╠═══╬═══╣      ║" ,
                        "║      ║ ═ ║ ═ ║      ║" ,
                        "║      ╚═══╩═══╝      ║" ,
                        "║                     ║" ,
                        "║  TWO SQUARE OF FOUR ║" ,
                        "╚════════╦═══╦════════╝" ,
                        "         ╚═══╝"
        };
        setSmallDescr(smallDescr);
        count = 0;
    }

    /**
     * Check the number of pattern's occurrence, if there are two groups each containing 4 tiles of
     * the same type in a 2x2 square (The tiles of one square can be different from those of the other square) the SquarePattern is verified.
     * @param check Shelf where to check the pattern
     * @return true if the pattern is verified, false otherwise
     */
    @Override
    public boolean checkPattern(Shelf check) {
        count =0;
        alreadyChecked = new boolean[check.ROWS][check.COLUMNS];
        for (int i = check.ROWS - 1; i >= DIMENSION - 1; i--) {
            for (int j = 0; j < check.COLUMNS - (DIMENSION - 1); j++) {
                if (check.getTile(i, j) != null) {
                    if (checkSameType(check, i, j)) {
                        count++;
                        int TOT_CHECK = 2;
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

    /**
     * Check that there are at least 4 adjacent tiles, they must be of the same type, and not already checked
     * @param check Shelf where to check the pattern
     * @param row index of the row where to start checking
     * @param column index of the column where to start checking
     * @return calls the method checkAdjacentTiles
     */
    private boolean checkSameType(Shelf check, int row, int column) {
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

        return checkAdjacentTiles(check,row, column, reference);
    }

    /**
     * After each check done, this method is called in order to keep trace of all the tiles already checked.
     * @param row index of the row where to start marking the tiles
     * @param column  index of the column where to start marking the tiles
     */
    private void setChecked(int row, int column) {
        for (int j = 0; j < DIMENSION; j++) {
            for (int i = 0; i < DIMENSION; i++) {
                alreadyChecked[row - j][column + i] = true;
            }
        }
    }

    /**
     * Check that the square is isolated, and all the adjacent tiles are different from the square's tiles.
     * @param check Shelf where to check the pattern
     * @param row index of the row where to start checking
     * @param column index of the column where to start checking
     * @param reference TileType of the square that we are checking
     * @return false, if we are not checking a square, true otherwise
     */
    private boolean checkAdjacentTiles(Shelf check, int row, int column, TileType reference){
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