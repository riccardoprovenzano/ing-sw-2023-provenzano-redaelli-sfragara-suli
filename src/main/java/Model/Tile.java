package Model;

import java.io.Serializable;

public class Tile implements Serializable {
    private final TileType type;
    private final String image; //secondo noi, non necessario
    private boolean isSettable;

    private boolean flag;

    public Tile(TileType type, String image){
        this.type = type;
        this.image = image;
        this.isSettable = true;
        this.flag = false;
    }

    public void setTrueFlag(){
        this.flag = true;
    }

    public boolean getFlag(){
        return this.flag;
    }


    public TileType getType() {
        return this.type;
    }
    public String getImage() {
        return this.image;
    }
    public boolean isSettable() { return this.isSettable;}
    public void setIsSettable(boolean settable){ this.isSettable = settable;}

}
