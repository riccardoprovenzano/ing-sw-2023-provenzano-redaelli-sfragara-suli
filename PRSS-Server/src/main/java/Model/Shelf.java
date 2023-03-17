package Model;

public class Shelf {
    private final int COLUMNS = 5;
    private final int ROWS = 6;
    private Tile[][] grill;

    public void insert(int columnIndex, Tile...TileType) {};
    public boolean isFull() {
        return true;
    };

    public Tile getTile(int row, int column) {
        return grill[row][column];
    };
}
//aggiunto metodo get