package Model;

public class Tile {
    private TileType type;
    private String image;
    private boolean isSettable;

    public Tile(TileType type, String image, boolean isSettable){
        this.type = type;
        this.image = image;
        this.isSettable = isSettable;
    }
    public TileType getType() {
        return type;
    };
    public String getImage() {
        return image;
    };


}
