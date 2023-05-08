package View;

import Model.*;
import Model.CommonGoals.Coordinate;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Network.ClientController;
import Network.ClientState;
import Network.FullGameException;

import java.rmi.NotBoundException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class TextualUI extends View {
    ClientController client;
    Scanner in;
    private boolean isGameOver;
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    public TextualUI(ClientController client){
        this.client = client;
        in = new Scanner(System.in);
        isGameOver = false;
    }
    public void InitialMenu(){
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
        System.out.println("-t: Send Message");
        System.out.println("-z: Show Chat");
        System.out.println("-h: Show list of commands");
    }

    public void run() {
        boolean connected = false;
        boolean isServerReady = true;
        InitialMenu();
        String s;
        do {
            do {
                s = in.nextLine();
            } while (!s.equals("-j"));
            try {
                connected = client.sendJoinRequest();
                if (!connected && isServerReady)
                    System.out.println("Waiting for creation of the game...\n" +
                            "Retry later.");
            } catch (NotBoundException e) {
                System.err.println("Server not found");
                isServerReady = false;
            } catch (FullGameException e) {
                System.err.println(e.getMsg());
                System.out.println("Come back for the next game");
            }

        } while (!connected);


        System.out.println("Insert nickname: ");
        s = in.nextLine();
        while (!client.setNickname(s)) {
            System.out.println("Nickname already used");
            System.out.println("Insert nickname: ");
            s = in.nextLine();
        }


        if (client.iAmFirst()) {
            System.out.println("You're the first player. \n" +
                    "Please enter the n° of players");
            s = in.nextLine();
            client.setupMatch(Integer.parseInt(s));
        }
        GameMenu();


        while (true) {
            s = in.nextLine();
            if (isGameOver) {
                System.out.println("The game is already over");
                return;
            }
            try {
                switch (s.substring(0, 2)) {
                    case "-p" -> {
                        if (!client.getState().equals(ClientState.READY)) {
                            printUnavailableService();
                            break;
                        } else if (client.isNotMyTurn()) {
                            System.out.println("Is not your turn");
                            break;
                        }
                        try {
                            int x = Integer.parseInt(String.valueOf(s.charAt(4)));
                            int y = Integer.parseInt(String.valueOf(s.charAt(6)));
                            char direction = s.charAt(8);
                            int num = Integer.parseInt(String.valueOf(s.charAt(10)));
                            //try {
                            client.setState(ClientState.POP);
                            client.pickTiles(x, y, direction, num);

                            //}
                            //catch (NullPointerException | InsufficientResourcesException e) {
                            //System.err.println(e.getMessage());
                            //System.out.println("Error in the choice of tiles.");
                            //}  catch (InsufficientResourcesException e) {
                            // System.out.println("Please pick less tiles, you don't have enough space in your shelf.");
                            //}
                        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                            System.out.println("Error in the format or in the values.");
                            //} catch (StringIndexOutOfBoundsException e) {
                            //    System.out.println("Error in the format.");
                        }
                    }
                    case "-i" -> {
                        if (!client.getState().equals(ClientState.POP)) {
                            printUnavailableService();
                            break;
                        } else if (client.isNotMyTurn()) {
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
                            //try {

                            client.setState(ClientState.READY);
                            if (!client.selectedOrder(column, listOfIndex)) {
                                System.out.println("Invalid selected tiles");
                                client.setState(ClientState.POP);
                                break;
                            }

                            //} catch (InsufficientResourcesException e) {
                            //    System.out.println("Insufficient spaces in the selected column.");
                            //throw new RuntimeException(e);
                            //    break;
                            //} catch (ArrayIndexOutOfBoundsException e) {
                            //    System.out.println("Error in the values.");
                            //    break;
                            //}
                            if (client.getState().equals(ClientState.READY))
                                client.endTurn();
                            //client.setState(ClientState.READY);
                        } catch (NumberFormatException e) {
                            System.out.println("Error in the format.");
                        }
                    }
                    case "-b" -> showBoard();
                    case "-c" -> showSharedGoals();
                    case "-g" -> showPersonalGoal();
                    case "-h" -> GameMenu();
                    case "-m" -> showCurrentPoints();
                    case "-n" -> showGoalsDone();
                    case "-s" -> showShelf(client.getShelf());
                    case "-t" -> sendChatMessage();
                    case "-z" -> showChat();
                    default -> System.out.println("Command not found");
                }
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println(" ");
            }
        }

    }
    private void showChat() {
        System.out.println(ANSI_GREEN + client.showChat());
        System.out.println("------------------------------------------------------" + ANSI_RESET);
    }
    private void sendChatMessage() {
        System.out.println("Use /exit to exit");
        String s;
        do {
            s = in.nextLine();
            if(!s.equals("/exit"))
                client.sendChatMessage(s);
        }while(!s.equals("/exit"));
    }
    private void showGoalsDone() {
        ArrayList<Token> achievement = client.getGoalsDone();
        System.out.println("Your goals done are: ");
        for (Token token : achievement) {
            System.out.println("- " + token.getTokenType() + " : with " + token.getPoint() + " points");
        }
    }

    private void showCurrentPoints() {
        System.out.println("Your current points are: " + client.getCurrentPoints());
    }


    private void printUnavailableService(){
        System.out.println("Unavailable Service");
    }

    @Override
    public void showReceivedBoard(BoardView boardView) {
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
            System.out.print("\n");
        }

        for(Map.Entry<String,Token> token: client.getTokenInGame().entrySet()){
            if(token.getValue()!=null)
                System.out.println("                                                                    \u001b[30;41m " + token.getValue().getPoint() +" \u001b[0;0m    "+ token.getKey());
        }

        if(client.getBoard().getEndPoint() != null)
            System.out.println("                                                                    \u001b[30;45m " + client.getBoard().getEndPoint().getPoint()+" \u001b[0;0m");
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
        if(shelfView.getNickname().equals(client.getNickname())){
            System.out.println("This is your Shelf:\n");
        }else{
            System.out.println("This is "+  shelfView.getNickname() + " Shelf:\n");
        }

        System.out.println("╔═══════════════════════════════════════╗\n" +
                           "╠═══════╦═══════╦═══════╦═══════╦═══════╣");
        //prints the pattern in a shelf
        for(int i=0;i<6;i++){
            System.out.print("║");
            for(int j=0;j<5;j++){
                if(shelfView.getGrill()[i][j]!=null){
                    if(shelfView.getGrill()[i][j].getType().toString().length() == 5)
                        System.out.print(getCodeColoredTile(shelfView.getGrill()[i][j].getColor()) +" " + shelfView.getGrill()[i][j].getType()+ " \u001b[0m║");
                    if(shelfView.getGrill()[i][j].getType().toString().length() == 4)
                        System.out.print(getCodeColoredTile(shelfView.getGrill()[i][j].getColor()) +" " + shelfView.getGrill()[i][j].getType()+ "  \u001b[0m║");
                    if(shelfView.getGrill()[i][j].getType().toString().length() == 3)
                        System.out.print(getCodeColoredTile(shelfView.getGrill()[i][j].getColor()) +"  " + shelfView.getGrill()[i][j].getType()+ "  \u001b[0m║");
                }
                else
                    System.out.print("       ║");
            }
            if(i<5)
                System.out.print("\n╠═══════╬═══════╬═══════╬═══════╬═══════╣\n");
            else
                System.out.print("""

                        ╠═══════╩═══════╩═══════╩═══════╩═══════╣
                        ╠═══════════════════════════════════════╣
                        ╚═══════════════════════════════════════╝
                        """);
        }
        //for(Token t : shelfView.getSharedTokens()){
        //    System.out.print("      \u001b[30;41m " + t.getPoint() +" \u001b[0;0m");
        //}
        for(Token t : client.getGoalsDone()){
            System.out.print("      \u001b[30;41m " + t.getPoint() +" \u001b[0;0m");
        }

        if(shelfView.getEndPoint() != null) {
            System.out.print("      \u001b[30;45m " +shelfView.getEndPoint().getPoint()+"\u001b[0;0m\n");

        }
        System.out.println();
    }

    @Override
    public void visualizeTurn(GameView gameView) {
        System.out.println("Now is "+gameView.getPlayerInTurn()+" turn");
    }
    public void showPoints(int points){
        System.out.println("Your current points are: " + points+"\n");
    }

    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints){
        if(type.equals(PointsType.ADJACENT))
            System.out.println("You achieved "+ additionalPoints+ " points thanks to adjacent tiles in your shelf");
        else if (type.equals(PointsType.PERSONAL))
            System.out.println("You achieved "+ additionalPoints+ " points thanks to your personal goal");
        else if (type.equals(PointsType.COMPLETESHELF))
            System.out.println("Congratulation, you got 1 bonus point for first finishing the shelf!");
        showPoints(totalPoints);
    }


    public void showAllTokens(Token token){

        //for (Token token : tokens) {
            System.out.print("      \u001b[30;41m " + token.getPoint() +" \u001b[0;0m  ");
            System.out.println("Achieved now: " + token.getTokenType() /*+ " - " + token.getPoint() + " points"*/); //modificare getTokenType (e gli shared) per mettergli il nome dello shared
            //System.out.print("      \u001b[30;41m " + token.getPoint() +" \u001b[0;0m");
        //}
        System.out.println();
    }

    public void lostToken(Token newToken, String player){
        System.out.println(player + " made this common goal: " + newToken.getTokenType());
    }

    @Override
    public void showPersonalGoal() {
        Tile[][] grill = new Tile[6][5];
        int personalPoints = client.getPersonalPoints();

        System.out.println("This is your personal Goal:\n");
        for(Coordinate coord : client.getPGoal().getPattern().keySet()){
            grill[coord.x()][coord.y()] = new Tile(client.getPGoal().getPattern().get(coord),"");
        }
        System.out.println("╔═══════════════════════════════════════╗\n" +
                           "╠═══════╦═══════╦═══════╦═══════╦═══════╣");
        //prints the pattern in a shelf
        for(int i=0;i<6;i++){
            System.out.print("║");
            for(int j=0;j<5;j++){
                if(grill[i][j]!=null){
                    if(grill[i][j].getType().toString().length() == 5)
                        System.out.print(getCodeColoredTile(grill[i][j].getColor()) +" " + grill[i][j].getType()+ " \u001b[0m║");
                    if(grill[i][j].getType().toString().length() == 4)
                        System.out.print(getCodeColoredTile(grill[i][j].getColor()) +" " + grill[i][j].getType()+ "  \u001b[0m║");
                    if(grill[i][j].getType().toString().length() == 3)
                        System.out.print(getCodeColoredTile(grill[i][j].getColor()) +"  " + grill[i][j].getType()+ "  \u001b[0m║");
                }
                else
                    System.out.print("       ║");
            }
            if(i<5)
                System.out.print("\n╠═══════╬═══════╬═══════╬═══════╬═══════╣\n");
            else
                System.out.print("""

                        ╠═══════╩═══════╩═══════╩═══════╩═══════╣
                        ╠═══════════════╦═══╦═══╦═══╦═══╦═══╦═══╣
                        """);
        }
        //prints the point you can get

        switch(personalPoints) {

            //uniformare al caso 0 e capire come avvicinare le due parti e magari cercare di renderlo più simile alla versione reale
            case 0 ->
                    System.out.print("""
                            ╠═════TILES═════╣ 1 ║ 2 ║ 3 ║ 4 ║ 5 ║ 6 ║
                            ╠════POINTS═════╣ 1 ║ 2 ║ 4 ║ 6 ║ 9 ║ 12║
                            ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝
                            """);

            case 1 ->
                    System.out.println("""
                            ╠═════TILES═════╣\u001B[42m 1 \u001B[0m║ 2 ║ 3 ║ 4 ║ 5 ║ 6 ║
                            ╠════POINTS═════╣\u001B[42m 1 \u001B[0m║ 2 ║ 4 ║ 6 ║ 9 ║ 12║
                            ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝
                            """);

            case 2 ->
                    System.out.println("""
                              ╠═════TILES═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║ 3 ║ 4 ║ 5 ║ 6 ║
                              ╠════POINTS═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║ 4 ║ 6 ║ 9 ║ 12║
                              ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝""");

            case 4 ->
                    System.out.println("""
                             ╠═════TILES═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 3 \u001b[0m║ 4 ║ 5 ║ 6 ║
                             ╠════POINTS═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 4 \u001b[0m║ 6 ║ 9 ║ 12║
                             ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝""");

            case 6 ->
                    System.out.println("""
                            ╠═════TILES═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 3 \u001b[0m║\u001b[42m 4 \u001b[0m║ 5 ║ 6 ║
                            ╠════POINTS═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 4 \u001b[0m║\u001b[42m 6 \u001b[0m║ 9 ║ 12║
                            ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝
                            """);

            case 9 ->
                    System.out.println("""
                              ╠═════TILES═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 3 \u001b[0m║\u001b[42m 4 \u001b[0m║\u001b[42m 5 \u001b[0m║ 6 ║
                              ╠════POINTS═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 4 \u001b[0m║\u001b[42m 6 \u001b[0m║\u001b[42m 9 \u001b[0m║ 12║
                              ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝""");

            case 12 ->
                    System.out.println("""
                            ╠═════TILES═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 3 \u001b[0m║\u001b[42m 4 \u001b[0m║\u001b[42m 5 \u001b[0m║\u001b[42m 6 \u001b[0m║
                            ╠════POINTS═════╣\u001B[42m 1 \u001B[0m║\u001b[42m 2 \u001b[0m║\u001b[42m 4 \u001b[0m║\u001b[42m 6 \u001b[0m║\u001b[42m 9 \u001b[0m║\u001b[42m 12\u001b[0m║
                            ╚═══════════════╩═══╩═══╩═══╩═══╩═══╩═══╝
                            """);

            default -> System.out.println("Something went wrong");
        }
        System.out.println();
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

    public void theWinnerIs(String winner){
        isGameOver = true;
        if(winner.equals(client.getNickname()))
            System.out.println("You are the winner!");
        else
            System.out.println("The winner is "+winner);
    }
    public void showException(String s, String nickname) {
        if(nickname.equals(client.getNickname())){
            System.err.println(s);
            client.resetState(client.getState());
        }else{
            System.err.println(nickname + " made an error.");
        }
    }
}
//controllare che posso fare una sola pop per turno