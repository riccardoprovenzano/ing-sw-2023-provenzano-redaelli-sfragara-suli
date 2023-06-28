package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.TileType;

public class EightTilesPattern extends Shared {
    private int count;
    /**
     * Constructor EightTilesPattern creates a new EightTilesPattern instance.
     */
    public EightTilesPattern() {
        super();
        count = 0;
        setName("Eight Tiles Pattern:");
        setDescription("""

                ╔═══════════════════════════════════════════════════════╗
                ║                                                       ║
                ║      ╔════╗  ╔════╗                                   ║
                ║      ║ ══ ║  ║ ══ ║                                   ║
                ║      ╚════╝  ╚════╝                                   ║
                ║                                                       ║
                ║  ╔════╗  ╔════╗  ╔════╗  Eight tiles of the same      ║
                ║  ║ ══ ║  ║ ══ ║  ║ ══ ║  type. There’s no restriction ║
                ║  ╚════╝  ╚════╝  ╚════╝  about the position of these  ║
                ║                           tiles.                      ║
                ║  ╔════╗  ╔════╗  ╔════╗                               ║
                ║  ║ ══ ║  ║ ══ ║  ║ ══ ║                               ║
                ║  ╚════╝  ╚════╝  ╚════╝                               ║
                ║                                                       ║
                ╚═══════════════════════════════════════════════════════╝
                """);
        String[] smallDescr = {
                        "╔═════════════════════╗" ,
                        "║                     ║" ,
                        "║      ╔══╗  ╔══╗     ║" ,
                        "║      ╚══╝  ╚══╝     ║" ,
                        "║   ╔══╗  ╔══╗  ╔══╗  ║" ,
                        "║   ╚══╝  ╚══╝  ╚══╝  ║" ,
                        "║   ╔══╗  ╔══╗  ╔══╗  ║" ,
                        "║   ╚══╝  ╚══╝  ╚══╝  ║" ,
                        "║     EIGHT TILES     ║" ,
                        "╚════════╦═══╦════════╝" ,
                        "         ╚═══╝"
        };

        setSmallDescr(smallDescr);
    }

    /**
     * Check if there are eight tiles of the same type, so the pattern is verified (There’s no restriction  about the position of these  tiles).
     * @param check Shelf where to check the pattern
     * @return true if the pattern is verified, false otherwise
     */
    @Override
    public boolean checkPattern(Shelf check) {
        count =0;
        for (int i = 0; i < TileType.values().length; i++) {
            for (int j = 0; j < check.COLUMNS; j++) {
                for (int w = 0; w < check.ROWS; w++) {
                    if (check.getTile(w, j) != null && check.getTile(w, j).getType().equals(TileType.values()[i])) {
                        count++;
                    }
                    int NUM_TILE = 8;
                    if (count == NUM_TILE) {
                        return true;
                    }
                }
            }
            count = 0;
        }
        return false;
    }

}
