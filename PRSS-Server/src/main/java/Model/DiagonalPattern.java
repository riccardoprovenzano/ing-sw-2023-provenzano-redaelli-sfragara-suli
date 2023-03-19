package Model;

public class DiagonalPattern extends Shared{
    //Pattern: cinque tessere dello stesso tipo che formano una diagonale
    private final int ROWS = 6;
    private final int COLUMNS = 5;

    //controllo le diagonali descrescenti: da (1,0) a (5,4) e da (0,0) a (4,4)
    public boolean checkDiagonalDec(Shelf check, TileType type, int x){
        for(int i= x; i< ROWS -1 +x; i++){
            for(int j = 0; j< COLUMNS; j++){
                if(!check.getTile(i,j).getType().equals(type)){
                    return false;
                }
            }
        }
        return true;
    }
    //controllo le diagonali crescenti: da (1,4) a (5,0) e da (0,4) a (4,0)
    public boolean checkDiagonalAsc(Shelf check, TileType type, int x){
        for(int i= x; i< ROWS -1 +x; i++){
            for(int j = 4; j >= 0; j--){
                if(!check.getTile(i,j).getType().equals(type)){
                    return false;
                }
            }
        }
        return true;
    }
    @Override
    public boolean checkPattern(Shelf check) {
        if(!check.getTile(0,0).equals(null)){ //se è vuota non faccio nessun check su quella diagonale
            if (checkDiagonalDec(check, check.getTile(0,0).getType(), 0)){
                return true;
            } //se ritorna false, provo con un'altra diagonale
        }
        if(!check.getTile(1,0).equals(null)){
            if(checkDiagonalDec(check, check.getTile(1,0).getType(), 1)){
                return true;
            }
        }
        if(!check.getTile(4,0).equals(null)){
            if(checkDiagonalAsc(check, check.getTile(4,0).getType(), 4)){
                return true;
            }
        }
        if(!check.getTile(5,0).equals(null)){
            if(checkDiagonalAsc(check, check.getTile(5,0).getType(), 5)){
                return true;
            }
        }
        return false;
    }
}
