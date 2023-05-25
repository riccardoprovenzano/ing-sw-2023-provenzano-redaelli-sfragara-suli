package softeng_gc10_My_Shelfie.Model.CommonGoals;

import softeng_gc10_My_Shelfie.Model.Shared;
import softeng_gc10_My_Shelfie.Model.Shelf;

public class ScalePattern extends Shared {
    private final int COLUMNS = 5;

    public ScalePattern(String imagePath){
        super();
        setImagePath(imagePath);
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

    private boolean checkScaleDesc(Shelf check, int firstTileFree){
        for(int i = 1; i<COLUMNS; i++){
            if(check.getFirstFree(i) != firstTileFree +i){
                return false;
            }
        }
        return true;
    }

    private boolean checkScaleAsc(Shelf check, int firstTileFree){
        for(int i = 1; i<COLUMNS; i++){
            if(check.getFirstFree(i) != firstTileFree -i){
                return false;
            }
        }
        return true;
    }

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
