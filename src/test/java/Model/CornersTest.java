package Model;

import softeng_gc10_My_Shelfie.Model.CommonGoals.CornersPattern;
import org.junit.*;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;

import static org.junit.Assert.*;

public class CornersTest {

    Shelf s;
    Shelf s1;
    Shelf s2;
    CornersPattern cp;
    CornersPattern cp1;
    CornersPattern cp2;

    @Before
    public void setUp() throws Exception {
        s = new Shelf();
        cp = new CornersPattern("");

        s1 = new Shelf();
        cp1 = new CornersPattern("");

        s2 = new Shelf();
        cp2 = new CornersPattern("");

        Tile[] column1 = new Tile[6];
        column1[0] = new Tile(TileType.BOOK, "");
        column1[1] = new Tile(TileType.CAT, "");
        column1[2] = new Tile(TileType.TOY, "");
        column1[3] = new Tile(TileType.TOY, "");
        column1[4] = new Tile(TileType.BOOK, "");
        column1[5] = new Tile(TileType.BOOK, "");


        Tile[] column2 = new Tile[6];
        column2[0] = new Tile(TileType.BOOK, "");
        column2[1] = new Tile(TileType.TOY, "");
        column2[2] = new Tile(TileType.CAT, "");
        column2[3] = new Tile(TileType.CAT, "");
        column2[4] = new Tile(TileType.BOOK, "");

        Tile[] column3 = new Tile[6];
        column3[0] = new Tile(TileType.TOY, "");
        column3[1] = new Tile(TileType.BOOK, "");
        column3[2] = new Tile(TileType.TOY, "");
        column3[3] = new Tile(TileType.TOY, "");
        column3[4] = new Tile(TileType.TOY, "");
        column3[5] = new Tile(TileType.BOOK, "");

        Tile[] column4 = new Tile[6];
        column4[0] = new Tile(TileType.BOOK, "");
        column4[1] = new Tile(TileType.BOOK, "");
        column4[2] = new Tile(TileType.TOY, "");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.BOOK, "");
        column5[1] = new Tile(TileType.BOOK, "");
        column5[2] = new Tile(TileType.TOY, "");
        column5[3] = new Tile(TileType.TOY, "");
        column5[4] = new Tile(TileType.TOY, "");
        column5[5] = new Tile(TileType.BOOK, "");


        s.insert(0, new int[]{1,2,3,4,5,6},column1);
        s.insert(1, new int[]{1,2,3,4,5},column2);
        s.insert(2, new int[]{1,2,3,4,5,6},column3);
        s.insert(3, new int[]{1,2,3},column4);
        s.insert(4, new int[]{1,2,3,4,5,6},column5);

        Tile[] column11 = new Tile[6];
        column11[0] = new Tile(TileType.TOY, "");
        column11[1] = new Tile(TileType.CAT, "");
        column11[2] = new Tile(TileType.CAT, "");

        Tile[] column12 = new Tile[6];
        column12[0] = new Tile(TileType.BOOK, "");
        column12[1] = new Tile(TileType.TOY, "");
        column12[2] = new Tile(TileType.CAT, "");
        column12[3] = new Tile(TileType.CAT, "");
        column12[4] = new Tile(TileType.BOOK, "");

        Tile[] column13 = new Tile[6];
        column13[0] = new Tile(TileType.TOY, "");
        column13[1] = new Tile(TileType.BOOK, "");
        column13[2] = new Tile(TileType.TOY, "");
        column13[3] = new Tile(TileType.TOY, "");
        column13[4] = new Tile(TileType.TOY, "");
        column13[5] = new Tile(TileType.BOOK, "");

        Tile[] column14 = new Tile[6];
        column14[0] = new Tile(TileType.BOOK, "");
        column14[1] = new Tile(TileType.BOOK, "");
        column14[2] = new Tile(TileType.TOY, "");

        Tile[] column15 = new Tile[6];
        column15[0] = new Tile(TileType.BOOK, "");
        column15[1] = new Tile(TileType.PLANT, "");
        column15[2] = new Tile(TileType.PLANT, "");
        column15[3] = new Tile(TileType.PLANT, "");
        column15[4] = new Tile(TileType.PLANT, "");
        column15[5] = new Tile(TileType.PLANT, "");


        s1.insert(0, new int[]{1,2,3},column11);
        s1.insert(1, new int[]{1,2,3,4,5},column12);
        s1.insert(2, new int[]{1,2,3,4,5,6},column13);
        s1.insert(3, new int[]{1,2,3},column14);
        s1.insert(4, new int[]{1,2,3,4,5,6},column15);

        Tile[] column21 = new Tile[6];
        column21[0] = new Tile(TileType.PLANT, "");
        column21[1] = new Tile(TileType.CAT, "");
        column21[2] = new Tile(TileType.CAT, "");
        column21[3] = new Tile(TileType.CAT, "");
        column21[4] = new Tile(TileType.CAT, "");
        column21[5] = new Tile(TileType.CAT, "");

        Tile[] column22 = new Tile[6];
        column22[0] = new Tile(TileType.BOOK, "");
        column22[1] = new Tile(TileType.TOY, "");
        column22[2] = new Tile(TileType.CAT, "");
        column22[3] = new Tile(TileType.CAT, "");
        column22[4] = new Tile(TileType.BOOK, "");

        Tile[] column23 = new Tile[6];
        column23[0] = new Tile(TileType.TOY, "");
        column23[1] = new Tile(TileType.BOOK, "");
        column23[2] = new Tile(TileType.TOY, "");
        column23[3] = new Tile(TileType.TOY, "");
        column23[4] = new Tile(TileType.TOY, "");
        column23[5] = new Tile(TileType.BOOK, "");

        Tile[] column24 = new Tile[6];
        column24[0] = new Tile(TileType.BOOK, "");
        column24[1] = new Tile(TileType.BOOK, "");
        column24[2] = new Tile(TileType.TOY, "");

        Tile[] column25 = new Tile[6];
        column25[0] = new Tile(TileType.PLANT, "");
        column25[1] = new Tile(TileType.PLANT, "");
        column25[2] = new Tile(TileType.PLANT, "");
        column25[3] = new Tile(TileType.PLANT, "");
        column25[4] = new Tile(TileType.PLANT, "");
        column25[5] = new Tile(TileType.PLANT, "");


        s2.insert(0, new int[]{1,2,3,4,5,6},column21);
        s2.insert(1, new int[]{1,2,3,4,5},column22);
        s2.insert(2, new int[]{1,2,3,4,5,6},column23);
        s2.insert(3, new int[]{1,2,3},column24);
        s2.insert(4, new int[]{1,2,3,4,5,6},column25);
    }

    @Test
    public void runPattern() {
        assertTrue(cp.checkPattern(s));
        assertFalse(cp1.checkPattern(s1));
        assertFalse(cp2.checkPattern(s2));
    }

}

