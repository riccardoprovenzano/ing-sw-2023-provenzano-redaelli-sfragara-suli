package Model;

import java.io.Serializable;

import static Model.TileType.CAT;

public class Tile implements Serializable {
    private final TileType type;
    private final String image; //secondo noi, non necessario
    private boolean isSettable;
    private Colors color;

    private boolean flag;

    public Tile(TileType type, String image){
        this.type = type;
        this.image = image;
        this.isSettable = true;
        this.flag = false;

        if(type.equals(TileType.CAT))
            color = Colors.GREEN;
        else if (type.equals(TileType.BOOK))
            color = Colors.WHITE;
        else if (type.equals(TileType.TOY))
            color = Colors.YELLOW;
        else if (type.equals(TileType.FRAME))
            color = Colors.BLUE;
        else if (type.equals(TileType.PRIZE))
            color = Colors.LIGHTBLUE;
        else if (type.equals(TileType.PLANT))
            color = Colors.PURPLE;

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
    public Colors getColor(){
        return color;
    }
}
