package Model;

import org.junit.*;

import static org.junit.Assert.*;

public class BoardTest {
    Board board, board1, board2;
    @Before
    public void setUp() throws Exception {
        board = new Board(3);
        board1 = new Board(2);
        board2 = new Board(4);
        board.setBag(new Bag());
    }

    @Test
    public void testPop() {
        board.refill();
        //rimuovo la prima tessera
        Tile[] popped = board.pop(3,7);
        assertNotNull(popped);
        //controllo che venga effettivamente rimossa
        assertNull(board.getTile(3,7));
        //provo a togliere uno spazio non utilizzabile
        popped = board.pop(0,0);
        assertNull(popped);
        //provo a passare un numero sbagliato di argomenti
        popped = board.pop(0,1,2);
        assertNull(popped);
        //provo a prelevare delle tessere che non hanno almeno un lato libero
        popped = board.pop(3,3,3,4);
        assertNull(popped);
        //provo a passare coordinate errate
        popped = board.pop(9,3,10,-1);
        assertNull(popped);
        //provo a passare tessere non adiacenti
        popped = board.pop(2,4,2,6);
        assertNull(popped);
        //provo a passare tessere non adiacenti
        popped = board.pop(1,4,3,4);
        assertNull(popped);
        //provo a cambiare sia x che y
        popped = board.pop(1,4,2,4,2,5);
        assertNull(popped);
        //tolgo 2 tessere
        popped = board.pop(3,2,2,2);
        assertNotNull(popped);
        //TRE non in ordine
        popped = board.pop(1,3,3,3,2,3);
        assertEquals(3, popped.length);
        //controllo che venga effettivamente rimossa
        assertNull(board.getTile(3,3));
        //prendo tessera isolata
        popped = board.pop(0,3);
        assertNull(popped);

        //svuoto man mano le tessere cosi da testare il refill automatico
        board.pop(1,4,2,4,3,4);
        board.pop(2,6,3,6);
        board.pop(4,1,4,2,4,3);
        board.pop(4,4);
        board.pop(2,5,3,5,4,5);
        board.pop(4,6,5,6,6,6);
        board.pop(5,5,6,5,7,5);
        board.pop(5,4,6,4,7,4);
        board.pop(5,3,6,3);
        board.pop(5,2,6,2);
        board.pop(5,1);
        board.printStatus();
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

    @Test
    public void testRefill(){
        board.refill();
        board.setBag(null);
        //mi aspetto il messaggio di errore di mancata bag
        board.refill();
        board.removeAll();
        board.setBag(new Bag());
        //svuoto bag
        for(int i=0; i<3; i++){
            board.refill();
            board.removeAll();
        }
        board.refill();

    }

}