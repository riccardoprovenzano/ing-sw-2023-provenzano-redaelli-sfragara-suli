package softeng_gc10_My_Shelfie.Model;

import softeng_gc10_My_Shelfie.Listener.ClientListener;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.io.Serializable;
import java.util.*;


public class Shelf implements Serializable {

    public final int COLUMNS = 5;
    public final int ROWS = 6;
    private final Tile[][] grill;
    private Token endPoint;
    private int countNearBy;
    private List<Token> sharedTokens;
    private final ArrayList<ClientListener> listeners;

    public Shelf() {
        listeners = new ArrayList<>();
        grill = new Tile[ROWS][COLUMNS];

        sharedTokens = new ArrayList<>();
    }

    //SHELF
    /**
     * Check if this object have no more cells left.
     * @return true, if the Shelf is full, false otherwise
     */
    public boolean isFull() {
        int i, j;
        for (i = ROWS - 1; i >= 0; i--) {
            for (j = 0; j < COLUMNS; j++) {
                if (this.getTile(i, j) == null)
                    return false;
            }
        }
        return true;
    }

    /**
     * Find the first element free for a given column
     * @param column column where to find the first element free
     * @return the index of the row of the first free element
     */
    public int getFirstFree(int column) {
        for (int i = 0; i < ROWS; i++) {
            if (this.getTile(i, column) != null)
                return i - 1;
        }
        return 5;
    }

    /**
     * Count and return the number of free spaces in the Shelf
     * @return the number of free spaces in the Shelf
     */
    public int getAvailableSpaces() {
        int max=0;
        for(int i=0; i<COLUMNS; i++){
            if(getFirstFree(i)+1>max){
                max=getFirstFree(i)+1;
            }
        }
        return max;
    }

    //GRILL
    public Tile getTile(int row, int column) {
        return grill[row][column];
    }
    public Tile[][] getGrill() {
        return this.grill;
    }
    public void insert(int columnIndex, int [] orderTile, Tile[] popTiles) throws InsufficientResourcesException {
        Tile [] chosenTile = new Tile[popTiles.length];
        int index = 0;
        if(columnIndex < 0 || columnIndex > COLUMNS-1){
            throw new ArrayIndexOutOfBoundsException("Error in the values.");
        }
        for(int i=0; i < orderTile.length; i++){
            if(orderTile[i] > popTiles.length){
                throw new ArrayIndexOutOfBoundsException("Error in the values.");
            }

            /*
            for(int j=0;j < orderTile.length;j++){
                if(orderTile[j] == i+1){
                    index = j;
                    break;
                }
            }*/
            //chosenTile[index] = popTiles[i];
            chosenTile[orderTile[i]-1] = popTiles[i];
        }
        if (this.getTile(chosenTile.length - 1, columnIndex) != null)
            throw new InsufficientResourcesException("Insufficient spaces in the selected column.");
        else {
            int i = this.getFirstFree(columnIndex);

            for (int j = 0; j < chosenTile.length; j++) {
                this.grill[i - j][columnIndex] = chosenTile[j];
            }
        }
        //notifyListeners();
    }

    //ADJACENT TILES
    public int assignPoints() {
        int totPoints = 0;
        TileType checkType;
        countNearBy = 0;
        for (int k = ROWS - 1; k >= 0; k--) {
            for (int n = 0; n < COLUMNS; n++) {
                if (grill[k][n] != null && grill[k][n].getFlag()) {
                    checkType = grill[k][n].getType();
                    grill[k][n].setTrueFlag();
                    countAdjacent(grill, k, n, checkType);
                    countNearBy++;
                    if (countNearBy >= 6)
                        totPoints += 8;
                    else if (countNearBy == 5)
                        totPoints += 5;
                    else if (countNearBy == 4)
                        totPoints += 3;
                    else if (countNearBy == 3)
                        totPoints += 2;
                    else
                        totPoints += 0;
                    countNearBy = 0;
                }
            }
        }
        return totPoints;
    }
    private void countAdjacent(Tile[][] checkAdj, int i, int j, TileType type) {

        //NORTH DIRECTION
        if (i != 0 && checkAdj[i - 1][j] != null) {
            if (checkAdj[i - 1][j].getFlag() && checkAdj[i - 1][j].getType() == type) {
                countNearBy++;
                checkAdj[i - 1][j].setTrueFlag();
                countAdjacent(checkAdj, i - 1, j, type);
            }
        }
        //SOUTH DIRECTION
        if (i != ROWS - 1 && checkAdj[i + 1][j] != null) {
            if (checkAdj[i + 1][j].getFlag() && checkAdj[i + 1][j].getType() == type) {
                countNearBy++;
                checkAdj[i + 1][j].setTrueFlag();
                countAdjacent(checkAdj, i + 1, j, type);
            }
        }
        //WEST DIRECTION
        if (j != 0 && checkAdj[i][j - 1] != null) {
            if (checkAdj[i][j - 1].getFlag() && checkAdj[i][j - 1].getType() == type) {
                countNearBy++;
                checkAdj[i][j - 1].setTrueFlag();
                countAdjacent(checkAdj, i, j - 1, type);
            }
        }
        //EAST DIRECTION
        if (j != COLUMNS - 1 && checkAdj[i][j + 1] != null) {
            if (checkAdj[i][j + 1].getFlag() && checkAdj[i][j + 1].getType() == type) {
                countNearBy++;
                checkAdj[i][j + 1].setTrueFlag();
                countAdjacent(checkAdj, i, j + 1, type);
            }
        }
    }

    //END POINT
    public void setEndPoint(Token endPoint) {
        this.endPoint = endPoint;
        //notifyListeners();
    }
    public Token getEndPoint() {
        return endPoint;
    }

    //LISTENERS
    public void addListener (ClientListener listener){
        listeners.add(listener);
    }
    /*private void notifyListeners() {
        for(ClientListener listener : listeners){
            listener.insertInShelf(new ShelfView(this, listener.getNickname()));
        }
    }*/

    public void notifyShelf(ClientListener listener, String nickname,boolean isFirst, int np) {
        if(listener!=null)
            listener.receiveShelf(new ShelfView(this, nickname,isFirst),np);
    }
    public void addSharedToken(Token t){
        sharedTokens.add(t);
    }

    public List<Token> getSharedTokens(){
        return sharedTokens;
    }
}