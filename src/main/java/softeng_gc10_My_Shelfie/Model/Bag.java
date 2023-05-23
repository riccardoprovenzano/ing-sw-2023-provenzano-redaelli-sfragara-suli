package softeng_gc10_My_Shelfie.Model;

import java.io.Serializable;
import java.util.*;

public class Bag implements Serializable {
    private final List<Tile> unplacedTiles;
    int[][] numTiles = new int[6][3];

    public Bag() {
        String[][] paths = new String[6][3];
        String[] typePath = {"Cornici","Gatti","Giochi","Libri","Piante","Trofei"};
        for(int i = 0; i<6; i++){
            for(int j = 0; j<3; j++){
                paths[i][j] = "Elements/item tiles/" + typePath[i] +"1."+ (j+1) + ".png";
            }
        }
        for(int i = 0; i<6; i++){
            for(int j = 0; j<3; j++){
                numTiles[i][j] = 0;
            }
        }
        unplacedTiles = new ArrayList<>();
        for (int i = 0; i < TileType.values().length; i++) { //loop on number of tile types
            int k=0;
            int MAX_TYPE = 22;
            for (int j = 0; j < MAX_TYPE; j++) { //loop on number of maximum tiles
                unplacedTiles.add(new Tile(TileType.values()[i], paths[i][k])); //new tile creation
                k++;
                if(k>=3)
                    k=0;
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

    //IMAGE
    public String getImageClose() {
        return "Elements/misc/Sacchetto Chiuso.png";
    }
    public String getImageOpen() {
        return "Elements/misc/Sacchetto Aperto.png";
    }
}

