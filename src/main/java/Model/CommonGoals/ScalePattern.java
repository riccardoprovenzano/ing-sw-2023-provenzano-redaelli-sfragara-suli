package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;

public class ScalePattern extends Shared {
    private final int COLUMNS = 5;

    public ScalePattern(){
        super();
        setName("Scale Pattern ");
        setDescription("\n╔═══════════════════════════════════════════════════════╗\n" +
                         "║                                                       ║\n" +
                         "║  ╔════╗                                               ║\n" +
                         "║  ║    ║                                               ║\n" +
                         "║  ╠════╬════╗Five columns of increasing or decreasing  ║\n" +
                         "║  ║    ║    ║ height. Starting from the first column   ║\n" +
                         "║  ╠════╬════╬════╗ on the left or on the right, each   ║\n" +
                         "║  ║    ║    ║    ║ next column must be made of exactly ║\n" +
                         "║  ╠════╬════╬════╬════╗ one more tile.                 ║\n" +
                         "║  ║    ║    ║    ║    ║   Tiles can be of any type.    ║\n" +
                         "║  ╠════╬════╬════╬════╬════╗                           ║\n" +
                         "║  ║    ║    ║    ║    ║    ║                           ║\n" +
                         "║  ╚════╩════╩════╩════╩════╝                           ║\n" +
                         "║                                                       ║\n" +
                         "╚═══════════════════════════════════════════════════════╝\n");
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
