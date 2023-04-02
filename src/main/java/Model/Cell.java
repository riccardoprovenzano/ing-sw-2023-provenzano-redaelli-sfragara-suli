package Model;

public class Cell {
    private final TileType type;
    private final int x;
    private final int y;

    public Cell (TileType type, int x, int y){
        this.type = type;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }
    public TileType getTileType(){
        return this.type;
    }
}
