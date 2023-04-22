package Model;
import Listener.ClientListener;
import Model.CommonGoals.Coordinate;
import Model.ModelView.BoardView;

import java.io.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Board implements Serializable {
    private final List<ClientListener> listeners;
    private final int dim = 9;
    private final Tile[][] spaces;
    private final Tile placeholder;
    private Bag bag;
    private final Token endPoint;

    public Board(int numOfPlayers) throws RemoteException {
        super();
        listeners = new ArrayList<>();
        spaces = new Tile[dim][dim];
        bag = null;
        endPoint = new Token(1,"s1");

        //placeholder to identify a non-usable cell
        placeholder = new TileSet(TileType.CAT, "");
        try{
            String path = Objects.requireNonNull(getClass().getResource("/board_init.config")).getPath();
            BufferedReader reader = new BufferedReader(new FileReader(path));
            //coordinate reading that has to be eliminated based on number of players
            String coords = reader.readLine();
            String twoPlayers = reader.readLine();
            String treePlayers = reader.readLine();
            //general initialization
            initSpaces(coords);

            //initialize specific cells
            switch(numOfPlayers){
                case 2: initSpaces(twoPlayers);
                case 3: initSpaces(treePlayers);
                default: //all unchanged
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("File not found");
        } catch (IOException e) {
            System.err.println("I/O error");
        }

    }

    public void addListener(ClientListener listener){
        listeners.add(listener);
    }

    public void setBag(Bag bag){
        this.bag = bag;
    }
    private void initSpaces(String coords){
        //coords contains to be set coordinates with placeholder
        for(int i=0; i<coords.length(); i=i+6){
            char x = coords.charAt(i+1);
            char y = coords.charAt(i+3);
            spaces[Integer.parseInt(String.valueOf(x))][Integer.parseInt(String.valueOf(y))] = placeholder;
        }
    }
    public void refill() throws RemoteException {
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
        notifyListeners();
    }

    public Tile[] pop(Coordinate coordinate, char direction, int num) throws RemoteException {
        if(num <= 0 || num > 3){
            System.err.println("You can take maximum 3 tiles and minimum 1");
            return null;
        }
        //checks that the position is not null or invalid
        if(coordinate == null || coordinate.getX() < 0 || coordinate.getX() >= dim || coordinate.getY() < 0 || coordinate.getY() >= dim){
            System.err.println("Invalid coordinate");
            return null;
        }

        //checks that board's limits are not crossed
        int toCheck;
        switch (direction) {
            case 'N' -> toCheck = coordinate.getX() - (num - 1);
            case 'S' -> toCheck = coordinate.getX() + (num - 1);
            case 'W' -> toCheck = coordinate.getY() - (num - 1);
            case 'E' -> toCheck = coordinate.getY() + (num - 1);
            default -> {
                System.err.println("Direction not recognized");
                return null;
            }
        }

        if(toCheck < 0 || toCheck >= dim){
            System.err.println("You are trying to access invalid spaces");
            return null;
        }

        Coordinate[] coordinates = new Coordinate[num];
        for(int i=0; i<num; i++){
            switch (direction) {
                case 'N' -> coordinates[i] = new Coordinate(coordinate.getX() - i, coordinate.getY());
                case 'S' -> coordinates[i] = new Coordinate(coordinate.getX() + i, coordinate.getY());
                case 'W' -> coordinates[i] = new Coordinate(coordinate.getX(), coordinate.getY() - i);
                case 'E' -> coordinates[i] = new Coordinate(coordinate.getX(), coordinate.getY() + i);
            }
        }
        Tile[] result = new Tile[num];
        for(int i=0; i<num; i++){
            if(spaces[coordinates[i].getX()][coordinates[i].getY()] == null || !spaces[coordinates[i].getX()][coordinates[i].getY()].isSettable()){
               System.err.println("You are trying to pick an empty space on board at: "+coordinates[i].getX()+","+coordinates[i].getY());
               return null;
            }
            //checks that all tiles have at least one side open and add them to returned value
            if(atLeastOneSideEmpty(coordinates[i].getX(),coordinates[i].getY()))
                result[i] = new Tile(spaces[coordinates[i].getX()][coordinates[i].getY()].getType(), spaces[coordinates[i].getX()][coordinates[i].getY()].getImage());
            else{
                System.err.println("You need a free space near the tile");
                return null;
            }
        }

        //if there is only one tile, checks that it has at least one near tile
        if(num==1){
            if(!atLeastOneSideOcc(coordinate.getX(),coordinate.getY())){
                System.err.println("Isolated tile");
                return null;
            }
        }

        //eliminate board's tiles
        for(int i=0; i<num; i++){
            spaces[coordinates[i].getX()][coordinates[i].getY()] = null;
        }

        if(checkEmptiness())
            refill();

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
        if(x-1 >= 0 && spaces[x-1][y]!=null && spaces[x-1][y].isSettable())
            return false;
        return true;
    }

    private boolean isBottomEmpty(int x, int y){
        if(x+1 < dim && spaces[x+1][y]!=null && spaces[x+1][y].isSettable())
            return false;
        return true;
    }

    private boolean isLeftEmpty(int x, int y){
        if(y-1 >= 0 && spaces[x][y-1]!=null && spaces[x][y-1].isSettable())
            return false;
        return true;
    }

    private boolean atLeastOneSideEmpty(int x, int y){
        return isTopEmpty(x,y) || isBottomEmpty(x,y) || isLeftEmpty(x,y) || isRightEmpty(x,y);
    }

    private boolean atLeastOneSideOcc(int x, int y){
        return !isTopEmpty(x,y) || !isBottomEmpty(x,y) || !isLeftEmpty(x,y) || !isRightEmpty(x,y);
    }

    private boolean isRightEmpty(int x, int y){
        if(y+1 < dim && spaces[x][y+1]!=null && spaces[x][y+1].isSettable())
            return false;
        return true;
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
    //Used during test stage to remove all tiles
    public void removeAll(){
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                if(spaces[i][j] != null && spaces[i][j].isSettable())
                    spaces[i][j] = null;
            }
        }
    }

    public void printStatus(){
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                if(spaces[i][j]!= null && spaces[i][j].isSettable())
                    System.out.print(i+","+j+" "+spaces[i][j].getType()+"\t");
                else
                    System.out.print("         \t");
            }
            System.out.println("");
        }
    }

    public void sendBoard() throws RemoteException {
        for(ClientListener listener : listeners){
            listener.removeTiles(new BoardView(this));
        }
    }

    private void notifyListeners() throws RemoteException {
        for(ClientListener listener : listeners){
            listener.removeTiles(new BoardView(this));
        }
    }

    public Token getEndPoint() {
        return endPoint;
    }
}
