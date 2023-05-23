package Model;

import softeng_gc10_My_Shelfie.Model.CommonGoals.LinearPatterns;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import softeng_gc10_My_Shelfie.Model.Shelf;
import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Model.TileType;

import javax.naming.InsufficientResourcesException;
import java.rmi.RemoteException;

class LinearPatternsTest {

     LinearPatterns lp1 = new LinearPatterns(3,3,'v'," ");
     LinearPatterns lp2 = new LinearPatterns(6,2,'v', " ");
     LinearPatterns lp3 = new LinearPatterns(3,4,'h', " ");
     LinearPatterns lp4 = new LinearPatterns(5,2,'h', " ");

     private final Shelf shelf1 = new Shelf();
     private final Shelf shelf2 = new Shelf();
     private final Shelf shelf3 = new Shelf();
     private final Shelf shelf4 = new Shelf();

     @Test
     public void init1() throws InsufficientResourcesException, RemoteException {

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


          shelf1.insert(0, new int[]{1,2,3,4,5,6},column1);
          shelf1.insert(1, new int[]{1,2,3,4,5,6},column2);
          shelf1.insert(2, new int[]{1,2,3,4,5,6},column3);
          shelf1.insert(3, new int[]{1,2,3,4,5,6},column4);

          Assertions.assertTrue(lp1.checkPattern(shelf1));
          Assertions.assertFalse(lp2.checkPattern(shelf1));
          Assertions.assertFalse(lp3.checkPattern(shelf1));
          Assertions.assertFalse(lp4.checkPattern(shelf1));
     }

     @Test
     public void init2() throws InsufficientResourcesException, RemoteException {

          Tile[] column1 = new Tile[6];
          Tile[] column2 = new Tile[6];
          Tile[] column3 = new Tile[6];
          Tile[] column4 = new Tile[6];
          Tile[] column5 = new Tile[6];

          column1[0]= new Tile(TileType.PLANT,"");
          column2[0]= new Tile(TileType.TOY,"");
          column3[0]= new Tile(TileType.BOOK,"");
          column4[0]= new Tile(TileType.FRAME,"");
          column5[0]= new Tile(TileType.CAT,"");

          column1[1] = new Tile(TileType.BOOK,"");
          column2[1] = new Tile(TileType.BOOK,"");
          column3[1] = new Tile(TileType.PRIZE,"");
          column4[1] = new Tile(TileType.BOOK,"");
          column5[1] = new Tile(TileType.BOOK,"");

          column1[2] = new Tile(TileType.PRIZE,"");
          column2[2] = new Tile(TileType.TOY,"");
          column3[2] = new Tile(TileType.PLANT,"");
          column4[2] = new Tile(TileType.PRIZE,"");
          column5[2] = new Tile(TileType.CAT,"");

          column1[3] = new Tile(TileType.TOY,"");
          column2[3] = new Tile(TileType.BOOK,"");
          column3[3] = new Tile(TileType.BOOK,"");
          column4[3] = new Tile(TileType.PLANT,"");
          column5[3] = new Tile(TileType.PRIZE,"");

          column1[4] = new Tile(TileType.FRAME,"");
          column4[4] = new Tile(TileType.CAT, "");

          column1[5] = new Tile(TileType.CAT,"");
          column4[5] = new Tile(TileType.TOY, "");

          shelf2.insert(0, new int[]{1,2,3,4,5,6},column1);
          shelf2.insert(1, new int[]{1,2,3,4},column2);
          shelf2.insert(2, new int[]{1,2,3,4},column3);
          shelf2.insert(3, new int[]{1,2,3,4,5,6},column4);
          shelf2.insert(4, new int[]{1,2,3,4},column5);

          Assertions.assertFalse(lp1.checkPattern(shelf2));
          Assertions.assertTrue(lp2.checkPattern(shelf2));
          Assertions.assertFalse(lp3.checkPattern(shelf2));
          Assertions.assertFalse(lp4.checkPattern(shelf2));
     }

     @Test
     public void init3() throws InsufficientResourcesException, RemoteException {


          Tile[] column1 = new Tile[6];
          Tile[] column2 = new Tile[6];
          Tile[] column3 = new Tile[6];
          Tile[] column4 = new Tile[6];
          Tile[] column5 = new Tile[6];

          column1[0]= new Tile(TileType.FRAME,"");
          column2[0]= new Tile(TileType.FRAME,"");
          column3[0]= new Tile(TileType.BOOK,"");
          column4[0]= new Tile(TileType.FRAME,"");
          column5[0]= new Tile(TileType.CAT,"");

          column1[1] = new Tile(TileType.BOOK,"");
          column2[1] = new Tile(TileType.BOOK,"");
          column3[1] = new Tile(TileType.PRIZE,"");
          column4[1] = new Tile(TileType.BOOK,"");
          column5[1] = new Tile(TileType.BOOK,"");

          column1[2] = new Tile(TileType.PRIZE,"");
          column2[2] = new Tile(TileType.CAT,"");
          column3[2] = new Tile(TileType.PLANT,"");
          column4[2] = new Tile(TileType.PRIZE,"");
          column5[2] = new Tile(TileType.CAT,"");

          column1[3] = new Tile(TileType.TOY,"");
          column2[3] = new Tile(TileType.TOY,"");
          column3[3] = new Tile(TileType.TOY,"");
          column4[3] = new Tile(TileType.PLANT,"");
          column5[3] = new Tile(TileType.PLANT,"");



          shelf3.insert(0, new int[]{1,2,3,4},column1);
          shelf3.insert(1, new int[]{1,2,3,4},column2);
          shelf3.insert(2, new int[]{1,2,3,4},column3);
          shelf3.insert(3, new int[]{1,2,3,4},column4);
          shelf3.insert(4, new int[]{1,2,3,4},column5);

          Assertions.assertFalse(lp1.checkPattern(shelf3));
          Assertions.assertFalse(lp2.checkPattern(shelf3));
          Assertions.assertTrue(lp3.checkPattern(shelf3));
          Assertions.assertFalse(lp4.checkPattern(shelf3));
     }

     @Test
     public void init4() throws InsufficientResourcesException, RemoteException {

          Tile[] column1 = new Tile[6];
          column1[0] = new Tile(TileType.PLANT, "");
          column1[1] = new Tile(TileType.TOY, "");
          column1[2] = new Tile(TileType.PRIZE, "");
          column1[3] = new Tile(TileType.CAT, "");
          column1[4] = new Tile(TileType.BOOK, "");
          column1[5] = new Tile(TileType.PRIZE, "");

          Tile[] column2 = new Tile[6];
          column2[0] = new Tile(TileType.PLANT, "");
          column2[1] = new Tile(TileType.FRAME, "");
          column2[2] = new Tile(TileType.TOY, "");
          column2[3] = new Tile(TileType.CAT, "");
          column2[4] = new Tile(TileType.PRIZE, "");

          Tile[] column3 = new Tile[6];
          column3[0] = new Tile(TileType.PLANT, "");
          column3[1] = new Tile(TileType.PLANT, "");
          column3[2] = new Tile(TileType.PLANT, "");
          column3[3] = new Tile(TileType.PLANT, "");
          column3[4] = new Tile(TileType.PLANT, "");
          column3[5] = new Tile(TileType.CAT, "");

          Tile[] column4 = new Tile[6];
          column4[0] = new Tile(TileType.BOOK, "");
          column4[1] = new Tile(TileType.BOOK, "");
          column4[2] = new Tile(TileType.CAT, "");

          Tile[] column5 = new Tile[6];
          column5[0] = new Tile(TileType.BOOK, "");
          column5[1] = new Tile(TileType.CAT, "");
          column5[2] = new Tile(TileType.FRAME, "");
          column5[3] = new Tile(TileType.PRIZE, "");
          column5[4] = new Tile(TileType.PLANT, "");
          column5[5] = new Tile(TileType.TOY, "");


          shelf4.insert(0, new int[]{1,2,3,4,5,6},column1);
          shelf4.insert(1, new int[]{1,2,3,4,5},column2);
          shelf4.insert(2, new int[]{1,2,3,4,5,6},column3);
          shelf4.insert(3, new int[]{1,2,3},column4);
          shelf4.insert(4, new int[]{1,2,3,4,5,6},column5);

          Assertions.assertFalse(lp1.checkPattern(shelf4));
          Assertions.assertFalse(lp2.checkPattern(shelf4));
          Assertions.assertFalse(lp3.checkPattern(shelf4));
          Assertions.assertTrue(lp4.checkPattern(shelf4));

     }


}
