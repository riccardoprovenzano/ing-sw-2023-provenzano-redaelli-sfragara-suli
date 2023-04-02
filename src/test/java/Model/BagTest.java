package Model;

import org.junit.Test;

import static org.junit.Assert.*;

public class BagTest {

    @Test
    public void pickTiles() {
        Bag bag = new Bag();
        while(bag.pickTiles() != null){
        }
        assertTrue(true);
    }
}