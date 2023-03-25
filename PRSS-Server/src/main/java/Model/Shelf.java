package Model;

import javax.naming.InsufficientResourcesException;


public class Shelf {
    private final int COLUMNS = 5;
    private final int ROWS = 6;
    private final Tile[][] grill;

    public Shelf (){

        grill = new Tile [ROWS][COLUMNS];
    }

    //returns the row index of the first empty space, if it's full return -1
    public int getFirstFree(int column)
    {
        for(int i=0;i<ROWS;i++)
        {
            if(this.getTile(i,column) != null)
                return i-1;
        }
        return 5;
    }

    //inserts an array of tiles in a specific column selected by the player, the order was already established
    public void insert(int columnIndex, Tile...chosenTile) throws InsufficientResourcesException {
        if(this.getTile( chosenTile.length -1, columnIndex) != null)
            throw new InsufficientResourcesException();
        else {
            int i = this.getFirstFree(columnIndex);

            for (int j = 0; j < chosenTile.length; j++) {
                this.grill[i - j][columnIndex] = chosenTile[j];
            }

        }
    }


    public Tile getTile(int row, int column) {
        return grill[row][column];
    }

    //returns true if the shelf is full
    public boolean isFull() {
        int i,j;
        for(i=ROWS-1; i>0; i--)
        {
            for(j=0 ;j<COLUMNS ; j++)
            {
                if (this.getTile(i,j)==null)
                    return false;
            }
        }
        return true;
    }

    public Tile[][] getGrill(){
        return this.grill;
    }


}