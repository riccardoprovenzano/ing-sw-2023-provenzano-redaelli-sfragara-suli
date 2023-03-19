package Model;

import java.util.*;

public abstract class Shared {
    private ArrayList<Integer> points;
    private List<Player> done;
    protected final int ROWS = 6;
    protected final int COLUMNS = 5;
    public abstract boolean checkPattern(Shelf check);
}

/*sono da creare le classi per gli obiettivi comuni (chiunque farà questa parte, penso sia molto carino
    cercare di mettere nella stessa classe gli obiettivi che si assomigliano) εїз
 */