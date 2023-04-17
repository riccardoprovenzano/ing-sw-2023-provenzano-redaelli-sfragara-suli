package Model;

import javax.naming.directory.SearchResult;
import java.io.Serializable;

public class TileSet extends Tile implements Serializable {


    public TileSet(TileType type, String image){
        super(type, image);

        setIsSettable(false);
    }
}
