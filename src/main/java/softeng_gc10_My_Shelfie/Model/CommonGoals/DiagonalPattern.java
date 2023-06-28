package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.TileType;

public class DiagonalPattern extends Shared {

    /**
     * Constructor DiagonalPattern creates a new DiagonalPattern instance.
     */
    public DiagonalPattern() {
        super();
        setName("Diagonal Pattern:");
        setDescription("""

                ╔═══════════════════════════════════════════════════════╗
                ║                                                       ║
                ║  ╔════╗                                               ║
                ║  ║ ══ ║                                               ║
                ║  ╚════╬════╗                                          ║
                ║       ║ ══ ║                                          ║
                ║       ╚════╬════╗ Five tiles of the same type forming ║
                ║            ║ ══ ║ a diagonal.                         ║
                ║            ╚════╬════╗                                ║
                ║                 ║ ══ ║                                ║
                ║                 ╚════╬════╗                           ║
                ║                      ║ ══ ║                           ║
                ║                      ╚════╝                           ║
                ║                                                       ║
                ╚═══════════════════════════════════════════════════════╝
                """);
        String[] smallDescr = {
                        "╔═════════════════════╗" ,
                        "║                     ║" ,
                        "║  ╔══╗               ║" ,
                        "║  ╚══╬══╗            ║" ,
                        "║     ╚══╬══╗         ║" ,
                        "║        ╚══╬══╗      ║" ,
                        "║           ╚══╬══╗   ║" ,
                        "║              ╚══╝   ║" ,
                        "║       DIAGONAL      ║" ,
                        "╚════════╦═══╦════════╝" ,
                        "         ╚═══╝"
        };
        setSmallDescr(smallDescr);
    }

    /**
     * Checks if five tiles of the same type forming a decreasing diagonal
     * @param check shelf to check
     * @param type tile's type to check
     * @param x lowest starting point
     * @return true if the pattern is verified, false otherwise
     */
    private boolean checkDiagonalDec(Shelf check, TileType type, int x) {
        int j = 0;
        for (int i = x; i < check.ROWS - 1 + x; i++) {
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

    /**
     * Checks if five tiles of the same type forming an ascending diagonal
     * @param check shelf to check
     * @param type tile's type to check
     * @param x lowest starting point
     * @return true if the pattern is verified, false otherwise
     */
    private boolean checkDiagonalAsc(Shelf check, TileType type, int x) {
        int j = 0;
        for (int i = x; i > x - check.ROWS + 1; i--) {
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

    /**
     * Checks if five tiles of the same type forming a diagonal using previous method
     * @param check shelf to be checked
     * @return true if the pattern is verified, false otherwise
     */
    @Override
    public boolean checkPattern(Shelf check) {
        if (check.getTile(0, 0) != null) {
            if (checkDiagonalDec(check, check.getTile(0, 0).getType(), 0)) {
                return true;
            }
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
