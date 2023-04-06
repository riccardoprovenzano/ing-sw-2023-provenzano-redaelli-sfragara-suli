package Model;
import Listener.BoardListener;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Board {
    private List<BoardListener> listeners;
    private final int dim = 9;
    private final Tile[][] spaces;
    private final Tile placeholder;
    private Bag bag;
    private Token endPoint;

    public Board(int numOfPlayers){
        listeners = new ArrayList<>();
        spaces = new Tile[dim][dim];
        bag = null;

        //placeholder per identificare una cella non utilizzabile
        placeholder = new TileSet(TileType.CAT, "");
        try{
            String path = Objects.requireNonNull(getClass().getResource("/board_init.config")).getPath();
            BufferedReader reader = new BufferedReader(new FileReader(path));
            //lettura coordinate da eliminare in base al numero di giocatori
            String coords = reader.readLine();
            String twoPlayers = reader.readLine();
            String treePlayers = reader.readLine();
            //inizializzazione generale
            initSpaces(coords);

            //inizializzo le caselle specifiche
            switch(numOfPlayers){
                case 2: initSpaces(twoPlayers);
                case 3: initSpaces(treePlayers);
                default: //tutto invariato
            }
        }
        catch (FileNotFoundException e) {
            System.err.println("file non trovato");
        } catch (IOException e) {
            System.err.println("errore I/O");
        }

    }

    public void addListener(BoardListener boardListener){
        listeners.add(boardListener);
    }

    public void setBag(Bag bag){
        this.bag = bag;
    }
    private void initSpaces(String coords){
        //coords contiene le coordinare da settare con il placeholder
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
        notifyListeners();
    }

    public Tile[] pop(Coordinate coord, char direction, int num) {
        if(num <= 0 || num > 3){
            System.err.println("You can take maximum 3 tiles and minimum 1");
            return null;
        }
        //controllo che la posizione non sia nulla o invalida
        if(coord == null || coord.getX() < 0 || coord.getX() >= dim || coord.getY() < 0 || coord.getY() >= dim){
            System.err.println("Invalid coordinate");
            return null;
        }

        //controllo che non supero i limiti della board
        int toCheck;
        switch (direction) {
            case 'N' -> toCheck = coord.getX() - (num - 1);
            case 'S' -> toCheck = coord.getX() + (num - 1);
            case 'W' -> toCheck = coord.getY() - (num - 1);
            case 'E' -> toCheck = coord.getY() + (num - 1);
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
                case 'N' -> coordinates[i] = new Coordinate(coord.getX() - i, coord.getY());
                case 'S' -> coordinates[i] = new Coordinate(coord.getX() + i, coord.getY());
                case 'W' -> coordinates[i] = new Coordinate(coord.getX(), coord.getY() - i);
                case 'E' -> coordinates[i] = new Coordinate(coord.getX(), coord.getY() + i);
            }
        }
        Tile[] result = new Tile[num];
        for(int i=0; i<num; i++){
            if(spaces[coordinates[i].getX()][coordinates[i].getY()] == null || !spaces[coordinates[i].getX()][coordinates[i].getY()].isSettable()){
               System.err.println("You are trying to pick an empty space on board at: "+coordinates[i].getX()+","+coordinates[i].getY());
               return null;
            }
            //controllo che tutte le tessere abbiano almeno un lato libero e le aggiungo al valore ritornato
            if(atLeastOneSideEmpty(coordinates[i].getX(),coordinates[i].getY()))
                result[i] = new Tile(spaces[coordinates[i].getX()][coordinates[i].getY()].getType(), spaces[coordinates[i].getX()][coordinates[i].getY()].getImage());
            else{
                System.err.println("You need a free space near the tile");
                return null;
            }
        }

        //se ho una sola tessera controllo che abbia almeno una tessera vicina
        if(num==1){
            if(!atLeastOneSideOcc(coord.getX(),coord.getY())){
                System.err.println("Isolated tile");
                return null;
            }
        }

        //elimino le tessere dalla board
        for(int i=0; i<num; i++){
            spaces[coordinates[i].getX()][coordinates[i].getY()] = null;
        }

        if(checkEmptiness())
            refill();

        notifyListeners();
        return result;
    }
    public Tile getTile(int x, int y) {
        // ritorno una nuova tessera per rendere la tessera sulla board immutabile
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
    //lo uso in fase di test per rimuovere tutte le tessere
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

    private void notifyListeners(){
        for(BoardListener listener : listeners){
            listener.removeTiles(new BoardView(this));
        }
    }
}
