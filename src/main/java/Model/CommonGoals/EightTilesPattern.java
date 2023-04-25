package Model.CommonGoals;

import Model.Shared;
import Model.Shelf;
import Model.TileType;

import java.io.Serializable;

public class EightTilesPattern extends Shared {
    private final int NUM_TILE = 8;
    private int count;

    public EightTilesPattern() {
        super();
        count = 0;
        setName("Eight Tiles Pattern ");
        setDescription(": eight tiles of the same type. There’s no restriction about the position of these tiles.");
    }

    @Override
    public boolean checkPattern(Shelf check) {
        count =0;
        for (int i = 0; i < TileType.values().length; i++) { //ciclo su tutte le tessere
            for (int j = 0; j < check.COLUMNS; j++) { //ciclo sulle colonne
                for (int w = 0; w < check.ROWS; w++) { //ciclo sulle righe
                    if (check.getTile(w, j) != null && check.getTile(w, j).getType().equals(TileType.values()[i])) { //se il tipo della tessera alla pos w,j = al tipo di tessera che sto guardando -> count ++
                        count++;
                    }
                    if (count == NUM_TILE) { //se count = 8 -> Pattern verificato
                        return true;
                    }
                }
            }
            count = 0; //riazzero il counter per controllare un nuovo tipo di tessera
        }
        return false; // non ho trovato corrispondenze
    }

}
