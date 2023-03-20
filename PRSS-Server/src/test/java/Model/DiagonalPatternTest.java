package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;

import static org.junit.jupiter.api.Assertions.*;

class DiagonalPatternTest {
    private final Shelf shelfTest = new Shelf();
    private final DiagonalPattern test = new DiagonalPattern();
    private final Tile[] tiles0 = new Tile[3];
    private final Tile[] tiles1 = new Tile[2];
    private final Tile[] tiles2 = new Tile[4];
    private final Tile[] tiles3 = new Tile[6];
    private final Tile[] tiles4 = new Tile[6];
    @Test
    void checkPattern() throws InsufficientResourcesException {

        for(int i=0; i<3; i++){
            tiles0[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(0,tiles0);
        for(int i=0; i<2; i++){
            tiles1[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(1,tiles1);
        for(int i=0; i<4; i++){
            tiles2[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(2,tiles2);
        for(int i=0; i<6; i++){
            tiles3[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(3,tiles3);
        for(int i=0; i<6; i++){
            tiles4[i]= new Tile(TileType.BOOK, "bb");
        }
        shelfTest.insert(4,tiles4);

        Assertions.assertTrue(test.checkPattern(shelfTest));

        }
    }
