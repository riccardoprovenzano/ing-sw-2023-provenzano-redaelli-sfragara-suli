package network;

import Controller.Events;
import Model.Tile;

public class RequestPickTiles extends Message{
    private Tile[] picked;

    public RequestPickTiles(Events event, Tile[] picked){
        super(event);
        this.picked = picked;
    }

    public Tile[] getPicked(){
        return picked;
    }

}
