package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.Player;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;

import javax.naming.InsufficientResourcesException;

import java.rmi.RemoteException;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    Player P1 = new Player("Jeff",0);
    Player P2 = new Player("Lola",0);
    Player P3 = new Player("Bill",0);
    Player P4 = new Player("Gigi",0);


    @Test
    void getNickname() {
        String name = P2.getNickname();
        Assertions.assertEquals("Lola",name);
    }


    @Test
    void isFirstPlayer() {
        P2.setFirstPlayer();
        assertFalse(P1.isFirstPlayer());
    }

    @Test
    void getPlayerShelf() throws InsufficientResourcesException, RemoteException {
        Shelf temp = new Shelf();

        Tile[] column1= new Tile[6];
        column1[0]= new Tile(TileType.BOOK,"");
        column1[1]= new Tile(TileType.BOOK,"");
        column1[2]= new Tile(TileType.TOY,"");
        column1[3]= new Tile(TileType.CAT,"");
        column1[4]= new Tile(TileType.BOOK,"");
        column1[5]= new Tile(TileType.TOY,"");

        Tile[] column2= new Tile[6];
        column2[0]= new Tile(TileType.PLANT,"");
        column2[1]= new Tile(TileType.BOOK,"");
        column2[2]= new Tile(TileType.TOY,"");
        column2[3]= new Tile(TileType.CAT,"");
        column2[4]= new Tile(TileType.PRIZE,"");
        column2[5]= new Tile(TileType.FRAME,"");

        Tile[] column3= new Tile[6];
        column3[0]= new Tile(TileType.PLANT,"");
        column3[1]= new Tile(TileType.PLANT,"");
        column3[2]= new Tile(TileType.PLANT,"");
        column3[3]= new Tile(TileType.PLANT,"");
        column3[4]= new Tile(TileType.PLANT,"");
        column3[5]= new Tile(TileType.CAT,"");

        Tile[] column4= new Tile[6];
        column4[0]= new Tile(TileType.TOY,"");
        column4[1]= new Tile(TileType.TOY,"");
        column4[2]= new Tile(TileType.TOY,"");
        column4[3]= new Tile(TileType.TOY,"");
        column4[4]= new Tile(TileType.TOY,"");
        column4[5]= new Tile(TileType.TOY,"");

        temp.insert(0, new int[]{1,2,3,4,5,6},column1);
        temp.insert(1, new int[]{1,2,3,4,5,6},column2);
        temp.insert(2, new int[]{1,2,3,4,5,6},column3);
        temp.insert(3, new int[]{1,2,3,4,5,6},column4);

        P3.getPlayerShelf().insert(0, new int[]{1,2,3,4,5,6},column1);
        P3.getPlayerShelf().insert(1, new int[]{1,2,3,4,5,6},column2);
        P3.getPlayerShelf().insert(2, new int[]{1,2,3,4,5,6},column3);
        P3.getPlayerShelf().insert(3,new int[]{1,2,3,4,5,6}, column4);

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 4; j++){
                Assertions.assertEquals(temp.getTile(i,j),P3.getPlayerShelf().getTile(i,j));
            }
        }
    }
    @Test
    void getPoints() throws RemoteException {

        P4.addPoints(4);
        P4.addPoints(6);
        P4.addPoints(7);

        Assertions.assertEquals(17,P4.getPoints());

    }

}