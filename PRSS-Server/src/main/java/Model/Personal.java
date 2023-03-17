package Model;

import java.util.*;

//discutere su Personal come sottoclasse di Goal
//come generare le 12 carte obiettivo personale

public class Personal extends Goal {
    private final ArrayList<Cell> pattern;
    private final int[] pCell={0,1,2,4,6,9,12};

    public Personal() {
        pattern = new ArrayList<Cell>();
    }

    public ArrayList<Cell> getPersonalGoal(){
        return this.pattern;
    }

    public boolean checkPattern(Shelf check){}

    public int getPoints(int counter){
        return this.pCell[counter];
    }
    public int matchingTile(Shelf check){
        int countMatching = 0;
        for(Cell cell: pattern)
        {
            int x= cell.getX();
            int y= cell.getY();
            if(cell.getTileType().equals(check.getTile(x,y).getType()))
                countMatching++;
        }
        return getPoints(countMatching);
    }
}
