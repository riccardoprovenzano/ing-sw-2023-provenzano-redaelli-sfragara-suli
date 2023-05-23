package softeng_gc10_My_Shelfie.Model;

import java.io.Serializable;

public class TileSet extends Tile implements Serializable {
    public TileSet(TileType type, String image){
        super(type, image);
        setIsSettable(false);
    }
}
