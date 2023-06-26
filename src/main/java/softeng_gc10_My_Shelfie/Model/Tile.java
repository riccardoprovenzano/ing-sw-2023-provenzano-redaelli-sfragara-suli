package softeng_gc10_My_Shelfie.Model;

import java.io.Serializable;

public class Tile implements Serializable {
    private final TileType type;
    private final String imagePath;
    private boolean isSettable;
    private Colors color;

    private boolean flag;

    /**
     * Set color, type and path image of the Tile
     * @param type type of the tile
     * @param imagePath image path
     */
    public Tile(TileType type,String imagePath){
        this.type = type;
        this.isSettable = true;
        this.flag = false;
        this.imagePath = imagePath;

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

    //TYPE
    public TileType getType() {
        return this.type;
    }
    //IMAGE
    public String getImage() {
        return this.imagePath;
    }
    //FLAG
    public void setTrueFlag(){
        this.flag = true;
    }
    public boolean getFlag(){
        return !this.flag;
    }
    //SETTABLE
    public boolean isSettable() {return this.isSettable;}
    public void setIsSettable(boolean settable){ this.isSettable = settable;}
    //COLOR
    public Colors getColor(){
        return color;
    }
}
