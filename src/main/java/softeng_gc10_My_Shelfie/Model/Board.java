package softeng_gc10_My_Shelfie.Model;
import softeng_gc10_My_Shelfie.Listener.ClientListener;
import softeng_gc10_My_Shelfie.Model.CommonGoals.Coordinate;
import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;

import java.io.*;
import java.util.ArrayList;
import java.util.List;



public class Board implements Serializable {
    private final int dim = 9;
    private final Tile[][] spaces;
    private final Tile placeholder;
    private Bag bag;
    private Token endPoint;
    private final List<ClientListener> listeners;

    public Board(int numOfPlayers) {
        super();
        listeners = new ArrayList<>();
        spaces = new Tile[dim][dim];
        bag = null;
        endPoint = new Token(1,"endPoint","Elements/scoring tokens/end game.jpg");

        //placeholder to identify a non-usable cell
        placeholder = new TileSet(TileType.CAT, "");

        try(InputStream in =getClass().getResourceAsStream("/board_init.config")){

            assert in != null;
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));
            //coordinate reading that has to be eliminated based on number of players
            String coords = reader.readLine();
            String twoPlayers = reader.readLine();
            String threePlayers = reader.readLine();
            //general initialization
            initSpaces(coords);

            //initialize specific cells
            switch(numOfPlayers){
                case 2: initSpaces(twoPlayers);
                case 3: initSpaces(threePlayers);
                default: //all unchanged
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("File not found");
        } catch (IOException e) {
            System.err.println("I/O error");
        }

    }

    //BAG
    public void setBag(Bag bag){
        this.bag = bag;
    }


    //BOARD
    public String getImage() {
        return "Elements/boards/livingroom.png";
    }

    private void initSpaces(String coords){
        //coords contains to be set coordinates with placeholder
        for(int i=0; i<coords.length(); i=i+6){
            char x = coords.charAt(i+1);
            char y = coords.charAt(i+3);
            spaces[Integer.parseInt(String.valueOf(x))][Integer.parseInt(String.valueOf(y))] = placeholder;
        }
    }
    public void refill() {
        if(bag == null){
            System.err.println("Bag not found");
            return;
        }
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                if(bag.numberTile() <= 0){
                    System.out.println("The bag is empty");
                    return;
                }
                if(spaces[i][j] == null)
                    spaces[i][j] = bag.pickTile();
            }
        }
    }
    public void sendBoard() {
        for(ClientListener listener : listeners){
            listener.removeTiles(new BoardView(this));
        }
    }


    //PICK TILES
    public Tile[] pop(Coordinate coordinate, char direction, int num) {
        if(num <= 0 || num > 3){
            System.err.println("You can take maximum 3 tiles and minimum 1");
            throw new NullPointerException("You can take maximum 3 tiles and minimum 1");
            //return null;
        }

        //checks that the position is not null or invalid
        if(coordinate == null || coordinate.x() < 0 || coordinate.x() >= dim || coordinate.y() < 0 || coordinate.y() >= dim){
            System.err.println("Invalid coordinate");
            throw new NullPointerException("Invalid coordinate");
            //return null;
        }

        //checks that board's limits are not crossed
        int toCheck;
        switch (direction) {
            case 'N' -> toCheck = coordinate.x() - (num - 1);
            case 'S' -> toCheck = coordinate.x() + (num - 1);
            case 'W' -> toCheck = coordinate.y() - (num - 1);
            case 'E' -> toCheck = coordinate.y() + (num - 1);
            default -> {
                System.err.println("Direction not recognized");
                throw new NullPointerException("Direction not recognized");
                //return null;
            }
        }

        if(toCheck < 0 || toCheck >= dim){
            System.err.println("You are trying to access invalid spaces");
            throw new NullPointerException("You are trying to access invalid spaces");
            //return null;
        }

        Coordinate[] coordinates = new Coordinate[num];
        for(int i=0; i<num; i++){
            switch (direction) {
                case 'N' -> coordinates[i] = new Coordinate(coordinate.x() - i, coordinate.y());
                case 'S' -> coordinates[i] = new Coordinate(coordinate.x() + i, coordinate.y());
                case 'W' -> coordinates[i] = new Coordinate(coordinate.x(), coordinate.y() - i);
                case 'E' -> coordinates[i] = new Coordinate(coordinate.x(), coordinate.y() + i);
            }
        }

        Tile[] result = new Tile[num];
        for(int i=0; i<num; i++){
            if(spaces[coordinates[i].x()][coordinates[i].y()] == null || !spaces[coordinates[i].x()][coordinates[i].y()].isSettable()){
                System.err.println("You are trying to pick an empty space on board at: "+coordinates[i].x()+","+coordinates[i].y());
                throw new NullPointerException("You are trying to pick an empty space on board");
                //return null;
            }
            //checks that all tiles have at least one side open and add them to returned value
            if(atLeastOneSideEmpty(coordinates[i].x(),coordinates[i].y())){
                result[i] = new Tile(spaces[coordinates[i].x()][coordinates[i].y()].getType(), spaces[coordinates[i].x()][coordinates[i].y()].getImage());
            }
            else{
                System.err.println("You need a free space near the tile");
                throw new NullPointerException("You need a free space near the tile");
                //return null;
            }
        }

        //eliminate board's tiles
        for(int i=0; i<num; i++){
            spaces[coordinates[i].x()][coordinates[i].y()] = null;
        }
        if(checkEmptiness()){
            refill();
        }
        notifyListeners();
        return result;
    }
    public Tile getTile(int x, int y) {
        //returns a new tile to make the board immutable
        TileSet placeholder = new TileSet(TileType.CAT, null);
        if(spaces[x][y] != null){
            if(spaces[x][y].isSettable())
                return new Tile(spaces[x][y].getType(), spaces[x][y].getImage());
            else
                return placeholder;
        }
        return null;
    }
    private boolean isTopEmpty(int x, int y){
        return x - 1 < 0 || spaces[x - 1][y] == null || !spaces[x - 1][y].isSettable();
    }
    private boolean isBottomEmpty(int x, int y){
        return x + 1 >= dim || spaces[x + 1][y] == null || !spaces[x + 1][y].isSettable();
    }
    private boolean isLeftEmpty(int x, int y){
        return y - 1 < 0 || spaces[x][y - 1] == null || !spaces[x][y - 1].isSettable();
    }
    private boolean isRightEmpty(int x, int y){
        return y + 1 >= dim || spaces[x][y + 1] == null || !spaces[x][y + 1].isSettable();
    }
    private boolean atLeastOneSideEmpty(int x, int y){
        return isTopEmpty(x,y) || isBottomEmpty(x,y) || isLeftEmpty(x,y) || isRightEmpty(x,y);
    }
    private boolean atLeastOneSideOcc(int x, int y){
        return !isTopEmpty(x,y) || !isBottomEmpty(x,y) || !isLeftEmpty(x,y) || !isRightEmpty(x,y);
    }
    public boolean checkEmptiness() {
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                if(spaces[i][j] != null && spaces[i][j].isSettable()){
                    if(atLeastOneSideOcc(i,j))
                        return false;
                }
            }
        }
        return true;
    }

    //END POINT
    public Token getEndPoint() {
        return endPoint;
    }
    public Token takeEndPoint() {
        Token end = endPoint;
        this.endPoint = null;
        notifyListeners(); //notifico che il token è stato tolto dalla board
        return end;
    }

    //LISTENERS
    public void addListener(ClientListener listener){
        listeners.add(listener);
    }
    private void notifyListeners() {
        for(ClientListener listener : listeners){
            listener.removeTiles(new BoardView(this));
        }
    }
}
