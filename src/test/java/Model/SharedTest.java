package Model;

import softeng_gc10_My_Shelfie.Model.*;
import softeng_gc10_My_Shelfie.Model.CommonGoals.SquarePattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;
import java.util.*;

class SharedTest {

    ArrayList<Player> sharedQueue = new ArrayList<>();
    Shared targetGoal1 = new SquarePattern(" ");
    Shared targetGoal2 = new SquarePattern(" ");
    Shared targetGoal3 = new SquarePattern(" ");



    @Test
    void checkPattern() throws InsufficientResourcesException, IOException {
        Shelf s1 = new Shelf();
        Player P1 = new Player("Jeff",0);
        sharedQueue.add(P1);

        Tile[] column1 = new Tile[6];
        column1[0] = new Tile(TileType.TOY, "");
        column1[1] = new Tile(TileType.CAT, "");
        column1[2] = new Tile(TileType.TOY, "");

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
        column4[3] = new Tile(TileType.TOY, "");

        Tile[] column5 = new Tile[6];
        column5[0] = new Tile(TileType.BOOK, "");
        column5[1] = new Tile(TileType.BOOK, "");
        column5[2] = new Tile(TileType.TOY, "");
        column5[3] = new Tile(TileType.TOY, "");
        column5[4] = new Tile(TileType.TOY, "");
        column5[5] = new Tile(TileType.BOOK, "");


        s1.insert(0, new int[]{1,2,3},column1);
        s1.insert(1, new int[]{1,2,3,4,5},column2);
        s1.insert(2, new int[]{1,2,3,4,5,6},column3);
        s1.insert(3, new int[]{1,2,3,4},column4);
        s1.insert(4, new int[]{1,2,3,4,5,6},column5);

        if(targetGoal1.checkPattern(s1))
            Assertions.assertEquals(4,targetGoal1.getToken().getPoint());
        if(targetGoal2.checkPattern(s1))
            Assertions.assertEquals(6,targetGoal2.getToken().getPoint());
        sharedQueue.clear();
        if(targetGoal3.checkPattern(s1))
            Assertions.assertEquals(8,targetGoal3.getToken().getPoint());



    }

}