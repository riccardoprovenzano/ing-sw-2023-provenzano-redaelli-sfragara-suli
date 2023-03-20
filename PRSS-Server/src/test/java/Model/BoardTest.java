package Model;

import junit.framework.TestCase;
import org.junit.*;

import static org.junit.Assert.*;

public class BoardTest {
    Board board;
    @Before
    public void setUp() throws Exception {
        board = new Board(3);
        board.setBag(new Bag());


    }

    @Test
    public void testPop() {
        board.refill();
        Tile[] popped = board.pop(3,7);
        assertNotNull(popped);
        popped = board.pop(0,0);
        assertNull(popped);
        popped = board.pop(0,1,2);
        assertNull(popped);
        popped = board.pop(3,3,3,4);
        assertNull(popped);
        popped = board.pop(3,2,2,2);
        assertNotNull(popped);
        //TRE non in ordine
        popped = board.pop(1,3,3,3,2,3);
        assertEquals(3, popped.length);

    }

    @Test
    public void testEmptiness(){
        assertTrue(board.checkEmptiness());
        board.refill();
        assertFalse(board.checkEmptiness());
    }

    @Test
    public void testGetTile(){
        assertNull(board.getTile(3,3));
        board.refill();
        assertNotNull(board.getTile(3,3));
    }

}