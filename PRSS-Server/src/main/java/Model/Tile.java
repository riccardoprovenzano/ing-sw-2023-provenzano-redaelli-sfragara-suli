package Model;

public class Tile {
    private TileType type;
    private String image; //secondo noi, non necessario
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


    public void setTile(TileType type, String image)
    {
        this.type=type;
        this.image=image;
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
