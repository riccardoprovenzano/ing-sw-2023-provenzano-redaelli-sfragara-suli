package View;

import Model.*;
import Model.CommonGoals.Coordinate;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Network.ClientController;
import Network.ClientState;
import Network.FullGameException;

import javax.naming.InsufficientResourcesException;
import java.io.IOException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Scanner;

public class TextualUI extends View{
    ClientController client;
    Scanner in;
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    public TextualUI(ClientController client){
        this.client = client;
        in = new Scanner(System.in);
    }
    public void InitialMenu(){
        System.out.println(" __  __          _____  _            _   __  _       \n" +
                "|  \\/  |        / ____|| |          | | / _|(_)      \n" +
                "| \\  / | _   _ | (___  | |__    ___ | || |_  _   ___ \n" +
                "| |\\/| || | | | \\___ \\ | '_ \\  / _ \\| ||  _|| | / _ \\\n" +
                "| |  | || |_| | ____) || | | ||  __/| || |  | ||  __/\n" +
                "|_|  |_| \\__, ||_____/ |_| |_| \\___||_||_|  |_| \\___|\n" +
                "          __/ |                                      \n" +
                "         |___/                                       \n");
        System.out.println("_______________________________________________________________________");
        System.out.println("List of Commands: ");
        System.out.println("-j: join or create game ");
    }

    public void GameMenu(){
        System.out.println("List of Commands:");
        System.out.println("-p [x,y,direction,num_of_tiles]: pick tiles");
        System.out.println("-i [tiles order][column]: insert in shelf");
        System.out.println("-b: Show board");
        System.out.println("-c: Show common goals and their description");
        System.out.println("-g: Show personal goal");
        System.out.println("-m: Show current points");
        System.out.println("-n: Show common goals done");
        System.out.println("-s: Show shelf");
        System.out.println("-h: Show list of commands");
    }

    public void run() throws RemoteException {
        boolean connected = false;
        boolean isServerReady = true;
        InitialMenu();
        String s;
        do{
            do{
                s = in.nextLine();
            }while(!s.equals("-j"));
            try{
                connected = client.sendJoinRequest();
                if(!connected && isServerReady)
                    System.out.println("Waiting for creation of the game...\n" +
                            "Retry later.");
            }
            catch (NotBoundException e){
                System.err.println("Server not found");
                isServerReady = false;
            }
            catch (FullGameException e){
                System.err.println(e.getMsg());
                System.out.println("Come back for the next game");
            }

        }while(!connected);


        System.out.println("Insert nickname: ");
        s = in.nextLine();
        try {
            while(!client.setNickname(s)){
              System.out.println("Nickname already used");
              System.out.println("Insert nickname: ");
              s = in.nextLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if(client.iAmFirst())
        {
            System.out.println("You're the first player. \n" +
                                "Please enter the n° of players");
            s = in.nextLine();
            client.setupMatch(Integer.parseInt(s));
        }
        GameMenu();


        while(true){
            s = in.nextLine();
            try {
                switch (s.substring(0, 2)) {
                    case "-p":
                        if (!client.getState().equals(ClientState.READY)) {
                            printUnavailableService();
                            break;
                        } else if (!client.isMyTurn()) {
                            System.out.println("Is not your turn");
                            break;
                        }

                        try {
                            int x = Integer.parseInt(String.valueOf(s.charAt(4)));
                            int y = Integer.parseInt(String.valueOf(s.charAt(6)));
                            char direction = s.charAt(8);
                            int num = Integer.parseInt(String.valueOf(s.charAt(10)));
                            try {
                                client.pickTiles(x, y, direction, num);
                                client.setState(ClientState.POP);
                            } catch (NullPointerException e) {
                                System.out.println("Error in the choice of tiles.");
                            } catch (InsufficientResourcesException e) {
                                System.out.println("Please pick less tiles, you don't have enough space in your shelf.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Error in the format or in the values.");
                        } catch (StringIndexOutOfBoundsException e) {
                            System.out.println("Error in the format.");
                        }
                        break;
                    case "-i":
                        if (!client.getState().equals(ClientState.POP)) {
                            printUnavailableService();
                            break;
                        } else if (!client.isMyTurn()) {
                            System.out.println("Is not your turn");
                            break;
                        }
                        try {
                            String indexes = s.substring(s.indexOf("[") + 1, s.indexOf("]"));
                            int column = Integer.parseInt(String.valueOf(s.charAt(s.indexOf("]") + 2)));

                            String[] listOfStringIndex = indexes.split(",");
                            int[] listOfIndex = new int[listOfStringIndex.length];
                            for (int i = 0; i < listOfIndex.length; i++) {
                                listOfIndex[i] = Integer.parseInt(listOfStringIndex[i]);
                            }
                            try {
                                if (!client.selectedOrder(column, listOfIndex)) {
                                    System.out.println("Invalid selected tiles");
                                    break;
                                }
                            } catch (InsufficientResourcesException e) {
                                System.out.println("Insufficient spaces in the selected column.");
                                //throw new RuntimeException(e);
                                break;
                            } catch (ArrayIndexOutOfBoundsException e) {
                                System.out.println("Error in the values.");
                                break;
                            }
                            client.endTurn();
                            client.setState(ClientState.READY);
                        } catch (NumberFormatException e) {
                            System.out.println("Error in the format.");
                        } catch (StringIndexOutOfBoundsException e) {
                            System.out.println("Error in the format.");
                        }
                        break;
                    case "-b":
                        showBoard();
                        break;
                    case "-c":
                        showSharedGoals();
                        break;
                    case "-g":
                        showPersonalGoal();
                        break;
                    case "-h":
                        GameMenu();
                        break;
                    case "-m":
                        showCurrentPoints();
                        break;
                    case "-n":
                        showGoalsDone();
                        break;
                    case "-s":
                        showShelf(client.getShelf());
                        break;
                    default:
                        System.out.println("Command not found");
                }
            }catch (StringIndexOutOfBoundsException e){
                System.out.println(" ");
            }
        }

    }

    private void showGoalsDone() {
        ArrayList<Token> achievement = client.getGoalsDone();
        System.out.println("Your goals done are: ");
        for(int i = 0; i < achievement.size(); i++){
            System.out.println("- "+ achievement.get(i).getTokenType() + " : with "+achievement.get(i).getPoint() +" points");
        }

    }

    private void showCurrentPoints() {
        System.out.println("Your current points are: " + client.getCurrentPoints());
    }


    private void printUnavailableService(){
        System.out.println("Unavailable Service");
    }

    @Override
    public void removeTiles(BoardView boardView) {
        client.setBoard(boardView);
        showBoard();
    }

    private void showBoard(){
        String leftAlignFormat = "%-20s";
        if(client.getBoard() == null)
            return;
        Tile[][] spaces = client.getBoard().getMatrix();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(spaces[i][j]!= null && spaces[i][j].isSettable())
                    System.out.format(leftAlignFormat, getCodeColoredTile(spaces[i][j].getColor()) + i+","+j+" "+spaces[i][j].getType()+ ANSI_RESET);
                else
                    System.out.format("%-10s ","");
            }
            System.out.printf("\n");
        }
    }

    public void showSelectedTiles(Tile[] tiles){
        System.out.println("Here you have your tiles picked: ");
        for(Tile tile : tiles){
            System.out.print(tile.getType()+"\t");
        }
        System.out.println();
    }

    @Override
    public void showShelf(ShelfView shelfView) {
        if(shelfView == null){
            System.out.println("Shelf not received");
            return;
        }
        System.out.println("This is your personal Goal:\n");
        System.out.println("_________________________________________\n" +
        "_________________________________________");
        //prints the pattern in a shelf

        for(int i=0;i<6;i++){
            System.out.print("|");
            for(int j=0;j<5;j++){
                if(shelfView.getGrill()[i][j]!=null){
                    if(shelfView.getGrill()[i][j].getType().toString().length() == 5)
                        System.out.print(getCodeColoredTile(shelfView.getGrill()[i][j].getColor()) +"\u001B[4m " + shelfView.getGrill()[i][j].getType()+ " \u001B[0m|");
                    if(shelfView.getGrill()[i][j].getType().toString().length() == 4)
                        System.out.print(getCodeColoredTile(shelfView.getGrill()[i][j].getColor()) +"\u001B[4m " + shelfView.getGrill()[i][j].getType()+ "  \u001B[0m|");
                    if(shelfView.getGrill()[i][j].getType().toString().length() == 3)
                        System.out.print(getCodeColoredTile(shelfView.getGrill()[i][j].getColor()) +"\u001B[4m  " + shelfView.getGrill()[i][j].getType()+ "  \u001B[0m|");
                }
                else
                    System.out.print("\u001B[4m       \u001B[0m|");
            }
            System.out.println("");
        }
        System.out.println("_________________________________________\n" +
                        "_________________________________________");

    }

    @Override
    public void visualizeTurn(GameView gameView) {
        System.out.println("Now is "+gameView.getPlayerInTurn()+" turn");
    }
    public void showPoints(int points){
        System.out.println("Your current points are: " + points);
    }


    public void showAllTokens(ArrayList<Token> tokens){
        for(int i = 0; i < tokens.size(); i++){
            System.out.println("Achieved: "+ tokens.get(i).getTokenType() + " - "+tokens.get(i).getPoint()+" points"); //modificare getTokenType (e gli shared) per mettergli il nome dello shared
        }
    }

    public void lostToken(Token newToken){
        System.out.println("Another player made this common goal: " + newToken.getTokenType());
    }

    @Override
    public void showPersonalGoal() {
        Tile[][] grill = new Tile[6][5];

        System.out.println("This is your personal Goal:\n");
        for(Coordinate coord : client.getPGoal().getPattern().keySet()){
            grill[coord.getX()][coord.getY()] = new Tile(client.getPGoal().getPattern().get(coord),"");
        }
        System.out.println("_________________________________________\n" +
                "_________________________________________");
        //prints the pattern in a shelf
        for(int i=0;i<6;i++){
            System.out.print("|");
            for(int j=0;j<5;j++){
                if(grill[i][j]!=null){
                    if(grill[i][j].getType().toString().length() == 5)
                        System.out.print(getCodeColoredTile(grill[i][j].getColor()) + "\u001B[4m " + grill[i][j].getType()+ " \u001B[0m|");
                    if(grill[i][j].getType().toString().length()== 4)
                        System.out.print(getCodeColoredTile(grill[i][j].getColor()) +"\u001B[4m " + grill[i][j].getType()+ "  \u001B[0m|");
                    if(grill[i][j].getType().toString().length() == 3)
                        System.out.print(getCodeColoredTile(grill[i][j].getColor()) +"\u001B[4m  " + grill[i][j].getType()+ "  \u001B[0m|");
                }
                else
                    System.out.print("\u001B[4m       \u001B[0m|");
            }
            System.out.print("\n");
        }
        System.out.println("_________________________________________\n" +
                "_________________________________________\n");
        //prints the point you can get
        for(int i=0; i<client.getPGoal().getPPOINTS().length; i++) {
            if(i!=1)
                System.out.println("For " + i + " matching tiles with the given pattern, you get " + client.getPGoal().getPPOINTS()[i] +" points.");
            else
                System.out.println("For " + i + " matching tile with the given pattern, you get " + client.getPGoal().getPPOINTS()[i] +" point.");
        }
    }

    public void showSharedGoals(){
        String[] shareds = client.getSharedGoals();
        for(String s: shareds){
            System.out.println(s);
        }
    }

    private String getCodeColoredTile(Colors color){
        if(color.equals(Colors.LIGHTBLUE))
            return ANSI_CYAN;
        else if (color.equals(Colors.BLUE))
            return ANSI_BLUE;
        else if (color.equals(Colors.PURPLE))
            return ANSI_PURPLE;
        else if (color.equals(Colors.GREEN))
            return ANSI_GREEN;
        else if (color.equals(Colors.WHITE))
            return ANSI_WHITE;
        else if (color.equals(Colors.YELLOW))
            return ANSI_YELLOW;
        else
            return null;

    }

    public void youAreTheWinner(String winner){
        System.out.println("You are the winner!");
    }
    public void theWinnerIs(String winner){
        System.out.println("The winner is " + winner +"!");
    }
}
//controllare che posso fare una sola pop per turno