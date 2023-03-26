package Model;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;




public class DiagonalPatternTest {
    Shelf s;
    Shelf s1;
    Shelf s2;
    DiagonalPattern dp;

    @Before
    public void setUp() throws Exception {
        dp = new DiagonalPattern();

        s = new Shelf();
        s1 = new Shelf();
        s2 = new Shelf();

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
        column4[2] = new Tile(TileType.FRAME, "");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.CAT, "");
        column5[1] = new Tile(TileType.PLANT, "");
        column5[2] = new Tile(TileType.FRAME, "");


        s1.insert(0, column1);
        s1.insert(1, column2);
        s1.insert(2, column3);
        s1.insert(3, column4);
        s1.insert(4, column5);

        Tile[] column11 = new Tile[6];
        column11[0] = new Tile(TileType.TOY, "");
        column11[1] = new Tile(TileType.TOY, "");

        Tile[] column12 = new Tile[6];
        column12[0] = new Tile(TileType.FRAME, "");
        column12[1] = new Tile(TileType.TOY, "");

        Tile[] column13 = new Tile[6];
        column13[0] = new Tile(TileType.TOY, "");
        column13[1] = new Tile(TileType.FRAME, "");
        column13[2] = new Tile(TileType.TOY, "");

        Tile[] column14 = new Tile[6];
        column14[0] = new Tile(TileType.BOOK, "");
        column14[1] = new Tile(TileType.BOOK, "");
        column14[2] = new Tile(TileType.BOOK, "");
        column14[3] = new Tile(TileType.BOOK, "");

        Tile[] column15 = new Tile[6];
        column15[0] = new Tile(TileType.BOOK, "");
        column15[1] = new Tile(TileType.PLANT, "");
        column15[2] = new Tile(TileType.PLANT, "");
        column15[3] = new Tile(TileType.PLANT, "");
        column15[4] = new Tile(TileType.TOY, "");


        s2.insert(0, column11);
        s2.insert(1, column12);
        s2.insert(2, column13);
        s2.insert(3, column14);
        s2.insert(4, column15);


    }

    @After
    public void tearDown(){
        dp = null;

        s = null;
        s1 = null;
        s2 = null;

    }
    @Test
    public void shelfIsEmpty(){
        Assertions.assertFalse(dp.checkPattern(s));
    }
    @Test
    public void shelfIsCorrect() {
        Assertions.assertEquals(TileType.TOY, s1.getTile(5,0).getType());
        Assertions.assertTrue(dp.checkPattern(s1));

    }
    @Test
    public void shelfIsWrong(){
        Assertions.assertFalse(dp.checkPattern(s2));
    }

    }
