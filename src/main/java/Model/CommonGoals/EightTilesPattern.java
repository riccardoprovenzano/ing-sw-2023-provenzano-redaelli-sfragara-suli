package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;

public class EightTilesPattern extends Shared {
    private int count;

    public EightTilesPattern(String imagePath) {
        super();
        setImagePath(imagePath);
        count = 0;
        setName("Eight Tiles Pattern ");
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
                        "╔═════════════════════╗" +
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
