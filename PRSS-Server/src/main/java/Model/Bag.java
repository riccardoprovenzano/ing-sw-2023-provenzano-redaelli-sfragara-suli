package Model;

import java.util.*;

public class Bag {
    private final int MAX_TYPE = 22;
    private final List<Tile> unplacedTiles;

    public Bag() {
        unplacedTiles = new ArrayList<>();
        for (int i = 0; i < TileType.values().length; i++) { //ciclo sul numero di tipi di tessere
            for (int j = 0; j < MAX_TYPE; j++) { //ciclo sul numero di tessere massime
                unplacedTiles.add(new Tile(TileType.values()[i], "")); // creazione nuova tessera
            }
        }
    }

    public int numberTile() {
        return unplacedTiles.size(); // lunghezza lista
    }


    public Tile pickTiles() {
        if(numberTile()==0){
            System.err.println("You cannot pick tiles, the bag is empty");
            return null;
        }
        int rand = (int) (Math.random() * numberTile()); //Tile scelta randomicamente
        Tile removed = unplacedTiles.get(rand);
        unplacedTiles.remove(rand);
        return removed;  //return della tessera estratta
    }
}

//Tolto l'init per instanziare le tessere nel costruttore
//Parametro passato per inizializzare Tile = tipo di tessera (enum)
//tolto array Tile come return da pickTiles, il parametro in ingresso non serve, verrà scelto randomicamente
