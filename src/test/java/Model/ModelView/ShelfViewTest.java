package Model.ModelView;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.*;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.util.ArrayList;

public class ShelfViewTest {

    ShelfView shelfView;

    private void createShelfView() throws InsufficientResourcesException {
        Assertions.assertNull(shelfView);
        Shelf shelf = new Shelf();

        Tile[] column1 = new Tile[6];
        column1[0] = new Tile(TileType.BOOK, "");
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
        column2[5] = new Tile(TileType.PRIZE, "");

        Tile[] column3 = new Tile[6];
        column3[0] = new Tile(TileType.PRIZE, "");
        column3[1] = new Tile(TileType.BOOK, "");
        column3[2] = new Tile(TileType.BOOK, "");
        column3[3] = new Tile(TileType.FRAME, "");
        column3[4] = new Tile(TileType.FRAME, "");
        column3[5] = new Tile(TileType.FRAME, "");

        Tile[] column4 = new Tile[6];
        column4[0] = new Tile(TileType.TOY, "");
        column4[1] = new Tile(TileType.CAT, "");
        column4[2] = new Tile(TileType.CAT, "");
        column4[3] = new Tile(TileType.PLANT, "");
        column4[4] = new Tile(TileType.FRAME, "");
        column4[5] = new Tile(TileType.CAT, "");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.CAT, "");
        column5[1] = new Tile(TileType.PLANT, "");
        column5[2] = new Tile(TileType.PLANT, "");
        column5[3] = new Tile(TileType.CAT, "");
        column5[4] = new Tile(TileType.CAT, "");
        column5[5] = new Tile(TileType.CAT, "");

        shelf.insert(0, new int[]{1,2,3,4,5,6},column1);
        shelf.insert(1, new int[]{1,2,3,4,5,6},column2);
        shelf.insert(2,new int[]{1,2,3,4,5,6}, column3);
        shelf.insert(3, new int[]{1,2,3,4,5,6},column4);
        shelf.insert(4, new int[]{1,2,3,4,5,6},column5);

        shelfView = new ShelfView(shelf,"Saturn",false);
    }

    @Test
    public void testMethods() throws InsufficientResourcesException {
        createShelfView();

        Shelf shelfTest = new Shelf();

        Tile[] column1 = new Tile[6];
        column1[0] = new Tile(TileType.BOOK, "");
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
        column2[5] = new Tile(TileType.PRIZE, "");

        Tile[] column3 = new Tile[6];
        column3[0] = new Tile(TileType.PRIZE, "");
        column3[1] = new Tile(TileType.BOOK, "");
        column3[2] = new Tile(TileType.BOOK, "");
        column3[3] = new Tile(TileType.FRAME, "");
        column3[4] = new Tile(TileType.FRAME, "");
        column3[5] = new Tile(TileType.FRAME, "");

        Tile[] column4 = new Tile[6];
        column4[0] = new Tile(TileType.TOY, "");
        column4[1] = new Tile(TileType.CAT, "");
        column4[2] = new Tile(TileType.CAT, "");
        column4[3] = new Tile(TileType.PLANT, "");
        column4[4] = new Tile(TileType.FRAME, "");
        column4[5] = new Tile(TileType.CAT, "");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.CAT, "");
        column5[1] = new Tile(TileType.PLANT, "");
        column5[2] = new Tile(TileType.PLANT, "");
        column5[3] = new Tile(TileType.CAT, "");
        column5[4] = new Tile(TileType.CAT, "");
        column5[5] = new Tile(TileType.CAT, "");

        shelfTest.insert(0, new int[]{1,2,3,4,5,6},column1);
        shelfTest.insert(1, new int[]{1,2,3,4,5,6},column2);
        shelfTest.insert(2,new int[]{1,2,3,4,5,6}, column3);
        shelfTest.insert(3, new int[]{1,2,3,4,5,6},column4);
        shelfTest.insert(4, new int[]{1,2,3,4,5,6},column5);

        Assertions.assertEquals("Saturn",shelfView.getNickname());
        for(int i=0;i<6;i++){
            for(int j=0;j<5;j++){
                Assertions.assertEquals(shelfTest.getTile(i,j).getType(),shelfView.getGrill()[i][j].getType());
            }
        }
        Assertions.assertNull(shelfView.getEndPoint());
        Assertions.assertFalse(shelfView.isFirst());
        Assertions.assertEquals(new ArrayList<>(),shelfView.getSharedTokens());
    }

}
