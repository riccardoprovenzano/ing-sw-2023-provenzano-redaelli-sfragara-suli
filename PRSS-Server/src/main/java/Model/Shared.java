package Model;


public abstract class Shared {

    protected final int ROWS = 6;
    protected final int COLUMNS = 5;
    public abstract boolean checkPattern(Shelf check) throws IllegalArgumentException;
}

