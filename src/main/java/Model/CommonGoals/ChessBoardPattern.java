package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;
public class ChessBoardPattern extends Shared {
    private final int DIMENSION = 3;

    public ChessBoardPattern() {
        super();
        setName("ChessBoard Pattern ");
        setDescription("\n╔═══════════════════════════════════════════════════════╗\n" +
                         "║                                                       ║\n" +
                         "║                                                       ║\n" +
                         "║                                                       ║\n" +
                         "║    ╔════╗    ╔════╗                                   ║\n" +
                         "║    ║ ══ ║    ║ ══ ║                                   ║\n" +
                         "║    ╚════╬════╬════╝                                   ║\n" +
                         "║         ║ ══ ║         Five tiles of the same type    ║\n" +
                         "║    ╔════╬════╬════╗    forming an X.                  ║\n" +
                         "║    ║ ══ ║    ║ ══ ║                                   ║\n" +
                         "║    ╚════╝    ╚════╝                                   ║\n" +
                         "║                                                       ║\n" +
                         "║                                                       ║\n" +
                         "║                                                       ║\n" +
                         "╚═══════════════════════════════════════════════════════╝\n");
    }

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
