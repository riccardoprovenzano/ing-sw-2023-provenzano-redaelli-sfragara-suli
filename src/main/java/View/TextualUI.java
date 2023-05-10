package View;

import Model.*;
import Model.CommonGoals.Coordinate;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Network.ClientController;
import Network.ClientState;
import Network.FullGameException;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TextualUI extends View {
    ClientController client;
    Scanner in;
    private boolean isGameOver;
    public static final String RESET = "\u001B[0m";
    public static final String TEXT_GREEN = "\u001B[32m";
    public static final String BG_GREEN = "\u001B[42m";
    public static final String TEXT_YELLOW = "\u001B[33m";
    public static final String BG_YELLOW = "\u001B[43m";
    public static final String TEXT_BLUE = "\u001B[34m";
    public static final String BG_BLUE = "\u001B[44m";
    public static final String TEXT_PURPLE = "\u001B[35m";
    public static final String BG_PURPLE = "\u001B[45m";
    public static final String TEXT_CYAN = "\u001B[36m";
    public static final String BG_CYAN = "\u001B[46m";
    public static final String TEXT_WHITE = "\u001B[37m";
    public static final String BG_WHITE = "\u001B[47m";

    public TextualUI(ClientController client){
        this.client = client;
        in = new Scanner(System.in);
        isGameOver = false;
    }

    //MENU's
    public void InitialMenu(){
        System.out.println("\u001b[1;4mCommands\u001b[0m");
        System.out.println("\u001b[1m-j\u001b[0m: Join existing game or Create new one.");
        System.out.print('>');
    }

    public void GameMenu(){
        System.out.println("\u001b[1;4mCommands\u001b[0m");

        System.out.println("\u001b[1m-p [x,y,direction,num_of_tiles]\u001b[0m: Pick tiles from board.");
        System.out.println("\u001b[1m-i [tiles order][column]\u001b[0m: Insert tiles in your shelf.");

        System.out.println("\u001b[1m-a\u001b[0m: Show common goals achieved.");
        System.out.println("\u001b[1m-g\u001b[0m: Show common goals and their description.");

        System.out.println("\u001b[1m-s\u001b[0m: Show your corrent score.");

        System.out.println("\u001b[1m-c\u001b[0m: Show Chat");
        System.out.println("\u001b[1m-t\u001b[0m: Send a message");

        System.out.println("\u001b[1m-h\u001b[0m: Show list of commands");

        System.out.print('>');
    }

    //GAME FLOW management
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
                System.err.println("Server not found.");
                isServerReady = false;
            } catch (FullGameException e) {
                System.err.println(e.getMsg());
                System.out.println("Come back for the next game.");
            }

        } while (!connected);


        System.out.println("Write your nickname: ");
        System.out.print('>');
        s = in.nextLine();
        while (!client.setNickname(s)) {
            System.out.println("Nickname already used. Choose another one.");
            System.out.println("Insert nickname: ");
            System.out.print('>');
            s = in.nextLine();
        }


        if (client.iAmFirst()) {
            System.out.println("You're the first player. \n" +
                    "Please enter how many players will be");
            System.out.print('>');
            s = in.nextLine();
            client.setupMatch(Integer.parseInt(s));
        }
        GameMenu();


        while (true) {
            s = in.nextLine();
            if (isGameOver) {
                System.out.println("The game is already over.");
                return;
            }
            try {
                switch (s.substring(0, 2)) {
                    case "-p" -> {
                        if (!client.getState().equals(ClientState.READY)) {
                            printUnavailableService();
                            break;
                        } else if (client.isNotMyTurn()) {
                            System.out.println("Is not your turn. But it's coming soon.");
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
                        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                            System.out.println("Error in the format or in the values.");
                            System.out.print('>');
                        }
                    }
                    case "-i" -> {
                        if (!client.getState().equals(ClientState.POP)) {
                            printUnavailableService();
                            break;
                        } else if (client.isNotMyTurn()) {
                            System.out.println("Is not your turn. But it's coming soon.");
                            break;
                        }
                        try {
                            String indexes = s.substring(s.indexOf("[") + 1, s.indexOf("]"));
                            int column = Integer.parseInt(String.valueOf(s.charAt(s.indexOf("]") + 2))) - 1; //!!!

                            String[] listOfStringIndex = indexes.split(",");
                            int[] listOfIndex = new int[listOfStringIndex.length];
                            for (int i = 0; i < listOfIndex.length; i++) {
                                listOfIndex[i] = Integer.parseInt(listOfStringIndex[i]);
                            }
                            client.setState(ClientState.READY);
                            if (!client.selectedOrder(column, listOfIndex)) {
                                System.out.println("Invalid selected tiles.");
                                System.out.print('>');
                                client.setState(ClientState.POP);
                                break;
                            }
                            if (client.getState().equals(ClientState.READY))
                                client.endTurn();
                        } catch (NumberFormatException e) {
                            System.out.println("Error in the format.");
                            System.out.print('>');
                        }
                    }
                    case "-a" -> {showGoalsDone();
                                  System.out.print('>');}
                    case "-g" -> {showSharedGoals();
                                  System.out.print('>');}
                    case "-s" -> {showCurrentPoints();
                                  System.out.print('>');}
                    case "-c" -> {showChat();
                                  System.out.print('>');}
                    case "-t" -> {sendChatMessage();
                                  System.out.print('>');}
                    case "-h" -> {GameMenu();
                                  System.out.print('>');}
                    default -> {System.out.println("Command not found. Try again.");
                                System.out.print('>');}
                }
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println();
            }
        }

    }


    //SCREEN management
    public void printScreen(){
        clearScreen();
        showTitle();
        showBoard(); //da riscrivere, nella board una versione ridotta delle shared
        showShelf(client.getShelf());
        showPersonalGoal();
        showLeaderboard();
    }
    public static void clearScreen() {
            try{
                if(System.getProperty("os.name").contains("Windows")){
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
                }
                else
                    Runtime.getRuntime().exec("clear");
            }catch(IOException | InterruptedException e){
                e.printStackTrace();
            }

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }


    //SCREEN'S TEXTS
    public void showTitle(){
        System.out.println("""
                 __  __          _____  _            _   __  _      \s
                |  \\/  |        / ____|| |          | | / _|(_)     \s
                | \\  / | _   _ | (___  | |__    ___ | || |_  _   ___\s
                | |\\/| || | | | \\___ \\ | '_ \\  / _ \\| ||  _|| | / _ \\
                | |  | || |_| | ____) || | | ||  __/| || |  | ||  __/
                |_|  |_| \\__, ||_____/ |_| |_| \\___||_||_|  |_| \\___|
                          __/ |                                     \s
                         |___/                                      \s
                """);
    }
    private void showBoard(){
        String leftAlignFormat = "%-20s";
        if(client.getBoard() == null)
            return;
        Tile[][] spaces = client.getBoard().getMatrix();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(spaces[i][j]!= null && spaces[i][j].isSettable())
                    System.out.format(leftAlignFormat, textColor(spaces[i][j].getColor()) + i+","+j+" "+spaces[i][j].getType()+ RESET);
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
    @Override
    public void showReceivedBoard(BoardView boardView) {
        showBoard();
    }
    @Override
    public void showShelf(List<ShelfView> shelfView){
        if (shelfView.isEmpty()) {
            System.out.println("Shelves not received");
            return;
        }

        //Name printing
        for (ShelfView s : shelfView) {
            int a = (21 - s.getNickname().length())/2;
            int b = 21 - (s.getNickname().length() + a);
            StringBuilder aSpace = new StringBuilder();
            StringBuilder bSpace = new StringBuilder();
            aSpace.append(" ".repeat(Math.max(0, a)));
            bSpace.append(" ".repeat(Math.max(0, b)));

            if (s.getNickname().equals(client.getCurrentTurn())) {
                System.out.print(aSpace + "\u001b[1;4m" + s.getNickname().toUpperCase() + "\u001b[0m" + bSpace);
            } else {
                System.out.print(aSpace + s.getNickname().toUpperCase() + bSpace);
            }
            System.out.print("  ");
        }

        System.out.println();

        //Head printing
        for (ShelfView ignored : shelfView) {
            System.out.print("╔═══════════════════╗  ");
        }
        System.out.println();

        for (ShelfView ignored : shelfView) {
            System.out.print("╠═══╦═══╦═══╦═══╦═══╣  ");
        }
        System.out.println();

        //Content printing
        for (int i = 0; i < 6; i++) {
            for (ShelfView s : shelfView) {
                for (int j = 0; j < 5; j++) {
                        if (s.getGrill()[i][j] != null) {
                            System.out.print("║" + bgColor(s.getGrill()[i][j].getColor()) + "   " + RESET);
                        } else
                            System.out.print("║   ");
                    }
                System.out.print("║  ");
            }

            System.out.println();

            if (i < 5){
                for (ShelfView ignored : shelfView) {
                        System.out.print("╠═══╬═══╬═══╬═══╬═══╣  ");}
                System.out.println();
                }
            else{
                    for (ShelfView ignored : shelfView) {
                        System.out.print("╠═══╩═══╩═══╩═══╩═══╣  ");}
                    System.out.println();
                    for (ShelfView ignored : shelfView) {
                        System.out.print("╠═══════════════════╣  ");}
                    System.out.println();
                    for (ShelfView ignored : shelfView) {
                        System.out.print("╚═══════════════════╝  ");}
                    System.out.println();
                }
        }

        //Token printing
        for(ShelfView s : shelfView){
            if(s.getNickname().equals(client.getNickname())) {
                System.out.print("     ");
                for (Token t : client.getGoalsDone()) {
                    System.out.print("\u001b[30;41m " + t.getPoint() + " \u001b[0m ");
                }
                if (s.getEndPoint() != null) {
                    System.out.print("\u001b[30;45m " + s.getEndPoint().getPoint() +" \u001b[0m\n");
                }
                System.out.println();
            }
        }
    }
    @Override
    public void showPersonalGoal() {
        Tile[][] grill = new Tile[6][5];
        int personalPoints = client.getPersonalPoints();

        System.out.println("Personal Goal:\n");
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
                        System.out.print(textColor(grill[i][j].getColor()) +" " + grill[i][j].getType()+ " \u001b[0m║");
                    if(grill[i][j].getType().toString().length() == 4)
                        System.out.print(textColor(grill[i][j].getColor()) +" " + grill[i][j].getType()+ "  \u001b[0m║");
                    if(grill[i][j].getType().toString().length() == 3)
                        System.out.print(textColor(grill[i][j].getColor()) +"  " + grill[i][j].getType()+ "  \u001b[0m║");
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
    @Override
    public void visualizeTurn(GameView gameView) {
        System.out.println("Now is "+gameView.getPlayerInTurn()+" turn");
    }
    private void showChat() {
        System.out.println(TEXT_GREEN + client.showChat());
        System.out.println("------------------------------------------------------" + RESET);
    }

    //COMMON GOALS
    public void showSharedGoals(){
        String[] shareds = client.getSharedGoals();
        for(String s: shareds){
            System.out.println(s);
        }
    }
    private void showGoalsDone() {
        ArrayList<Token> achievement = client.getGoalsDone();
        System.out.println("Your goals done are: ");
        for (Token token : achievement) {
            System.out.println("- " + token.getTokenType() + " : with " + token.getPoint() + " points");
        }
    }

    //POINTS
    private void showCurrentPoints() {
        System.out.println("Your current points are: " + client.getCurrentPoints());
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

    //TOKENS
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


    //UTIL COLORS
    private String textColor(Colors color){
            if (color.equals(Colors.LIGHTBLUE))
                return TEXT_CYAN;
            else if (color.equals(Colors.BLUE))
                return TEXT_BLUE;
            else if (color.equals(Colors.PURPLE))
                return TEXT_PURPLE;
            else if (color.equals(Colors.GREEN))
                return TEXT_GREEN;
            else if (color.equals(Colors.WHITE))
                return TEXT_WHITE;
            else if (color.equals(Colors.YELLOW))
                return TEXT_YELLOW;
            else
                return null;
    }
    private String bgColor(Colors color){
        if (color.equals(Colors.LIGHTBLUE))
            return BG_CYAN;
        else if (color.equals(Colors.BLUE))
            return BG_BLUE;
        else if (color.equals(Colors.PURPLE))
            return BG_PURPLE;
        else if (color.equals(Colors.GREEN))
            return BG_GREEN;
        else if (color.equals(Colors.WHITE))
            return BG_WHITE;
        else if (color.equals(Colors.YELLOW))
            return BG_YELLOW;
        else
            return null;
    }


    //OTHER
    public void showSelectedTiles(Tile[] tiles){
        System.out.println("Here you have your tiles picked: ");
        for(Tile tile : tiles){
            System.out.print(tile.getType()+"\t");
        }
        System.out.println();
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


    //GAME ENDING
    public void theWinnerIs(String winner){
        isGameOver = true;
        if(winner.equals(client.getNickname()))
            System.out.println("You are the winner!");
        else
            System.out.println("The winner is "+winner);
    }
    public void showLeaderboard(){}


    //WARNINGS
    private void printUnavailableService(){
        System.out.println("Unavailable Service.");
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