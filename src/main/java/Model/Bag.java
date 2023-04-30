package Model;

import java.io.Serializable;
import java.util.*;

public class Bag implements Serializable {
    private final List<Tile> unplacedTiles;

    public Bag() {
        unplacedTiles = new ArrayList<>();
        for (int i = 0; i < TileType.values().length; i++) { //loop on number of tile types
            int MAX_TYPE = 22;
            for (int j = 0; j < MAX_TYPE; j++) { //loop on number of maximum tiles
                unplacedTiles.add(new Tile(TileType.values()[i], "")); //new tile creation
            }
        }
    }

    //BAG FILL
    public int numberTile() {
        return unplacedTiles.size(); // list length
    }

    //BOARD FILL
    public Tile pickTile() {
        if(numberTile()==0){
            System.err.println("You cannot pick tiles, the bag is empty");
            return null;
        }
        int rand = (int) (Math.random() * numberTile()); //Randomly chosen tile
        Tile removed = unplacedTiles.get(rand);
        unplacedTiles.remove(rand);
        return removed;  //return extracted tile
    }
}

