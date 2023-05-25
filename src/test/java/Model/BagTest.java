package Model;

import org.junit.Test;
import softeng_gc10_My_Shelfie.Model.Bag;

import static org.junit.Assert.*;

public class BagTest {

    @Test
    public void pickTiles() {
        Bag bag = new Bag();
        while(bag.pickTile() != null){
        }
        assertTrue(true);
    }

}