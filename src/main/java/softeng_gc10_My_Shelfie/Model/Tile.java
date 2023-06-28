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
    /**
     * @return this tile type
     */
    public TileType getType() {
        return this.type;
    }
    //IMAGE

    /**
     * @return this image path
     */
    public String getImage() {
        return this.imagePath;
    }
    //FLAG

    /**
     * Sets "flag" to true
     */
    public void setTrueFlag(){
        this.flag = true;
    }

    /**
     * @return this inverted flag
     */
    public boolean getFlag(){
        return !this.flag;
    }
    //SETTABLE

    /**
     * @return isSettable
     */
    public boolean isSettable() {return this.isSettable;}

    /**
     * Sets isSettable to settable
     * @param settable boolean
     */
    public void setIsSettable(boolean settable){ this.isSettable = settable;}
    //COLOR

    /**
     * @return this color
     */
    public Colors getColor(){
        return color;
    }
}
