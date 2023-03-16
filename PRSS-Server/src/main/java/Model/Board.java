package Model;

public class Board {
    private Tile[][] spaces;

    public Board(){
        spaces = new Tile[9][9];
        //da inizializzare le posizioni non utilizzabili
        Tile placeholder = new Tile(TileType.CAT, "", false);
        //spaces[x][y] = placeholder;
    }
    public void refill() {

    };
    public Tile[] pop(int...coord) {
        Tile[] result;
        return null;
    };
    public Tile getTile(int x, int y) {
        return new Tile(spaces[x][y].getType(), spaces[x][y].getImage(), true);
    };
    public boolean checkEmptiness() {
        return true;
    };
}
