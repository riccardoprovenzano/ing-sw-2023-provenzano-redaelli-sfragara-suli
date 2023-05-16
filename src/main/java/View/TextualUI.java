package View;

import Model.*;
import Model.CommonGoals.Coordinate;
import Model.ModelView.ShelfView;
import Network.ClientController;
import Network.ClientState;
import Network.FullGameException;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.*;

public class TextualUI extends View {
    ClientController client;
    Scanner in;
    private boolean isGameOver;
    private static final String RESET = "\u001B[0m";
    private static final String BG_CAT = "\u001B[48;2;131;160;44m";
    private static final String BG_TOY = "\u001B[48;2;215;159;36m";
    private static final String BG_FRAME = "\u001B[48;2;39;95;144m";
    private static final String BG_PLANT = "\u001B[48;2;198;46;121m";
    private static final String BG_PRIZE = "\u001B[48;2;105;186;177m";
    private static final String BG_BOOK = "\u001B[48;2;237;229;182m";
    private static final String BG_TOKEN = "\u001B[48;2;161;26;23m";
    private static final String T_BLACK= "\u001B[30m";
    private static final String C_SHELF = "\u001b[38;2;171;90;29m";


    public TextualUI(ClientController client){
        this.client = client;
        in = new Scanner(System.in);
        isGameOver = false;
    }

    //MENU's
    public void InitialMenu(){
        System.out.println("\u001b[1;4m" +
                           "Commands" +
                           RESET);
        System.out.println("\u001b[1m" +
                           "-j" +
                           RESET +
                           ": Join existing game or Create new one.");
        System.out.print(">");
    }

    public void GameMenu(){
        System.out.println("\u001b[1;4mCommands" + RESET);
        System.out.println("\u001b[1m-p [x,y,direction,num_of_tiles]" + RESET + ": Pick tiles from board.");
        System.out.println("\u001b[1m-i [tiles order][column]" + RESET + ": Insert tiles in your shelf.");
        System.out.println("\u001b[1m-a" + RESET + ": Show common goals achieved.");
        System.out.println("\u001b[1m-g" + RESET + ": Show common goals and their description.");
        System.out.println("\u001b[1m-s" + RESET + ": Show your current score.");
        System.out.println("\u001b[1m-c" + RESET + ": Show Chat");
        System.out.println("\u001b[1m-t [text message]" + RESET + ": Send a message");
        System.out.println("\u001b[1m-h" + RESET + ": Show list of commands");

        System.out.println('>');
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
                if(!s.equals("-j"))
                    System.out.print(">");
            } while (!s.equals("-j"));
            clearScreen();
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

        clearScreen();
        showTitle();
        System.out.println("Write your nickname: ");
        System.out.print(">");
        s = in.nextLine();
        while (!client.setNickname(s)) {
            System.out.println("Nickname already used. Choose another one.");
            System.out.println("Insert nickname: ");
            System.out.print(">");
            s = in.nextLine();
        }

        if (client.iAmFirst()) {
            System.out.println("You're the first player. \n" +
                    "Please enter how many players will be");
            System.out.print(">");
            s = in.nextLine();
            client.setupMatch(Integer.parseInt(s));
        }

        System.out.println("Waiting for the players...");

        while (true) {
            System.out.print(">");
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
                            System.out.print(">");
                            break;
                        }
                        try {
                            int x = Integer.parseInt(String.valueOf(s.charAt(4)));
                            int y = Integer.parseInt(String.valueOf(s.charAt(6)));
                            char direction = s.charAt(8);
                            int num = Integer.parseInt(String.valueOf(s.charAt(10)));
                            client.setState(ClientState.POP);
                            client.pickTiles(x,y,direction,num);
                        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                            System.out.println("Error in the format or in the values.");
                            System.out.print(">");
                        }
                    }
                    case "-i" -> {
                        if (!client.getState().equals(ClientState.POP)) {
                            printUnavailableService();
                            break;
                        } else if (client.isNotMyTurn()) {
                            System.out.println("Is not your turn. But it's coming soon.");
                            System.out.print(">");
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
                                System.out.print(">");
                                client.setState(ClientState.POP);
                                break;
                            }
                            if (client.getState().equals(ClientState.READY))
                                client.endTurn();
                        } catch (NumberFormatException e) {
                            System.out.println("Error in the format.");
                            System.out.print(">");
                        }
                    }
                    case "-a" -> {showGoalsDone();
                                  System.out.print(">");}
                    case "-g" -> {showSharedGoals(client.getSharedGoals());
                                  System.out.print(">");}
                    case "-s" -> {showCurrentPoints();
                                  System.out.print(">");}
                    case "-c" -> {showChat();
                                  System.out.print(">");}
                    case "-t" -> {String msg = s.substring(4,s.length()-1);
                                  client.sendChatMessage(msg);
                                  showChat();
                                  System.out.print(">");}
                    case "-h" -> {GameMenu();
                                  System.out.print(">");}
                    default -> {System.out.println("Command not found. Try again.");
                                System.out.print(">");}
                }
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println();
            }
        }

    }


    //SCREEN management
    public void updatePanel(){
        clearScreen();
        showTitle();

        //BOARD PRINT
        if(client.getBoard() == null)
            return;

        //TOKEN



        String[][] sharedGoals = new String[12][2];
        for (Map.Entry<String[], Token> token : client.getTokenInGame().entrySet()) {
            for(int j=0; j<2; j++){
                for(int i=0; i<11; i++){
                    if(i<10)
                        sharedGoals[i][j] = token.getKey()[i];
                    else if(i>10){
                        sharedGoals[i][j] = token.getKey()[i-1];
                    }
                }
                sharedGoals[10][j] = "         ║" + BG_TOKEN + " " + token.getValue().getPoint() + " " + RESET + "║         ";
            }
        }

        System.out.print("╔ y 0  1  2  3  4  5  6  7  8 ");
        System.out.print("               ");
        for(int k=0;k<2;k++){
            System.out.print(sharedGoals[0][k] + "   ");
        }
        //ricordati \n alla fine della riga
        System.out.print("\nx                             ");
        System.out.print("               ");
        for(int k=0;k<2;k++){
            System.out.print(sharedGoals[1][k] + "   ");
        }
        System.out.println();
        Tile[][] spaces = client.getBoard().getMatrix();
        for(int i=0; i<9; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 9; j++) {
                if (spaces[i][j] != null) {
                    if (spaces[i][j].isSettable())
                        System.out.print(bgColor(spaces[i][j].getColor()) + T_BLACK + ' ' + spaces[i][j].getType().toString().toUpperCase().charAt(0) + ' ' + RESET);
                    else{
                            if (i==8 && j==8){
                                if(client.getBoard().getEndPoint() != null)
                                    System.out.print("\u001b[30;45m " + client.getBoard().getEndPoint().getPoint()+" \u001b[0;0m");
                            }
                            else
                                System.out.print("   ");
                        }
                } else
                    System.out.print(" O ");
            }
            System.out.print("               ");

            for(int j=0;j<2;j++){
                if(i==8){
                    System.out.print(sharedGoals[i+2][j] + "   ");
                } else
                    System.out.print(sharedGoals[i+2][j] + "   ");
            }
            System.out.println();
        }
        System.out.print("                                                      ╚═══╝                     ╚═══╝");
        System.out.println();



        showBoard();
        updateShelf(client.getShelf());
        showPersonalGoal();
    }
    public void clearScreen() {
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



    }
    @Override
    public void updateShelf(List<ShelfView> shelfView){
        Tile[][] grill = new Tile[6][5];
        int personalPoints = client.getPersonalPoints();

        for(Coordinate coord : client.getPGoal().getPattern().keySet()){
            grill[coord.x()][coord.y()] = new Tile(client.getPGoal().getPattern().get(coord),"");
        }

        if (shelfView.isEmpty()) {
            System.out.println("Shelves not received");
            return;
        }

        //Name printing

        System.out.print("      PERSONAL GOAL    ");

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
        System.out.print(C_SHELF + "╔═══════════════════╗  " + RESET);
        for (ShelfView ignored : shelfView) {
            System.out.print(C_SHELF + "╔═══════════════════╗  " + RESET);
        }
        System.out.println();

        System.out.print(C_SHELF + "╠═══╦═══╦═══╦═══╦═══╣  " + RESET);
        for (ShelfView ignored : shelfView) {
            System.out.print(C_SHELF + "╠═══╦═══╦═══╦═══╦═══╣  " + RESET);
        }
        System.out.println();

        //Content printing
        for (int i = 0; i < 6; i++) {
            for (int k = 0; k < 5; k++) {
                if (grill[i][k] != null) {
                    System.out.print(C_SHELF + "║" + bgColor(grill[i][k].getColor()) + " " + T_BLACK + grill[i][k].getType().toString().toUpperCase().charAt(0) + " " + RESET);
                } else
                    System.out.print(C_SHELF + "║   " + RESET);

            }
            System.out.print(C_SHELF + "║  " + RESET);
            for (ShelfView s : shelfView) {
                for (int j = 0; j < 5; j++) {
                        if (s.getGrill()[i][j] != null) {
                            System.out.print(C_SHELF + "║" + bgColor(s.getGrill()[i][j].getColor()) + " " + s.getGrill()[i][j].getType().toString().toUpperCase().charAt(0) + " " + RESET);
                        } else
                            System.out.print(C_SHELF + "║   " + RESET);
                    }
                System.out.print(C_SHELF + "║  " + RESET);
            }

            System.out.println();

            if (i < 5){
                System.out.print(C_SHELF + "╠═══╬═══╬═══╬═══╬═══╣  " + RESET);
                for (ShelfView ignored : shelfView) {
                        System.out.print(C_SHELF + "╠═══╬═══╬═══╬═══╬═══╣  " + RESET);
                }
                System.out.println();
                }
            else{
                    System.out.print(C_SHELF + "╠═══╩═══╩═══╩═══╩═══╣  " + RESET);
                    for (ShelfView ignored : shelfView) {
                        System.out.print(C_SHELF + "╠═══╩═══╩═══╩═══╩═══╣  " + RESET);}
                    System.out.println();
                    System.out.print(C_SHELF + "╠══════╦═╦═╦═╦═╦═╦══╣  " + RESET);
                    for (ShelfView ignored : shelfView) {
                        System.out.print(C_SHELF + "╚═══════════════════╝  " + RESET);}
                    System.out.println();
                    switch(personalPoints) {

                        case 0 ->
                                System.out.print(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET +"1" + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "3" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║  \n"  + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET +"1" + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        case 1 ->
                                System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "3" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║  \n"  + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        case 2 ->
                                System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "3" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║  \n"  + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        case 4 ->
                                System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║  \n"  + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        case 6 ->
                                System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║  \n" + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6" + RESET + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n" + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        case 9 ->
                                System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m5" + RESET + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║  \n" + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6" + RESET + C_SHELF + "│" + RESET + "\u001b[42m9" + RESET + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n" + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        case 12 ->
                                System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m5" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6 " + RESET + C_SHELF + "║  \n" + RESET +
                                        C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6" + RESET + C_SHELF + "│" + RESET + "\u001b[42m9" + RESET + C_SHELF + "│" + RESET + "\u001b[42m12" + RESET + C_SHELF + "║\n" + RESET +
                                        C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

                        default -> System.out.println("Something went wrong.");
                    }
                    System.out.println();
                }
        }

        //Token printing
        for(ShelfView s : shelfView){
            if(s.getNickname().equals(client.getNickname())) {
                System.out.print("    ");
                for (Token t : client.getGoalsDone()) {
                    System.out.print("\u001b[30;41m " + t.getPoint() + " \u001b[0m  ");
                }
                if (s.getEndPoint() != null) {
                    System.out.print("\u001b[30;45m " + s.getEndPoint().getPoint() +" \u001b[0m\n");
                }
                System.out.println();
            }
        }
    }
    public void showPersonalGoal() {/*
        Tile[][] grill = new Tile[6][5];
        int personalPoints = client.getPersonalPoints();

        System.out.println("    PERSONAL GOAL");
        for(Coordinate coord : client.getPGoal().getPattern().keySet()){
            grill[coord.x()][coord.y()] = new Tile(client.getPGoal().getPattern().get(coord),"");
        }
        System.out.println(C_SHELF + "╔═══════════════════╗\n" +
                                     "╠═══╦═══╦═══╦═══╦═══╣" + RESET);
        //prints the pattern in a shelf
        for(int i=0;i<6;i++) {
            System.out.print(C_SHELF + "║" + RESET);
            for (int j = 0; j < 5; j++) {
                if (grill[i][j] != null) {
                    System.out.print(bgColor(grill[i][j].getColor()) + " " + T_BLACK + grill[i][j].getType().toString().toUpperCase().charAt(0) + " " + RESET + C_SHELF + "║" + RESET);
                } else
                    System.out.print(C_SHELF + "   ║" + RESET);
            }
            if (i < 5)
                System.out.print(C_SHELF + "\n╠───╬───╬───╬───╬───╣\n" + RESET);
            else
                System.out.print(C_SHELF + """

                        ╠═══╩═══╩═══╩═══╩═══╣
                        ╠══════╦═╦═╦═╦═╦═╦══╣
                        """ + RESET);
        }

        switch(personalPoints) {

            case 0 ->
                    System.out.print(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET +"1" + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "3" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║\n"  + RESET +
                                     C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET +"1" + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                     C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

            case 1 ->
                    System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "3" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║\n"  + RESET +
                                       C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "2" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                       C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

            case 2 ->
                    System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "3" + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║\n"  + RESET +
                                       C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                       C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

            case 4 ->
                    System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "4" + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║\n"  + RESET +
                                       C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "6" + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n"  + RESET +
                                       C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);                                                                                             

            case 6 ->
                    System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "5" + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║\n" + RESET +
                                       C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6" + RESET + C_SHELF + "│" + RESET + "9" + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n" + RESET +
                                       C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

            case 9 ->
                    System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m5" + RESET + C_SHELF + "│" + RESET + "6 " + C_SHELF + "║\n" + RESET +
                                       C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6" + RESET + C_SHELF + "│" + RESET + "\u001b[42m9" + RESET + C_SHELF + "│" + RESET + "12" + C_SHELF + "║\n" + RESET +
                                       C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

            case 12 ->
                    System.out.println(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m3" + RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m5" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6 " + RESET + C_SHELF + "║\n" + RESET +
                                       C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET + "\u001B[42m1" + RESET + C_SHELF + "│" + RESET + "\u001b[42m2"+ RESET + C_SHELF + "│" + RESET + "\u001b[42m4" + RESET + C_SHELF + "│" + RESET + "\u001b[42m6" + RESET + C_SHELF + "│" + RESET + "\u001b[42m9" + RESET + C_SHELF + "│" + RESET + "\u001b[42m12" + RESET + C_SHELF + "║\n" + RESET +
                                       C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝\n" + RESET);

            default -> System.out.println("Something went wrong.");
        }
        System.out.println();*/
    }
    private void showChat() {
        client.showChat();
    }

    //COMMON GOALS
    public void showSharedGoals(String[] shareds){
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
    private String bgColor(Colors color){
        if (color.equals(Colors.LIGHTBLUE))
            return BG_PRIZE;
        else if (color.equals(Colors.BLUE))
            return BG_FRAME;
        else if (color.equals(Colors.PURPLE))
            return BG_PLANT;
        else if (color.equals(Colors.GREEN))
            return BG_CAT;
        else if (color.equals(Colors.WHITE))
            return BG_BOOK;
        else if (color.equals(Colors.YELLOW))
            return BG_TOY;
        else
            return null;
    }


    //OTHER
    public void showSelectedTiles(Tile[] tiles){
        System.out.println("Here you have your tiles picked: ");
        for(Tile tile : tiles){
            System.out.print(bgColor(tile.getColor()) + " " + T_BLACK + tile.getType().toString().toUpperCase().charAt(0) + " " + RESET +"\t");
        }
        System.out.println();
    }

    //GAME ENDING
    public void winnerPanel(String winner){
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

    public void receiveChat(String chat){
        System.out.println("\u001b[32m" + chat);
        System.out.println("------------------------------------------------------" + RESET);
    }

}