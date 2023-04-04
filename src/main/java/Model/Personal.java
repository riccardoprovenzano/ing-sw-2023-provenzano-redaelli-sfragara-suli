package Model;

import java.util.*;
import java.io.*;
import java.lang.*;

public class Personal {
    private final HashMap<Coordinate,TileType> pattern;
    private final int[] PPOINTS={0,1,2,4,6,9,12};

    //They will be created from a file in early game
    public Personal(ArrayList<Integer> pIndex) throws IOException {
        this.pattern = new HashMap<Coordinate,TileType>();

        int numLines = 12;
        int randomIndex;
        do {
            randomIndex = (int) (Math.random() * numLines) + 1;
            }while(pIndex.contains(randomIndex));
        pIndex.add(randomIndex);
        String filename = "Personal_init";
        String line;
        int currentIndex = 1;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            while ((line = reader.readLine()) != null) {
                if (currentIndex == randomIndex) {
                    String[] cells = line.split(";");
                    for(String cell : cells){
                        String[] information = cell.split(",");
                        int x = Integer.parseInt(information[0]);
                        int y = Integer.parseInt(information[1]);
                        TileType type = TileType.valueOf(information[2]);

                        this.pattern.put(new Coordinate(x,y), type);
                    }
                }
                currentIndex++;
            }
            reader.close();
        } catch (IOException e) {
            System.err.println("Reading Error with " + filename + ": " + e.getMessage());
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
