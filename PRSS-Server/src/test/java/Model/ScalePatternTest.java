package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;

import static org.junit.jupiter.api.Assertions.*;

class ScalePatternTest {

    private final Shelf shelfTest = new Shelf();

    private final ScalePattern test = new ScalePattern();
    private final Tile[] tiles0 = new Tile[5];
    private final Tile[] tiles1 = new Tile[4];
    private final Tile[] tiles2 = new Tile[3];
    private final Tile[] tiles3 = new Tile[2];
    private final Tile tiles4 = new Tile(TileType.CAT, "xx");

    //test per libreria con scala decrescente
    @Test
    void checkPatternTrue() throws InsufficientResourcesException {
        for(int i=0; i<5; i++){
            tiles0[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(0,tiles0);
        for(int i=0; i<4; i++){
            tiles1[i]= new Tile(TileType.PRIZE, "pp");
        }
        shelfTest.insert(1,tiles1);
        for(int i=0; i<3; i++){
            tiles2[i]= new Tile(TileType.PLANT, "cc");
        }
        shelfTest.insert(2,tiles2);
        for(int i=0; i<2; i++){
            tiles3[i]= new Tile(TileType.TOY, "tt");
        }
        shelfTest.insert(3,tiles3);
        shelfTest.insert(4,tiles4);

        Assertions.assertTrue(test.checkPattern(shelfTest));

    }
    //test per libreria vuota
    @Test
    void checkPatternEmpty(){
        Assertions.assertFalse(test.checkPattern(shelfTest));
    }

    @Test
    void checkPatternFalse() throws InsufficientResourcesException {
        for(int i=0; i<5; i++){
            tiles0[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(0,tiles0);
        for(int i=0; i<4; i++){
            tiles1[i]= new Tile(TileType.PRIZE, "pp");
        }
        shelfTest.insert(1,tiles1);
        for(int i=0; i<2; i++){                     //sulla terza colonna ci sono solo 2 tessere
            tiles2[i]= new Tile(TileType.PLANT, "cc");
        }
        shelfTest.insert(2,tiles2);
        for(int i=0; i<2; i++){
            tiles3[i]= new Tile(TileType.TOY, "tt");
        }
        shelfTest.insert(3,tiles3);
        shelfTest.insert(4,tiles4);

        Assertions.assertFalse(test.checkPattern(shelfTest));
    }

}