package Model;

import java.util.*;



public class Personal {
    private final ArrayList<Cell> pattern;
    private final int[] pCell={0,1,2,4,6,9,12};

    public Personal() {
        pattern = new ArrayList<Cell>();
    } //popoliamo in Game, in file pattern fissi per ogni carta

    public ArrayList<Cell> getPersonalGoal(){
        return this.pattern;
    }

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
