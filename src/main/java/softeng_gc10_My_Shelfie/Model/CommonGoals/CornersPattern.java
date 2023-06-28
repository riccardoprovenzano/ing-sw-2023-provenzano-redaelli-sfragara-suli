package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;

public class CornersPattern extends Shared {
    /**
     * Constructor CornersPattern creates a new CornersPattern instance.
     */
    public CornersPattern() {
        super();
        setName("Corners Pattern:");
        setDescription("""

                ╔═══════════════════════════════════════════════════════╗
                ║  ╔════╗-----╔════╗                                    ║
                ║  ║ ══ ║     ║ ══ ║                                    ║
                ║  ╚════╝     ╚════╝                                    ║
                ║  ╵               ╷                                    ║
                ║  ╵               ╷                                    ║
                ║  ╵               ╷                                    ║
                ║  ╵               ╷  Four tiles of the same type in    ║
                ║  ╵               ╷  the four corners of the bookshelf ║
                ║  ╵               ╷                                    ║
                ║  ╵               ╷                                    ║
                ║  ╔════╗     ╔════╗                                    ║
                ║  ║ ══ ║     ║ ══ ║                                    ║
                ║  ╚════╝-----╚════╝                                    ║
                ╚═══════════════════════════════════════════════════════╝
                """);
        String[] smallDescr = {"╔═════════════════════╗",
                               "║    ╔══╗-----╔══╗    ║",
                               "║    ╚══╝     ╚══╝    ║",
                               "║    ╵           ╷    ║",
                               "║    ╵           ╷    ║",
                               "║    ╵           ╷    ║",
                               "║    ╔══╗     ╔══╗    ║",
                               "║    ╚══╝-----╚══╝    ║",
                               "║    SAME CORNERS     ║",
                               "╚════════╦═══╦════════╝",
                               "         ╚═══╝"};
        setSmallDescr(smallDescr);
    }

    /**
     * Check the corners of the Shelf, if there are four tiles of the same type in the four corners of the bookshelf, the pattern is verified
     * @param check Shelf where to check the pattern
     * @return true if the pattern is verified, false otherwise
     */
    @Override
    public boolean checkPattern(Shelf check) {
        Tile reference = check.getTile(0, 0);
        if (reference == null) {
            return false;
        }
        TileType referenceType = check.getTile(0, 0).getType();
        if (check.getTile(check.ROWS - 1, check.COLUMNS - 1) != null && check.getTile(check.ROWS - 1, check.COLUMNS - 1).getType().equals(referenceType)) {
            if (check.getTile(check.ROWS - 1, 0) != null && check.getTile(check.ROWS - 1, 0).getType().equals(referenceType)) {
                return check.getTile(0, check.COLUMNS - 1) != null && check.getTile(0, check.COLUMNS - 1).getType().equals(referenceType);
            }
        }
        return false;
    }
}


