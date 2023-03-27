package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;

import static Model.TileType.*;


public class ShelfTest {
    Shelf s;
    Shelf s1;
    Tile [] column1;
    Tile[] column2;
    @BeforeEach
    public void setUp(){
        s = new Shelf();
        s1 = new Shelf();
        column1 = new Tile [2];
        column1[0]= new Tile(TileType.TOY, "");
        column1[1] = new Tile(TileType.BOOK, "");
        column2 = new Tile[6];
        column2[0] = new Tile(TileType.CAT, "");
        column2[1] = new Tile(TileType.PLANT, "");
        column2[2] = new Tile(TileType.FRAME, "");
        column2[3] = new Tile(TileType.CAT, "");
        column2[4] = new Tile(TileType.PLANT, "");
        column2[5] = new Tile(TileType.FRAME, "");
    }
    @Test
    public void getFirstFree() throws InsufficientResourcesException {
        s.insert(0, column1);
        s.insert(1, column2);
        Assertions.assertEquals(-1,s.getFirstFree(1) );
        s.insert(2,column1);

    }
    @Test
    public void getTile() throws InsufficientResourcesException {
        s.insert(0, column1);
        s.insert(1, column2);
        s.insert(2,column1);

        Assertions.assertEquals(TOY, s.getTile(5,0).getType());
        Assertions.assertEquals(CAT, s.getTile(5,1).getType());
        Assertions.assertEquals(PLANT, s.getTile(1,1).getType());

    }

    @Test
    public void throwException() throws InsufficientResourcesException {
        s1.insert(0,column1);
        Assertions.assertThrows(InsufficientResourcesException.class, ()-> s1.insert(0,column2) );
    }
    @Test
    public void shelfIsFull() throws InsufficientResourcesException {
        s.insert(0, column1);
        s.insert(1, column2);
        s.insert(2,column1);
        s1.insert(0,column2);
        s1.insert(1,column2);
        s1.insert(2,column2);
        s1.insert(3,column2);
        s1.insert(4,column2);

        Assertions.assertFalse(s.isFull());
        Assertions.assertTrue(s1.isFull());

    }
    @Test
    public void getGrill() throws InsufficientResourcesException {
        Tile[][] expected = new Tile[6][5];
        expected[5][0]= new Tile(CAT, "");
        s1.insert(0,expected[5][0]);
        Assertions.assertEquals(expected[5][0], s1.getGrill()[5][0]);
    }

}