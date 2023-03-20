package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;

import static Model.TileType.CAT;
import static org.junit.jupiter.api.Assertions.*;

class ShelfTest {

    private final Shelf shelfTest= new Shelf();

    private final Tile tileTest = new Tile(CAT, "xx");

    //test per inserire la prima tessera nella prima colonna
    @Test
    void insert() throws InsufficientResourcesException {
        shelfTest.insert(0, tileTest);
        Assertions.assertEquals(CAT, shelfTest.getTile(5,0).getType());

    }
    //test per inserire due tessere nella stessa colonna
    @Test
    void getTile() throws InsufficientResourcesException {
        shelfTest.insert(1, tileTest);
        shelfTest.insert(1, tileTest);
        Assertions.assertEquals(CAT, shelfTest.getTile(4,1).getType());
    }
}