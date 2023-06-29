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
    private final List<Token> sharedTokens;
    private final ArrayList<ClientListener> listeners;
    /**
     * Constructor Shelf creates a new Shelf instance.
     */
    public Shelf() {
        listeners = new ArrayList<>();
        grill = new Tile[ROWS][COLUMNS];

        sharedTokens = new ArrayList<>();
    }

    //SHELF
    /**
     * Check if this object have no more cells free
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
     * Returns the index of the first free cell for a given column, returns -1 if the column is full
     * @param column column selected
     * @return the row of the first free cell
     */
    public int getFirstFree(int column) {
        for (int i = 0; i < ROWS; i++) {
            if (this.getTile(i, column) != null)
                return i - 1;
        }
        return 5;
    }

    /**
     * Returns the maximum number of free spaces in a column of shelf
     * @return the maximum number of free spaces in a column of shelf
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
    /**
     * @param row coordinate x
     * @param column coordinate y
     * @return Tile placed in (x,y) coordinate
     */
    public Tile getTile(int row, int column) {
        return grill[row][column];
    }
    /**
     * Returns the shelf's bi-dimensional array of tiles
     * @return the shelf's bi-dimensional array of tiles
     */
    public Tile[][] getGrill() {
        return this.grill;
    }
    /**
     * Manages tiles' insertion in the shelf, checking there is enough available space in the selected column
     * @param columnIndex selected column
     * @param orderTile tiles' order
     * @param popTiles tiles picked from board
     * @throws InsufficientResourcesException if there is not enough available space in the selected column
     */
    public void insert(int columnIndex, int [] orderTile, Tile[] popTiles) throws InsufficientResourcesException {
        Tile [] chosenTile = new Tile[popTiles.length];
        if(columnIndex < 0 || columnIndex > COLUMNS-1){
            throw new ArrayIndexOutOfBoundsException("Error in the values.");
        }
        for(int i=0; i < orderTile.length; i++){
            if(orderTile[i] > popTiles.length){
                throw new ArrayIndexOutOfBoundsException("Error in the values.");
            }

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
    }

    //ADJACENT TILES

    /**
     * Assigns points to player based on the number of adjacent tiles in their shelf
     * @return assigned points
     */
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

    /**
     * Counts the adjacent tiles with the same type in a given shelf
     * Recursive method
     * @param checkAdj shelf's bi-dimensional array of tiles to check
     * @param i starting x coordinate
     * @param j starting y coordinate
     * @param type tile's type to check
     */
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

    /**
     * Sets the end point's token when player achieved it
     * @param endPoint end point
     */
    public void setEndPoint(Token endPoint) {
        this.endPoint = endPoint;
    }

    /**
     * Returns end point's token
     * @return end point's token
     */
    public Token getEndPoint() {
        return endPoint;
    }

    //LISTENERS

    /**
     * Adding listener
     * @param listener Client Listener
     */
    public void addListener (ClientListener listener){
        listeners.add(listener);
    }
    /**
     * Notify changes to given listener sending it a ShelfView
     * @param listener listener to send ShelfView
     * @param nickname player's nickname of ShelfView
     * @param isFirst true if the player id fist
     */
    public void notifyShelf(ClientListener listener, String nickname,boolean isFirst) {
        if(listener!=null)
            listener.receiveShelf(new ShelfView(this, nickname,isFirst));
    }

    /**
     * Adds common goal's token when player achieved it
     * @param t token to add
     */
    public void addSharedToken(Token t){
        sharedTokens.add(t);
    }

    /**
     * Returns player's token achieved
     * @return player's token achieved
     */
    public List<Token> getSharedTokens(){
        return sharedTokens;
    }
}