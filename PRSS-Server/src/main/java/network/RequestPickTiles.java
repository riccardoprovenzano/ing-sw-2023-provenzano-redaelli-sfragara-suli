package network;

import Controller.Events;
import Model.Tile;

public class RequestPickTiles extends Message{
    private int[] picked;

    public RequestPickTiles(Events event, int[] picked){
        super(event);
        this.picked = picked;
    }

    public int[] getPicked(){
        return picked;
    }

}
