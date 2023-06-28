package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.TileType;
public class ChessBoardPattern extends Shared {
    private final int DIMENSION = 3;
    /**
     * Constructor ChessBoardPattern creates a new ChessBoardPattern instance.
     */
    public ChessBoardPattern() {
        super();
        setName("ChessBoard Pattern:");
        setDescription("""

                ╔═══════════════════════════════════════════════════════╗
                ║                                                       ║
                ║                                                       ║
                ║                                                       ║
                ║    ╔════╗    ╔════╗                                   ║
                ║    ║ ══ ║    ║ ══ ║                                   ║
                ║    ╚════╬════╬════╝                                   ║
                ║         ║ ══ ║         Five tiles of the same type    ║
                ║    ╔════╬════╬════╗    forming an X.                  ║
                ║    ║ ══ ║    ║ ══ ║                                   ║
                ║    ╚════╝    ╚════╝                                   ║
                ║                                                       ║
                ║                                                       ║
                ║                                                       ║
                ╚═══════════════════════════════════════════════════════╝
                """);
        String[] smallDesc = {"╔═════════════════════╗",
                              "║    ╔═══╗   ╔═══╗    ║",
                              "║    ║ ═ ║   ║ ═ ║    ║",
                              "║    ╚═══╬═══╬═══╝    ║",
                              "║        ║ ═ ║        ║",
                              "║    ╔═══╬═══╬═══╗    ║",
                              "║    ║ ═ ║   ║ ═ ║    ║",
                              "║    ╚═══╝   ╚═══╝    ║",
                              "║ CHESS BOARD PATTERN ║",
                              "╚════════╦═══╦════════╝",
                              "         ╚═══╝         "};
        setSmallDescr(smallDesc);
    }

    /**
     * Iterates through the cells of the shelf, and calls the support method CheckSameType for the actual check.
     * @param check Shelf where to check the pattern
     * @return true if the pattern is verified, false otherwise
     */
    @Override
    public boolean checkPattern(Shelf check) {
        for (int j = check.ROWS - 1; j >= (DIMENSION - 1); j--) {
            for (int i = 0; i < check.COLUMNS - (DIMENSION - 1); i++) {
                if (check.getTile(j, i) != null) {
                    if (checkSameType(check, j, i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    //SUPPORT METHODS

    /**
     * Does the actual check of the patter, by checking if there are Five tiles of the same type forming an X.
     * @param check Shelf where to check the pattern
     * @param row index of the row where to start checking
     * @param column index of the column where to start checking
     * @return true if the pattern is verified, false otherwise
     */
    private boolean checkSameType(Shelf check, int row, int column) {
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
