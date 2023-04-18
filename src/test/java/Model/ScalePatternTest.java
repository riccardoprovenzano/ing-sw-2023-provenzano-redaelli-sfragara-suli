package Model;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.junit.jupiter.api.Assertions;

import javax.naming.InsufficientResourcesException;


public class ScalePatternTest {
    /*
        Shelf s;
        Shelf s1;
        Shelf s2;
        Shelf s3;
        Shelf s4;
        ScalePattern sp;

        @Before
        public void setUp() throws InsufficientResourcesException {
            sp = new ScalePattern();
            s = new Shelf();

            s1 = new Shelf();
            Tile[] column1 = new Tile[6];
            column1[0] = new Tile(TileType.TOY, "");
            column1[1] = new Tile(TileType.TOY, "");

            Tile[] column2 = new Tile[6];
            column2[0] = new Tile(TileType.TOY, "");
            column2[1] = new Tile(TileType.TOY, "");
            column2[2] = new Tile(TileType.TOY, "");

            Tile[] column3 = new Tile[6];
            column3[0] = new Tile(TileType.TOY, "");
            column3[1] = new Tile(TileType.BOOK, "");
            column3[2] = new Tile(TileType.CAT, "");
            column3[3] = new Tile(TileType.PLANT, "");

            Tile[] column4 = new Tile[6];
            column4[0] = new Tile(TileType.TOY, "");
            column4[1] = new Tile(TileType.CAT, "");
            column4[2] = new Tile(TileType.FRAME, "");
            column4[3] = new Tile(TileType.FRAME, "");
            column4[4] = new Tile(TileType.FRAME, "");

            Tile[] column5 = new Tile[6];
            column5[0] = new Tile(TileType.CAT, "");
            column5[1] = new Tile(TileType.PLANT, "");
            column5[2] = new Tile(TileType.FRAME, "");
            column5[3] = new Tile(TileType.FRAME, "");
            column5[4] = new Tile(TileType.FRAME, "");
            column5[5] = new Tile(TileType.FRAME, "");

            s1.insert(0, new int[]{1,2},column1);
            s1.insert(1, new int[]{1,2,3},column2);
            s1.insert(2, new int[]{1,2,3,4},column3);
            s1.insert(3, new int[]{1,2,3,4,5},column4);
            s1.insert(4, new int[]{1,2,3,4,5,6},column5);

            s3 = new Shelf();
            Tile[] column22 = new Tile[6];
            column22[0] = new Tile(TileType.TOY, "");
            column22[1] = new Tile(TileType.TOY, "");
            s3.insert(0, new int[]{1,2},column1);
            s3.insert(1, new int[]{1,2},column22);
            s3.insert(2, new int[]{1,2,3,4},column3);
            s3.insert(3, new int[]{1,2,3,4,5},column4);
            s3.insert(4, new int[]{1,2,3,4,5,6}, column5);

            s2 = new Shelf();

            Tile[] column11 = new Tile[6];
            column11[0] = new Tile(TileType.CAT, "");
            column11[1] = new Tile(TileType.TOY, "");
            column11[2] = new Tile(TileType.TOY, "");
            column11[3] = new Tile(TileType.TOY, "");
            column11[4] = new Tile(TileType.TOY, "");

            Tile[] column12 = new Tile[6];
            column12[0] = new Tile(TileType.FRAME, "");
            column12[1] = new Tile(TileType.TOY, "");
            column12[2] = new Tile(TileType.TOY, "");
            column12[3] = new Tile(TileType.TOY, "");

            Tile[] column13 = new Tile[6];
            column13[0] = new Tile(TileType.TOY, "");
            column13[1] = new Tile(TileType.FRAME, "");
            column13[2] = new Tile(TileType.TOY, "");

            Tile[] column14 = new Tile[6];
            column14[0] = new Tile(TileType.BOOK, "");
            column14[1] = new Tile(TileType.BOOK, "");

            Tile[] column15 = new Tile[6];
            column15[0] = new Tile(TileType.BOOK, "");
            column15[1] = new Tile(TileType.PLANT, "");
            column15[2] = new Tile(TileType.PLANT, "");
            column15[3] = new Tile(TileType.PLANT, "");
            column15[4] = new Tile(TileType.TOY, "");


            s2.insert(0, new int[]{1,2,3,4,5},column11);
            s2.insert(1, new int[]{1,2,3,4},column12);
            s2.insert(2, new int[]{1,2,3},column13);
            s2.insert(3, new int[]{1,2},column14);
            s2.insert(4, new int[]{1,2,3,4,5},column15);

            s4 =new Shelf();
            Tile[] column35 = new Tile[6];
            column35[0] = new Tile(TileType.BOOK, "");
            s4.insert(0, new int[]{1,2,3,4,5},column11);
            s4.insert(1, new int[]{1,2,3,4},column12);
            s4.insert(2, new int[]{1,2,3},column13);
            s4.insert(3, new int[]{1,2},column14);
            s4.insert(4, new int[]{1},column35);
        }
        @After
        public void tearDown(){
            sp = null;

            s = null;
            s1 = null;
            s2 = null;
            s3 = null;
            s4 = null;

        }
        @Test
        public void shelfIsEmpty(){

            Assertions.assertFalse(sp.checkPattern(s));
        }
        @Test
        public void shelfIsCorrect() {


            Assertions.assertEquals(TileType.TOY, s1.getTile(5,0).getType());
            Assertions.assertTrue(sp.checkPattern(s1));
            Assertions.assertTrue(sp.checkPattern(s4));
        }
        @Test
        public void shelfIsWrong() {
            Assertions.assertEquals(TileType.CAT, s2.getTile(5,0).getType());
            Assertions.assertFalse(sp.checkPattern(s2));
            Assertions.assertFalse(sp.checkPattern(s3));
        }

     */


    }