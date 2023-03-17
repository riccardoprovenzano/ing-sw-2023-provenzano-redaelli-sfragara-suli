package Model;
import java.io.*;

public class Board {
    private Tile[][] spaces;
    private final int dim = 9;
    BufferedReader reader;

    public Board(){
        spaces = new Tile[dim][dim];

        //placeholder per identificare una cella non utilizzabile
        Tile placeholder = new Tile(TileType.CAT, "", false);
        try{
            reader = new BufferedReader(new FileReader("PRSS-Server\\src\\main\\board_init.config"));
            String coords = reader.readLine();
            for(int i=0; i<coords.length(); i=i+6){
                if(coords.charAt(i) == '('){
                    char x = coords.charAt(i+1);
                    char y = coords.charAt(i+3);
                    spaces[Integer.parseInt(String.valueOf(x))][Integer.parseInt(String.valueOf(y))] = placeholder;
                }
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("file non trovato");
        } catch (IOException e) {
            System.err.println("errore I/O");
        }


    }
    public void refill() {

    };
    public Tile[] pop(int...coord) {
        Tile[] result;
        return null;
    };
    public Tile getTile(int x, int y) {
        return new Tile(spaces[x][y].getType(), spaces[x][y].getImage(), spaces[x][y].isSettable());
    };
    public boolean checkEmptiness() {
        return true;
    };
}
