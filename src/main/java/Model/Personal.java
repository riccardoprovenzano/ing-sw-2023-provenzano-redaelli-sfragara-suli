/*
package Model;

import java.util.*;
import java.io.*;

public class Personal {
    private final HashMap<Coordinate,TileType> pattern;
    private final int[] PPOINTS={0,1,2,4,6,9,12};

    //They will be created from a file in early game
    public Personal(ArrayList<Integer> pIndex) {

        Random rand = new Random();
        int lineIndex;

        do{
            lineIndex = rand.nextInt(12) - 1;
            }while(!pIndex.contains(lineIndex));

        try {
                BufferedReader reader = new BufferedReader(new FileReader("Personal_init"));
                String line = reader.readLine();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public HashMap<Coordinate, TileType> getPersonalGoal(){
        return this.pattern;
    }

    public int getPoints(int counter){
        return this.PPOINTS[counter];
    }

    //checks if the player matched the personal goal
    public int matchingTile(Shelf check){
        int countMatching = 0;
        for (Map.Entry<Coordinate, TileType> cell : pattern.entrySet()) {
            Coordinate coord = cell.getKey();
            TileType type = cell.getValue();
            int x = coord.getX();
            int y = coord.getY();
            if(type.equals(check.getTile(x,y).getType()))
                countMatching++;
        }
        return getPoints(countMatching);
    }

}
*/