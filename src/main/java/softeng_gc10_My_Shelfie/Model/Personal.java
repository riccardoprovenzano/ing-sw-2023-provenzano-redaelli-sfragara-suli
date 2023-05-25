package softeng_gc10_My_Shelfie.Model;

import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;

import java.util.*;
import java.io.*;
import java.lang.*;

public class Personal implements Serializable {

    private final HashMap<Coordinate, TileType> pattern;
    private final int[] PPOINTS = {0, 1, 2, 4, 6, 9, 12};
    private String frontImage;

    public Personal(int randomIndex) {
        this.pattern = new HashMap<>();


        String line;
        int currentIndex = 0;

        try (InputStream in = getClass().getResourceAsStream("/Personal_init.config")){
            assert in != null;
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            line = reader.readLine();
            while(currentIndex != randomIndex){
                line = reader.readLine();
                currentIndex++;
            }

            String[] cells = line.split(";");
            frontImage = "Elements/personal goal cards/Personal_Goals"+ cells[0] +".png";
            cells = Arrays.copyOfRange(cells, 1, cells.length);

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
    //PATTERN
    public String getFrontImage() {
        return frontImage;
    }
    public String getBackImage() {
        return "Elements/personal goal cards/back.jpg";
    }
    public HashMap<Coordinate, TileType> getPattern(){
        return this.pattern;
    }

    //POINTS
    public int getPoints(int counter){
        return this.PPOINTS[counter];
    }
    //CHECK PATTERN
    public int matchingTile(Shelf check){
        int countMatching = 0;
        for (Map.Entry<Coordinate, TileType> cell : pattern.entrySet()) {

            Coordinate coordinate = cell.getKey();
            TileType type = cell.getValue();
            int x = coordinate.x();
            int y = coordinate.y();

            if(check.getTile(x,y) != null && type.equals(check.getTile(x,y).getType())){
                countMatching++;
            }
        }
        return getPoints(countMatching);
    }

}