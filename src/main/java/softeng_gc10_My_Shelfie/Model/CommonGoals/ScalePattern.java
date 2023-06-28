package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;

public class ScalePattern extends Shared {
    private final int COLUMNS = 5;
    /**
     * Constructor ScalePattern creates a new ScalePattern instance.
     */
    public ScalePattern(){
        super();
        setName("Stairs Pattern:");
        setDescription("""

                ╔═══════════════════════════════════════════════════════╗
                ║                                                       ║
                ║  ╔════╗                                               ║
                ║  ║    ║                                               ║
                ║  ╠════╬════╗Five columns of increasing or decreasing  ║
                ║  ║    ║    ║ height. Starting from the first column   ║
                ║  ╠════╬════╬════╗ on the left or on the right, each   ║
                ║  ║    ║    ║    ║ next column must be made of exactly ║
                ║  ╠════╬════╬════╬════╗ one more tile.                 ║
                ║  ║    ║    ║    ║    ║   Tiles can be of any type.    ║
                ║  ╠════╬════╬════╬════╬════╗                           ║
                ║  ║    ║    ║    ║    ║    ║                           ║
                ║  ╚════╩════╩════╩════╩════╝                           ║
                ║                                                       ║
                ╚═══════════════════════════════════════════════════════╝
                """);

        String[] smallDescr = {
                        "╔═════════════════════╗" ,
                        "║                     ║" ,
                        "║  ╔══╗               ║" ,
                        "║  ╠══╬══╗            ║" ,
                        "║  ╠══╬══╬══╗         ║" ,
                        "║  ╠══╬══╬══╬══╗      ║" ,
                        "║  ╠══╬══╬══╬══╬══╗   ║" ,
                        "║  ╚══╩══╩══╩══╩══╝   ║" ,
                        "║        STAIRS       ║" ,
                        "╚════════╦═══╦════════╝" ,
                        "         ╚═══╝"
        };
        setSmallDescr(smallDescr);
    }
    /**
     * Checks if five columns of decreasing height. Starting from the first column on left, each next column must be
     * made of exactly one more tile. Tile can be of any type
     * @param check shelf to check
     * @param firstTileFree first position free in the far left column
     * @return true if the pattern is verified, false otherwise
     */
    private boolean checkScaleDesc(Shelf check, int firstTileFree){
        for(int i = 1; i<COLUMNS; i++){
            if(check.getFirstFree(i) != firstTileFree +i){
                return false;
            }
        }
        return true;
    }
    /**
     * Checks if five columns of increasing height. Starting from the first column on left, each next column must be
     * made of exactly one more tile. Tile can be of any type
     * @param check shelf to check
     * @param firstTileFree first position free in the far left column
     * @return true if the pattern is verified, false otherwise
     */
    private boolean checkScaleAsc(Shelf check, int firstTileFree){
        for(int i = 1; i<COLUMNS; i++){
            if(check.getFirstFree(i) != firstTileFree -i){
                return false;
            }
        }
        return true;
    }
    /**
     * Checks if five columns of increasing or decreasing height. Starting from the first column on left, each next column
     * must be made of exactly one more tile. Tile can be of any type
     * @param check shelf to check
     * @return true if the pattern is verified, false otherwise
     */
    @Override
    public boolean checkPattern(Shelf check) {
        if(check.getFirstFree(0) == -1 || check.getFirstFree(0) == 0){
            return checkScaleDesc(check, check.getFirstFree(0));
        }
        if(check.getFirstFree(0) == 3 || check.getFirstFree(0) == 4){
            return checkScaleAsc(check, check.getFirstFree(0));
        }
        return false;
    }
}
