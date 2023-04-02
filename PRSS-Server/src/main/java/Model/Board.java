package Model;
import java.io.*;
import java.util.Arrays;
import java.util.Objects;

public class Board {
    private final int dim = 9;
    private final Tile[][] spaces;
    private final Tile placeholder;
    private Bag bag;

    public Board(int numOfPlayers){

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
                    spaces[i][j] = bag.pickTiles();
            }
        }
    }

    public Tile[] pop(int...coord) {
        //controllo che le posizioni non siano più di 3 o un numero dispari
        if(coord.length == 0 || coord.length > 6 || coord.length % 2 != 0){
            System.err.println("Wrong number of arguments");
            return null;
        }
        //controllo che le posizioni non siano nulle o invalide
        for(int i=0; i<coord.length; i=i+2){
            //dovrò lanciare varie eccezioni
            if(coord[i] < 0 || coord[i] >= dim || coord[i+1] < 0 || coord[i+1] >= dim){
                System.err.println("Invalid coordinates");
                return null;
            }
            if(spaces[coord[i]][coord[i+1]] == null || !spaces[coord[i]][coord[i+1]].isSettable()){
                System.err.println("You are trying to pick an empty space on board at: "+coord[i]+","+coord[i+1]);
                return null;
            }
        }

        //controllo che le tessere siano adiacenti

        //se ho più di una tessera controllo che siano adiacenti
        if(coord.length > 2){
            int[] x = new int[coord.length/2];
            int[] y = new int[coord.length/2];
            boolean xChanged = false;
            boolean yChanged = false;
            for(int i=0; i<coord.length; i=i+2){
                x[i/2] = coord[i];
                y[i/2] = coord[i+1];
            }

            //ordino le coordinate
            x = Arrays.stream(x).sorted().toArray();
            y = Arrays.stream(y).sorted().toArray();

            for(int i=0; i<coord.length/2 -1; i++){
                //se la distanza è 1 allora mi segno che sto cambiando la coordinata
                if(x[i] - x[i+1] == -1)
                    xChanged = true;
                else if(x[i] - x[i+1] != 0){
                    System.err.println("Not consecutive positions");
                    return null;
                }

                if(y[i] - y[i+1] == -1)
                    yChanged = true;
                else if(y[i] - y[i+1] != 0){
                    System.err.println("Not consecutive positions");
                    return null;
                }
            }

            if(xChanged && yChanged){
                System.err.println("Not consecutive positions");
                return null;
            }
        }
        else{
            //se ho solo una tessera controllo che abbia almeno una tessera vicina
            if(!atLeastOneSideOcc(coord[0],coord[1])){
                System.err.println("Isolated tile");
                return null;
            }
        }

        //controllo che tutte le tessere abbiano almeno un lato libero e le aggiungo al valore ritornato
        Tile[] result = new Tile[coord.length/2];
        for(int i=0; i<coord.length; i=i+2){
            if(atLeastOneSideEmpty(coord[i],coord[i+1]))
                result[i/2] = new Tile(spaces[coord[i]][coord[i+1]].getType(), spaces[coord[i]][coord[i+1]].getImage());
            else{
                System.err.println("You need a free space near the tile");
                return null;
            }

        }

        //elimino le tessere dalla board
        for(int i=0; i<coord.length; i=i+2){
            spaces[coord[i]][coord[i+1]] = null;
        }

        if(checkEmptiness())
            refill();
        return result;
    }
    public Tile getTile(int x, int y) {
        // ritorno una nuova tessera per rendere la tessera sulla board immutabile
        if(spaces[x][y] != null)
            return new Tile(spaces[x][y].getType(), spaces[x][y].getImage());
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
}
