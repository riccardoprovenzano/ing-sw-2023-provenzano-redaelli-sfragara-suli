package Model;

public class Corners extends Shared{
    private final int COLUMNS = 5;
    private final int ROWS = 6;
    public Corners(){

    }

    @Override
    public boolean checkPattern(Shelf check){
        TileType reference = check.getTile(0,0).getType(); // prendo il tipo di tessera in posizione 0
        if(reference == null){
            return false;
        }
        if(check.getTile(ROWS, COLUMNS).getType().equals(reference)){ //controllo che la tessera in posizione 5,6 sia uguale a quella in 0,0
            if(check.getTile(ROWS, 0).getType().equals(reference)){//controllo che la tessera in posizione 0,6 sia uguale a quella in 0,0
                if(check.getTile(0, COLUMNS).getType().equals(reference)){ //controllo che la tessera in posizione 5,0 sia uguale a quella in 0,0
                    return true;
                }
            }
        }
        return false;
    }
}


