package Network.Messages;

import Controller.Events;
import Model.Tile;

public class InsertionRequest extends Message{
    private int column;
    private Tile[] sortedTiles;

    public InsertionRequest(Events event, int column, Tile[] sortedTiles){
        super(event);
        this.column = column;
        this.sortedTiles = sortedTiles;
    }

    public int getColumn(){
        return column;
    }

    public Tile[] getSortedTiles(){
        return sortedTiles;
    }
}
