package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;

import java.io.Serial;
import java.io.Serializable;

public class ScalePattern extends Shared {
    //cinque colonne di altezza crescente o decrescente: a partire dalla prima colonna a sx o a dx, ogni colonna successiva
    //deve essere formata da una tessera in più. Le tessere possono essere di qualsiasi tipo
    private final int COLUMNS = 5;

    public ScalePattern(){
        super();
        setName("Scale Pattern");
        setDescription("Five columns of increasing or decreasing height.\n"+
                        "Starting from the first column on the left or on the right,\n"+
                        "each next column must be made of exactly one more tile.\n" +
                        "Tiles can be of any type.");
    }

    //utilizzo il metodo getFirstFree(int column) di Shelf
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
    //scala decrescente: da (0,0) a (4,4) o da (1,0) a (5,4)
        if(check.getFirstFree(0) == -1 || check.getFirstFree(0) == 0){
            return checkScaleDesc(check, check.getFirstFree(0));
        }
    //scala crescente: da (4,0) a (0,4) o da (5,0) a (1,4)
        if(check.getFirstFree(0) == 3 || check.getFirstFree(0) == 4){
            return checkScaleAsc(check, check.getFirstFree(0));
        }
        return false;
    }
}
