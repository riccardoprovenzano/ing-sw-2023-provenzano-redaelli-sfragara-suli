package Model;

public class Group extends Shared{
    private int rows, columns;
    public Group(int rows, int columns){
        this.rows = rows;
        this.columns = columns;
    }
    public boolean checkPattern(Shelf check) {
        return true;
    }

}
