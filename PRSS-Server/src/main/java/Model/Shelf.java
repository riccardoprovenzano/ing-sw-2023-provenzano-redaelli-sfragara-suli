package Model;

import javax.naming.InsufficientResourcesException;

//controllare metodi perchè le condizioni risultano sempre vere o sempre false

public class Shelf {
    private final int COLUMNS = 5;
    private final int ROWS = 6;
    private Tile[][] grill;

    public Shelf (){

        grill = new Tile [ROWS][COLUMNS];
    }

    public int getFirstFree(int column)
    {
        for(int i=0;i<ROWS;i++)
        {
            if(!(this.getTile(i,column).equals(null)))
                return i-1;
        }
        return 5;
    }
    public void insert(int columnIndex, Tile...chosenTile) throws InsufficientResourcesException {
        if(!this.getTile( chosenTile.length -1, columnIndex).equals(null))
            throw new InsufficientResourcesException();
        else {
            int i = this.getFirstFree(columnIndex);

            for (int j = 0; j < chosenTile.length; j++) {
                this.grill[i - j][columnIndex] = chosenTile[j];
                chosenTile[j].setIsSettable(false); //in attesa di chiarimenti da richard
            }

        }
    }

    public Tile getTile(int row, int column) {
        return grill[row][column];
    }

    public boolean isFull() {
        int i,j;
        for(i=ROWS-1;i>0;i--)
        {
            for(j=0;j<COLUMNS-1;i++)
            {
                if (this.getTile(i,j).equals(null))
                    return false;
            }
        }
        return true;
    }


}