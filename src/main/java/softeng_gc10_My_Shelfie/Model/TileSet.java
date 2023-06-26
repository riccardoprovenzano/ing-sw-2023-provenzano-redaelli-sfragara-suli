package softeng_gc10_My_Shelfie.Model;

import java.io.Serializable;

public class TileSet extends Tile implements Serializable {
    /**
     * Creates a new Tile with the IsSettableMarker set to false
     * (used to differentiate between a normal tile and a tile representing the space available for a tile)
     * @param type Tile Type
     * @param image Image path
     */
    public TileSet(TileType type, String image){
        super(type, image);
        setIsSettable(false);
    }
}
