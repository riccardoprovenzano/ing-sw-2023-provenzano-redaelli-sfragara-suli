package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.Tile;
import Model.TileType;

public class CornersPattern extends Shared {
    public CornersPattern() {
        super();
        setName("Corners Pattern ");
        setDescription("\n╔═══════════════════════════════════════════════════════╗\n" +
                         "║  ╔════╗-----╔════╗                                    ║\n" +
                         "║  ║ ══ ║     ║ ══ ║                                    ║\n" +
                         "║  ╚════╝     ╚════╝                                    ║\n" +
                         "║  ╵               ╷                                    ║\n" +
                         "║  ╵               ╷                                    ║\n" +
                         "║  ╵               ╷                                    ║\n" +
                         "║  ╵               ╷  Four tiles of the same type in    ║\n" +
                         "║  ╵               ╷  the four corners of the bookshelf ║\n" +
                         "║  ╵               ╷                                    ║\n" +
                         "║  ╵               ╷                                    ║\n" +
                         "║  ╔════╗     ╔════╗                                    ║\n" +
                         "║  ║ ══ ║     ║ ══ ║                                    ║\n" +
                         "║  ╚════╝-----╚════╝                                    ║\n" +
                         "╚═══════════════════════════════════════════════════════╝\n");
    }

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


