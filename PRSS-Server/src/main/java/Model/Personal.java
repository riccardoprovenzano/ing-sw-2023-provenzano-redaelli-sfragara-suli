package Model;

import java.util.*;



public class Personal {
    private final ArrayList<Cell> pattern;
    private final int[] pCell={0,1,2,4,6,9,12};

    //They will be created from a file in early game
    public Personal() {
        pattern = new ArrayList<>();
    }

    public ArrayList<Cell> getPersonalGoal(){
        return this.pattern;
    }

    public int getPoints(int counter){
        return this.pCell[counter];
    }

    //checks if the player matched the personal goal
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

    public void add(Cell cell) {
        pattern.add(cell);
    }
}
