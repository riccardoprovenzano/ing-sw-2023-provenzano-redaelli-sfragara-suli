package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.Player;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;


class PersonalTest {

    Player P1,P2;

    {
        P1 = new Player("Jeff",0);
        P2 = new Player("Lola",2);
    }



    @BeforeEach
    void setUp() throws InsufficientResourcesException, IOException {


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

        P1.getPlayerShelf().insert(0, new int[]{1,2,3,4,5,6},column1);
        P1.getPlayerShelf().insert(1, new int[]{1,2,3,4,5,6},column2);
        P1.getPlayerShelf().insert(2,new int[]{1,2,3,4,5,6}, column3);
        P1.getPlayerShelf().insert(3, new int[]{1,2,3,4,5,6},column4);
        P1.getPlayerShelf().insert(4, new int[]{1,2,3,4,5,6},column5);

    }
    @Test
    void matchingTile() {
        Assertions.assertEquals("Elements/personal goal cards/Personal_Goals12.png", P1.getPersonalGoal().getFrontImage());
        Assertions.assertEquals(TileType.CAT, P1.getPersonalGoal().getPattern().get(new Coordinate(5,0)));
        int actual = P1.getPersonalGoal().matchingTile(P1.getPlayerShelf());
        Assertions.assertEquals(2,actual);
    }




}
