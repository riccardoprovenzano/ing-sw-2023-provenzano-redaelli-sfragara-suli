package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;
import softeng_gc10_My_Shelfie.Model.Token;

import javax.naming.InsufficientResourcesException;

import java.rmi.RemoteException;

import static softeng_gc10_My_Shelfie.Model.Colors.YELLOW;
import static softeng_gc10_My_Shelfie.Model.TileType.*;


public class ShelfTest {

    Shelf s;
    Shelf s1;
    Tile[] column1;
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
    public void getFirstFree() throws InsufficientResourcesException, RemoteException {
        s.insert(0, new int[]{1,2},column1);
        s.insert(1, new int[]{1,2,3,4,5,6},column2);
        Assertions.assertEquals(-1,s.getFirstFree(1) );
        s.insert(2,new int[]{1,2},column1);

    }
    @Test
    public void getTile() throws InsufficientResourcesException, RemoteException {
        s.insert(0, new int[]{1,2},column1);
        s.insert(1, new int[]{1,2,3,4,5,6},column2);
        s.insert(2,new int[]{1,2},column1);

        Assertions.assertEquals(TOY, s.getTile(5,0).getType());
        Assertions.assertEquals(YELLOW, s.getTile(5,0).getColor());
        Assertions.assertEquals(CAT, s.getTile(5,1).getType());
        Assertions.assertEquals(PLANT, s.getTile(1,1).getType());

    }

    @Test
    public void Points() {
        s.addSharedToken(new Token(2, "shared1", null));
        s.addSharedToken(new Token(4, "shared2", null));
        Assertions.assertEquals(2, s.getSharedTokens().size());
        s.setEndPoint(new Token(1, "endPoint", null));
        Assertions.assertEquals(1, s.getEndPoint().getPoint());
    }

    @Test
    public void throwException() throws InsufficientResourcesException {
        s1.insert(0,new int[]{1,2},column1);
        Assertions.assertThrows(InsufficientResourcesException.class, ()-> s1.insert(0,new int[]{1,2,3,4,5,6},column2) );
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, ()-> s1.insert(8,new int[]{1,2,3,4,5,6},column2) );
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, ()-> s1.insert(0,new int[]{1,9,3,4,5,6},column2) );

    }
    @Test
    public void shelfIsFull() throws InsufficientResourcesException, RemoteException {
        s.insert(0, new int[]{1,2},column1);
        s.insert(1,new int[]{1,2,3,4,5,6}, column2);
        s.insert(2,new int[]{1,2},column1);
        s1.insert(0,new int[]{1,2,3,4,5,6},column2);
        s1.insert(1,new int[]{1,2,3,4,5,6},column2);
        s1.insert(2,new int[]{1,2,3,4,5,6},column2);
        s1.insert(3,new int[]{1,2,3,4,5,6},column2);
        s1.insert(4,new int[]{1,2,3,4,5,6},column2);

        Assertions.assertFalse(s.isFull());
        Assertions.assertTrue(s1.isFull());

    }
    @Test
    public void getGrill() throws InsufficientResourcesException, RemoteException {
        Tile[][] expected = new Tile[6][5];
        expected[5][0]= new Tile(CAT, "");
        Tile[] insertTile = new Tile[]{expected[5][0]};
        s1.insert(0,new int[]{1},insertTile);
        Assertions.assertEquals(expected[5][0], s1.getGrill()[5][0]);
    }

    @Test
    public void assignPoints() throws InsufficientResourcesException, RemoteException {
        int points;
        Tile[] column1 = new Tile[6];
        column1[0] = new Tile(TileType.PRIZE,"");
        column1[1] = new Tile(TileType.PRIZE,"");
        column1[2] = new Tile(TileType.PRIZE,"");
        column1[3] = new Tile(TileType.BOOK,"");
        column1[4] = new Tile(TileType.BOOK,"");
        column1[5] = new Tile(TileType.PLANT,"");

        Tile[] column2 = new Tile[6];
        column2[0] = new Tile(TileType.PRIZE,"");
        column2[1] = new Tile(TileType.PRIZE,"");
        column2[2] = new Tile(TileType.TOY,"");
        column2[3] = new Tile(TileType.BOOK,"");
        column2[4] = new Tile(TileType.PLANT,"");
        column2[5] = new Tile(TileType.PLANT,"");

        Tile[] column3 = new Tile[6];
        column3[0] = new Tile(TileType.PRIZE,"");
        column3[1] = new Tile(TileType.CAT,"");
        column3[2] = new Tile(TileType.PRIZE,"");
        column3[3] = new Tile(TileType.FRAME,"");
        column3[4] = new Tile(TileType.PLANT,"");
        column3[5] = new Tile(TileType.CAT,"");

        Tile[] column4 = new Tile[6];
        column4[0] = new Tile(TileType.CAT,"");
        column4[1] = new Tile(TileType.CAT,"");
        column4[2] = new Tile(TileType.TOY,"");
        column4[3] = new Tile(TileType.BOOK,"");
        column4[4] = new Tile(TileType.CAT,"");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.CAT,"");
        column5[1] = new Tile(TileType.CAT,"");

        s.insert(0, new int[]{1,2,3,4,5,6},column1);
        s.insert(1, new int[]{1,2,3,4,5,6},column2);
        s.insert(2, new int[]{1,2,3,4,5,6},column3);
        s.insert(3, new int[]{1,2,3,4,5}, column4);
        s.insert(4,new int[]{1,2},column5);

        points = s.assignPoints();

        Assertions.assertEquals(18,points);
    }

}