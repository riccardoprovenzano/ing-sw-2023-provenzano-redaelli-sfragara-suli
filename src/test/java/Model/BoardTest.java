package Model;

import org.junit.jupiter.api.Assertions;
import softeng_gc10_My_Shelfie.Model.Bag;
import softeng_gc10_My_Shelfie.Model.Board;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import org.junit.*;

import javax.naming.InsufficientResourcesException;
import java.rmi.RemoteException;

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
    public void testPop() throws RemoteException {
        board.refill();
        for(int i=0; i<3; i++){
            //rimuovo la prima tessera
            assertNotNull(board.pop(new Coordinate(0,3),'E',1));
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(new Coordinate(1,3),'E',3) );
            assertNotNull(board.pop(new Coordinate(1,3),'E',2));
            assertNotNull(board.pop(new Coordinate(2,2),'E',3));
            assertNotNull(board.pop(new Coordinate(2,6),'W',2));
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(new Coordinate(5,5),'E',1) );
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(new Coordinate(-3,8),'E',1) );
            assertNotNull(board.pop(new Coordinate(3,2),'E',3));
            assertNotNull(board.pop(new Coordinate(3,7),'S',2));
            assertNotNull(board.pop(new Coordinate(3,5),'E',2));
            assertNotNull(board.pop(new Coordinate(6,6),'N',3));
            assertNotNull(board.pop(new Coordinate(6,5),'N',3));
            assertNotNull(board.pop(new Coordinate(6,4),'N',3));
            assertNotNull(board.pop(new Coordinate(4,3),'W',3));
            assertNotNull(board.pop(new Coordinate(5,0),'E',3));
            assertNotNull(board.pop(new Coordinate(6,3),'N',2));
            assertNotNull(board.pop(new Coordinate(6,2),'E',1));
            assertNotNull(board.pop(new Coordinate(7,4),'E',2));
            //chiamato refill
            assertNotNull(board.getTile(0,3));
            //ne prendo più di 3
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(new Coordinate(0,3),'E',5));
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(null,'E',1) );
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(new Coordinate(0,3),'X',1) );
            Assertions.assertThrows(NullPointerException.class, ()-> board.pop(new Coordinate(0,3),'N',2) );

        }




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
        //return placeholder
        assertNotNull(board.getTile(0,1));
        board.refill();
        assertNotNull(board.getTile(3,3));
    }

    @Test
    public void testRefill(){
        board.refill();
        board.setBag(null);
        //mi aspetto il messaggio di errore di mancata bag
        board.refill();
        board.setBag(new Bag());
        //svuoto bag
        for(int i=0; i<3; i++){
            board.refill();
        }
        board.refill();
    }
    @Test
    public void endPoint(){
        assertNotNull(board.getEndPoint());
        board.takeEndPoint();
        assertNull(board.getEndPoint());
    }

}