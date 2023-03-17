package Model;

public class Tile {
    private final TileType type;
    private final String image; //secondo noi, non necessario
    private boolean isSettable;

    public Tile(TileType type, String image, boolean isSettable){
        this.type = type;
        this.image = image;
        this.isSettable = isSettable;
    }

    public TileType getType() {
        return this.type;
    }
    public String getImage() {
        return this.image;
    }
    public boolean isSettable() { return this.isSettable;}
    public void setIsSettable(boolean settable){ this.isSettable = settable;}

}
