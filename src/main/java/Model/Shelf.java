package Model;

import Listener.ClientListener;
import Model.ModelView.ShelfView;

import javax.naming.InsufficientResourcesException;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.*;


public class Shelf implements Serializable {

    public final int COLUMNS = 5;
    public final int ROWS = 6;
    private final Tile[][] grill;
    private Token endPoint;
    private final List<Token> sharedTokens;
    private int countNearBy;
    private final ArrayList<ClientListener> listeners;

    public Shelf() {
        listeners = new ArrayList<>();
        grill = new Tile[ROWS][COLUMNS];

        sharedTokens = new ArrayList<>();

        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLUMNS-1; j++){
                grill[i][j] = new Tile(TileType.PLANT,"");
            }
        }
    }

    //SHELF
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
    public int getFirstFree(int column) {
        for (int i = 0; i < ROWS; i++) {
            if (this.getTile(i, column) != null)
                return i - 1;
        }
        return 5;
    }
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
    public void insert(int columnIndex, int [] orderTile, Tile[] popTiles) throws RemoteException, InsufficientResourcesException {
        Tile [] chosenTile = new Tile[popTiles.length];
        int index = 0;
        if(columnIndex < 0 || columnIndex > COLUMNS-1){
            throw new ArrayIndexOutOfBoundsException();
        }
        for(int i=0; i< orderTile.length; i++){
            if(orderTile[i] > popTiles.length){
                throw new ArrayIndexOutOfBoundsException();
            }

            for(int j=0;j < orderTile.length;j++){
                if(orderTile[j] == i+1){
                    index = j;
                    break;
                }
            }
            chosenTile[index] = popTiles[i];
            //chosenTile[orderTile[i]-1] = popTiles[i];
        }
        if (this.getTile(chosenTile.length - 1, columnIndex) != null)
            throw new InsufficientResourcesException();
        else {
            int i = this.getFirstFree(columnIndex);

            for (int j = 0; j < chosenTile.length; j++) {
                this.grill[i - j][columnIndex] = chosenTile[j];
            }
        }
        notifyListeners();
    }

    //ADJACENT TILES
    private void countAdjacent(Tile[][] checkAdj, int i, int j, TileType type) {

        //NORTH DIRECTION
        if (i != 0 && checkAdj[i - 1][j] != null) {
            if (!checkAdj[i - 1][j].getFlag() && checkAdj[i - 1][j].getType() == type) {
                countNearBy++;
                checkAdj[i - 1][j].setTrueFlag();
                countAdjacent(checkAdj, i - 1, j, type);
            }
        }
        //SOUTH DIRECTION
        if (i != ROWS - 1 && checkAdj[i + 1][j] != null) {
            if (!checkAdj[i + 1][j].getFlag() && checkAdj[i + 1][j].getType() == type) {
                countNearBy++;
                checkAdj[i + 1][j].setTrueFlag();
                countAdjacent(checkAdj, i + 1, j, type);
            }
        }
        //WEST DIRECTION
        if (j != 0 && checkAdj[i][j - 1] != null) {
            if (!checkAdj[i][j - 1].getFlag() && checkAdj[i][j - 1].getType() == type) {
                countNearBy++;
                checkAdj[i][j - 1].setTrueFlag();
                countAdjacent(checkAdj, i, j - 1, type);
            }
        }
        //EAST DIRECTION
        if (j != COLUMNS - 1 && checkAdj[i][j + 1] != null) {
            if (!checkAdj[i][j + 1].getFlag() && checkAdj[i][j + 1].getType() == type) {
                countNearBy++;
                checkAdj[i][j + 1].setTrueFlag();
                countAdjacent(checkAdj, i, j + 1, type);
            }
        }
    }
    public int assignPoints() {
        int totPoints = 0;
        TileType checkType;
        countNearBy = 0;
        for (int k = ROWS - 1; k >= 0; k--) {
            for (int n = 0; n < COLUMNS; n++) {
                if (grill[k][n] != null && !grill[k][n].getFlag()) {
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

    //END POINT
    public void setEndPoint(Token endPoint) throws InsufficientResourcesException, RemoteException {
        this.endPoint = endPoint;
        notifyListeners();
    }
    public Token getEndPoint() {
        return endPoint;
    }

    //SHARED TOKENS
    public void setSharedTokens(Token sharedToken) {
        sharedTokens.add(sharedToken);
    }
    public List<Token> getSharedTokens() {
        return sharedTokens;
    }

    //LISTENERS
    public void addListener (ClientListener listener){
        listeners.add(listener);
    }
    private void notifyListeners() throws RemoteException, InsufficientResourcesException {
        for(ClientListener listener : listeners){
            listener.insertInShelf(new ShelfView(this));
        }
    }
}