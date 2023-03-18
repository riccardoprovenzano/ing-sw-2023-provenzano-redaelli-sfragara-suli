package Model;
import java.io.*;

public class Board {
    private Tile[][] spaces;
    private Tile placeholder;
    private final int dim = 9;
    BufferedReader reader;

    public Board(int numOfPlayers){
        spaces = new Tile[dim][dim];

        //placeholder per identificare una cella non utilizzabile
        placeholder = new TileSet(TileType.CAT, "");
        try{
            reader = new BufferedReader(new FileReader("PRSS-Server\\src\\main\\board_init.config"));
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

    private void initSpaces(String coords){
        //coords contiene le coordinare da settare con il placeholder
        for(int i=0; i<coords.length(); i=i+6){
            char x = coords.charAt(i+1);
            char y = coords.charAt(i+3);
            spaces[Integer.parseInt(String.valueOf(x))][Integer.parseInt(String.valueOf(y))] = placeholder;
        }
    }
    public void refill() {

    };

    //per il momento gli argomenti coord devono essere inseriti in ordine
    public Tile[] pop(int...coord) {
        //controllo che le posizioni non siano nulle, invalide o più di 3
        if(coord.length == 0 || coord.length > 6){
            System.err.println("Wrong number of arguments");
            return null;
        }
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

        /*controllo che le tessere siano adiacenti
          idea da implementare: controllo quale coordinata rimane invariata e guardo se il set dell'altra coordinata contiene numeri consecutivi
          per ora controllo se la differenza di coordinate è massimo di 1. Se cambiano entrambe ritorno null
        */
        int x = coord[0];
        int y = coord[1];
        boolean xChanged = false;
        boolean yChanged = false;
        for(int i=2; i<coord.length; i=i+2){
            if(coord[i]-x == 1 || coord[i]-x == -1){
                xChanged = true;
                x = coord[i];
            }
            //se la differenza non è tra -1 e 1 vuol dire che non sono vicine
            else if(coord[i]-x != 0){
                System.err.println("Not consecutive positions");
                return null;
            }


            if(coord[i+1]-y == 1 || coord[i+1]-y == -1){
                yChanged = true;
                y = coord[i+1];
            }
            else if(coord[i+1] != 0)
                return null;
        }
        if(xChanged && yChanged){
            System.err.println("Not consecutive positions");
            return null;
        }


        //controllo che tutte le tessere abbiano almeno un lato libero
        Tile[] result = new Tile[coord.length/2];
        for(int i=0; i<coord.length; i=i+2){
            if(atLeastOneSide(coord[i],coord[i+1]))
                result[i/2] = new Tile(spaces[coord[i]][coord[i+1]].getType(), spaces[coord[i]][coord[i+1]].getImage());
            else
                return null;
        }

        //elimino le tessere dalla board
        for(int i=0; i<coord.length; i=i+2){
            spaces[coord[i]][coord[i+1]] = null;
        }
        return result;
    };
    public Tile getTile(int x, int y) {
        // ritorno una nuova tessera per rendere la tessera sulla board immutabile
        if(spaces[x][y] != null)
            return new Tile(spaces[x][y].getType(), spaces[x][y].getImage());
        return null;
    };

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

    private boolean atLeastOneSide(int x, int y){
        return isTopEmpty(x,y) || isBottomEmpty(x,y) || isLeftEmpty(x,y) || isRightEmpty(x,y);
    }

    private boolean isRightEmpty(int x, int y){
        if(y+1 < dim && spaces[x][y+1]!=null && spaces[x][y+1].isSettable())
            return false;
        return true;
    }
    public boolean checkEmptiness() {
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                if(spaces[i][j] != null && spaces[i][j].isSettable())
                {
                    if(!isLeftEmpty(i,j))
                        return false;
                    if(!isRightEmpty(i,j))
                        return false;
                    if(!isTopEmpty(i,j))
                        return false;
                    if(!isBottomEmpty(i,j))
                        return false;
                }
            }
        }
        return true;
    };

    public void printStatus(){
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                if(spaces[i][j]!= null)
                    System.out.print(i+","+j+" "+spaces[i][j].isSettable()+";  ");
            }
            System.out.println("");
        }
    }
}
