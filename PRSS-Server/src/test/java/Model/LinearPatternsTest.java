package Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.naming.InsufficientResourcesException;

class LinearPatternsTest {

     LinearPatterns lp1;
     LinearPatterns lp2;
     LinearPatterns lp3;
     LinearPatterns lp4;

     private final Shelf shelf1 = new Shelf();
     private final Shelf shelf2 = new Shelf();
     private final Shelf shelf3 = new Shelf();
     private final Shelf shelf4 = new Shelf();

     @Test
     public void init1() throws InsufficientResourcesException {
          lp1 = new LinearPatterns(3,3,'v');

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
          //column2[5]= new Tile(TileType.FRAME,"");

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




          shelf1.insert(0, column1);
          shelf1.insert(1, column2);
          shelf1.insert(2, column3);
          shelf1.insert(3, column4);


          Assertions.assertTrue(lp1.checkPattern(shelf1));
     }

}