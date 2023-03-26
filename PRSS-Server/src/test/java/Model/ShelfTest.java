package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;

import static Model.TileType.*;


public class ShelfTest {
    Shelf s;
    Tile [] column1;
    Tile[] column2;
    @BeforeEach
    public void setUp(){
        s = new Shelf();
        column1 = new Tile [2];
        column1[0]= new Tile(TileType.TOY, "");
        column1[1] = new Tile(TileType.BOOK, "");
        column2 = new Tile[3];
        column2[0] = new Tile(TileType.CAT, "");
        column2[1] = new Tile(TileType.PLANT, "");
        column2[2] = new Tile(TileType.FRAME, "");
    }
    @Test
    public void getFirstFree() throws InsufficientResourcesException {
        s.insert(0, column1);
        s.insert(1, column2);
        Assertions.assertEquals(2,s.getFirstFree(1) );
        s.insert(1,column1);

    }
    @Test
    public void getTile() throws InsufficientResourcesException {
        s.insert(0, column1);
        s.insert(1, column2);
        s.insert(1,column1);

        Assertions.assertEquals(TOY, s.getTile(5,0).getType());
        Assertions.assertEquals(CAT, s.getTile(5,1).getType());
        Assertions.assertEquals(BOOK, s.getTile(1,1).getType());
    }

}