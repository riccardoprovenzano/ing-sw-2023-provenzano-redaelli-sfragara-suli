package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;
import java.util.*;


class PersonalTest {
    int pIndex;
    Player P1,P2;

    {
        try {
            P1 = new Player("Jeff",2);
            P2 = new Player("Lola",7);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
        column3[0] = new Tile(TileType.TOY, "");
        column3[1] = new Tile(TileType.BOOK, "");
        column3[2] = new Tile(TileType.TOY, "");
        column3[3] = new Tile(TileType.PLANT, "");
        column3[4] = new Tile(TileType.PRIZE, "");
        column3[5] = new Tile(TileType.PRIZE, "");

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
        column5[2] = new Tile(TileType.PRIZE, "");
        column5[3] = new Tile(TileType.PRIZE, "");
        column5[4] = new Tile(TileType.PRIZE, "");
        column5[5] = new Tile(TileType.PRIZE, "");



        P1.getPlayerShelf().insert(0, column1);
        P1.getPlayerShelf().insert(1, column2);
        P1.getPlayerShelf().insert(2, column3);
        P1.getPlayerShelf().insert(3, column4);
        P1.getPlayerShelf().insert(4, column5);


    }
    @Test
    void getPersonalGoal() {
        Assertions.assertEquals(expected, personal.getPersonalGoal());
    }

    @Test
    void matchingTile() {
        Assertions.assertEquals(12,personal.matchingTile(s) );
    }
}
