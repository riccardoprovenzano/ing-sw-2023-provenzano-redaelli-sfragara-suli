package Model;

import softeng_gc10_My_Shelfie.Model.CommonGoals.DiagonalPattern;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;


public class DiagonalPatternTest {

    Shelf s;
    Shelf s1;
    Shelf s2;
    Shelf s3;
    Shelf s4;
    Shelf s5;
    DiagonalPattern dp;

    @Before
    public void setUp() throws Exception {
        dp = new DiagonalPattern(" ");

        s = new Shelf();
        s1 = new Shelf();
        s2 = new Shelf();
        s3 = new Shelf();
        s4 = new Shelf();
        s5 = new Shelf();

        Tile[] column1 = new Tile[6];
        column1[0] = new Tile(TileType.TOY, "");
        column1[1] = new Tile(TileType.TOY, "");
        column1[2] = new Tile(TileType.TOY, "");
        column1[3] = new Tile(TileType.TOY, "");
        column1[4] = new Tile(TileType.CAT, "");
        column1[5] = new Tile(TileType.TOY, "");


        Tile[] column2 = new Tile[6];
        column2[0] = new Tile(TileType.TOY, "");
        column2[1] = new Tile(TileType.TOY, "");
        column2[2] = new Tile(TileType.TOY, "");
        column2[3] = new Tile(TileType.CAT, "");
        column2[4] = new Tile(TileType.PLANT, "");

        Tile[] column3 = new Tile[6];
        column3[0] = new Tile(TileType.TOY, "");
        column3[1] = new Tile(TileType.BOOK, "");
        column3[2] = new Tile(TileType.CAT, "");
        column3[3] = new Tile(TileType.PLANT, "");

        Tile[] column4 = new Tile[6];
        column4[0] = new Tile(TileType.TOY, "");
        column4[1] = new Tile(TileType.CAT, "");
        column4[2] = new Tile(TileType.PLANT, "");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.CAT, "");
        column5[1] = new Tile(TileType.PLANT, "");
        column5[2] = new Tile(TileType.FRAME, "");

        Tile[] column12 = new Tile[6];
        column12[0] = new Tile(TileType.TOY, "");
        column12[1] = new Tile(TileType.FRAME, "");
        column12[2] = new Tile(TileType.TOY, "");

        Tile[] column31 = new Tile[6];
        column31[0] = new Tile(TileType.TOY, "");
        column31[1] = new Tile(TileType.TOY, "");
        column31[2] = new Tile(TileType.TOY, "");
        column31[3] = new Tile(TileType.TOY, "");
        column31[4] = new Tile(TileType.BOOK, "");
        column31[5] = new Tile(TileType.PLANT, "");

        s1.insert(0, new int[]{1,2,3,4,5,6}, column1);
        s1.insert(1,new int[]{1,2,3,4,5}, column2);
        s1.insert(2,new int[]{1,2,3,4}, column3);
        s1.insert(3, new int[]{1,2,3},column4);
        s1.insert(4, new int[]{1,2,3},column5);

        s2.insert(0, new int[]{1,2,3},column5);
        s2.insert(1,new int[]{1,2,3}, column4);
        s2.insert(2, new int[]{1,2,3,4},column3);
        s2.insert(3,new int[]{1,2,3}, column12);
        s2.insert(4,new int[]{1,2,3}, column5);

        s3.insert(0, new int[]{1,2,3,4,5,6},column31);
        s3.insert(1, new int[]{1,2,3,4,5},column2);
        s3.insert(2, new int[]{1,2,3,4},column3);
        s3.insert(3,new int[]{1,2,3}, column4);
        s3.insert(4, new int[]{1,2,3},column5);

        s4.insert(0, new int[]{1,2,3,4,5,6},column31);
        s4.insert(1, new int[]{1,2,3,4,5},column2);
        s4.insert(2, new int[]{1,2,3,4},column3);
        s4.insert(3, new int[]{1,2,3},column4);

        s5.insert(0, new int[]{1,2,3},column5);
        s5.insert(1, new int[]{1,2,3},column4);
        s5.insert(2,new int[]{1,2,3,4}, column3);
        s5.insert(3, new int[]{1,2,3,4,5},column2);
        s5.insert(4,new int[]{1,2,3,4,5,6}, column31);


    }

    @After
    public void tearDown() {
        dp = null;

        s = null;
        s1 = null;
        s2 = null;
        s3 = null;
        s4 = null;
        s5 = null;

    }

    @Test
    public void shelfIsEmpty() {

        Assertions.assertFalse(dp.checkPattern(s));
    }

    @Test
    public void shelfIsCorrect() {
        Assertions.assertEquals(TileType.TOY, s1.getTile(5, 0).getType());
        Assertions.assertTrue(dp.checkPattern(s1));
        Assertions.assertTrue(dp.checkPattern(s3));
        Assertions.assertTrue(dp.checkPattern(s5));
    }

    @Test
    public void shelfIsWrong() {
        Assertions.assertFalse(dp.checkPattern(s2));
        Assertions.assertFalse(dp.checkPattern(s4));
    }

}
