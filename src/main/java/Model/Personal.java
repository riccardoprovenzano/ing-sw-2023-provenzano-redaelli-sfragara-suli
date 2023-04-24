package Model;

import Model.CommonGoals.Coordinate;

import java.util.*;
import java.io.*;
import java.lang.*;

public class Personal implements Serializable {

    private final HashMap<Coordinate, TileType> pattern;
    private final int[] PPOINTS = {0, 1, 2, 4, 6, 9, 12};

    public Personal(int randomIndex) {

        this.pattern = new HashMap<>();

        String path = Objects.requireNonNull(getClass().getResource("/Personal_init.config")).getPath();
        String line;
        int currentIndex = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(path));
            line = reader.readLine();
            while(currentIndex != randomIndex){
                line = reader.readLine();
                currentIndex++;
            }

            String[] cells = line.split(";");

            for (String cell : cells) {
                String[] information = cell.split(",");
                int x = Integer.parseInt(information[0]);
                int y = Integer.parseInt(information[1]);
                TileType type = TileType.valueOf(information[2]);

                this.pattern.put(new Coordinate(x, y), type);
            }
            reader.close();
        }
         catch (IOException e) {
            System.err.println("Reading Error: " + e.getMessage());
         }
    }

    public HashMap<Coordinate, TileType> getPattern(){
        return this.pattern;
    }

    public void printPattern(){
        String[][] pGoal= new String[6][5];

        System.out.println("This is your personal Goal:\n");
         for(Coordinate coord : this.pattern.keySet()){
             pGoal[coord.getX()][coord.getY()] = pattern.get(coord).toString();
         }

        for(int i=0;i<6;i++){
            for(int j=0;j<5;j++){
                if(pGoal[i][j]!=null)
                    System.out.print("(" + i + "," + j +") \u001B[4m" + pGoal[i][j]+ "\u001B[0m  ");
                else
                    System.out.print("         ");
            }
            System.out.println("");
        }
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
            if(check.getTile(x,y) != null && type.equals(check.getTile(x,y).getType())){
                countMatching++;
            }
        }
        return getPoints(countMatching);
    }

}
