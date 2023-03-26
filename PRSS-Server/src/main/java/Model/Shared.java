package Model;

import java.util.*;

public abstract class Shared {
    private ArrayList<Integer> points;
    private List<Player> done;
    protected final int ROWS = 6;
    protected final int COLUMNS = 5;
    public abstract boolean checkPattern(Shelf check) throws IllegalArgumentException;
}

