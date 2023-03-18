package Model;

public class TileSet extends Tile{


    public TileSet(TileType type, String image){
        super(type, image);

        setIsSettable(false);
    }
}
