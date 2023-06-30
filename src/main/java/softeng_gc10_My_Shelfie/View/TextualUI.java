package softeng_gc10_My_Shelfie.View;

import softeng_gc10_My_Shelfie.Model.*;
import softeng_gc10_My_Shelfie.Model.Coordinate;
import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Network.ClientController;
import softeng_gc10_My_Shelfie.Network.ClientState;
import softeng_gc10_My_Shelfie.Network.FullGameException;

import java.io.IOException;
import java.rmi.NotBoundException;
import java.util.*;

public class TextualUI extends View {
    ClientController client;
    Scanner in;
    private boolean isGameOver;
    private static final String RESET = "\u001B[0m";
    private static final String BG_CAT = "\u001B[48;2;131;160;44m";
    private static final String TXT_CAT = "\u001B[38;2;76;83;30m";
    private static final String BG_TOY = "\u001B[48;2;215;159;36m";
    private static final String TXT_TOY = "\u001B[38;2;114;86;24m";
    private static final String BG_FRAME = "\u001B[48;2;39;95;144m";
    private static final String TXT_FRAME = "\u001B[38;2;5;54;78m";
    private static final String BG_PLANT = "\u001B[48;2;198;46;121m";
    private static final String TXT_PLANT = "\u001B[38;2;101;34;61m";
    private static final String BG_PRIZE = "\u001B[48;2;105;186;177m";
    private static final String TXT_PRIZE = "\u001B[38;2;56;92;93m";
    private static final String BG_BOOK = "\u001B[48;2;237;229;182m";
    private static final String TXT_BOOK = "\u001B[38;2;122;118;102m";
    private static final String BG_TOKEN = "\u001B[48;2;161;26;23m";
    private static final String C_SHELF = "\u001b[38;2;171;90;29m";


    /**
     * Constructor TextualUI creates a new TextualUI instance.
     */
    public TextualUI(ClientController client) {
        this.client = client;
        in = new Scanner(System.in);
        isGameOver = false;
    }

    //MENU's

    /**
     * Menu with basic commands
     */
    private void InitialMenu() {
        System.out.println("\u001b[1;4m" +
                "Commands" +
                RESET);
        System.out.println("\u001b[1m" +
                "-j" +
                RESET +
                ": Join existing game or Create new one.");
        System.out.print(">");
    }

    /**
     * Menu with in-game commands
     */
    public void gameMenu() {
        System.out.println("\u001b[1;4mCommands" + RESET);
        System.out.println("\u001b[1m-p [x,y,direction,num_of_tiles]" + RESET + ": Pick tiles from board.");
        System.out.println("\u001b[1m-i [tiles order][column]" + RESET + ": Insert tiles in your shelf.");
        System.out.println("\u001b[1m-a" + RESET + ": Show common goals achieved.");
        System.out.println("\u001b[1m-g" + RESET + ": Show common goals and their description.");
        System.out.println("\u001b[1m-s" + RESET + ": Show your current score.");
        System.out.println("\u001b[1m-c" + RESET + ": Show Chat");
        System.out.println("\u001b[1m-t [text message][player name(default : all)]" + RESET + ": Send a message");
        System.out.println("\u001b[1m-h" + RESET + ": Show full list of commands");
        System.out.println("\u001b[1m-e" + RESET + ": Exit");

        System.out.println('>');
    }

    /**
     * Game flow management, it runs the initial phase of the game (join, set nickname),
     * and the main phase (pick tiles, select order)
     */
    public void run() {
        boolean connected = false;
        boolean isServerReady = true;
        int numOfPlayer = 0;
        InitialMenu();
        String s;
        do {
            do {
                s = in.nextLine();
                if (!s.equals("-j"))
                    System.out.print(">");
            } while (!s.equals("-j"));
            clearScreen();
            try {

                connected = client.sendJoinRequest();
                if (!connected && isServerReady)
                    System.out.println("Waiting for creation of the game...\n" +
                            "Retry later");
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
        do {
            System.out.print('>');
            s = in.nextLine();
            if (s.isEmpty()) {
                System.out.println("Insert a nickname please: ");
            }
        } while (s.isEmpty());

        while (!client.setNickname(s)) {
            System.out.println("Nickname already used. Choose another one.");
            System.out.println("Insert nickname: ");

            do {
                System.out.print('>');
                s = in.nextLine();
                if (s.isEmpty()) {
                    System.out.println("Insert a nickname please: ");
                }
            } while (s.isEmpty());

        }

        if (client.iAmFirst()) {
            System.out.println("You're the first player. \n" +
                    "Please enter how many players will be");

            while (numOfPlayer < 2 || numOfPlayer > 4) {
                System.out.print('>');
                try {
                    s = in.nextLine();
                    numOfPlayer = Integer.parseInt(s);
                    if (numOfPlayer < 2 || numOfPlayer > 4) {
                        System.out.println("Please insert a number between 2 and 4: ");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please insert a number between 2 and 4: ");
                }
            }
            client.setupMatch(numOfPlayer);
            System.out.println("Waiting for the players...");
        }

        while (true) {
            System.out.print(">");
            s = in.nextLine();
            if (isGameOver) {
                System.out.println("The game is already over. Press -e to exit");
                do {
                    s = in.nextLine();
                    if (!s.equals("-e"))
                        System.out.print(">");
                } while (!s.equals("-e"));

                client.disconnect();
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
                            client.pickTiles(x, y, direction, num);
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
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Error in the format.");
                            System.out.print(">");
                        }
                    }
                    case "-a" -> {
                        showGoalsDone();
                        System.out.print(">");
                    }
                    case "-g" -> {
                        showSharedGoals(client.getSharedGoals());
                        System.out.print(">");
                    }
                    case "-s" -> {
                        showCurrentPoints();
                        System.out.print(">");
                    }
                    case "-c" -> {
                        requestChat();
                        System.out.print(">");
                    }
                    case "-t" -> {
                        String[] msg = s.split("]");
                        msg[0] = msg[0].substring(4);
                        if (msg.length == 2) {
                            msg[1] = msg[1].substring(1);
                            if (checkValidMessage(msg[1])) {
                                client.sendChatMessage(msg[0], msg[1]);
                                System.out.println("Message sent");
                            } else {
                                System.err.println("Nickname unavailable");
                            }
                        } else {
                            client.sendChatMessage(msg[0], null);
                            System.out.println("Message sent");
                        }
                        System.out.print(">");
                    }
                    case "-h" -> {
                        gameMenu();
                        System.out.print(">");
                    }
                    case "-e" -> client.disconnect();
                    default -> {
                        System.out.println("Command not found. Try again.");
                        System.out.print(">");
                    }
                }
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println();
            }
        }

    }


    /**
     * Screen management, it clears the screen and shows the updated scene of the game
     */
    public void updateScene() {
        clearScreen();
        showTitle();
        showBoard();
        printShelf(client.getShelf());
        System.out.println("Player in turn: \u001b[1;4m" + client.getCurrentTurn().toUpperCase() + RESET);
        smallMenu();
    }

    /**
     * Clears the screen
     */
    private void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else
                Runtime.getRuntime().exec("clear");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }


    /**
     * Title text of the game "My Shelfie"
     */
    private void showTitle() {
        System.out.println();
        String CDARK = "\u001B[38;2;88;36;0m";
        String CLIGHT = "\u001B[38;2;94;93;90m";
        String[] letterColor = new String[]{"\u001B[38;2;239;224;181m", "\u001B[38;2;241;224;178m", "\u001B[38;2;235;213;164m", "\u001B[38;2;226;201;147m", "\u001B[38;2;222;197;140m", "\u001B[38;2;212;184;121m"};
        String[] title = new String[]{"███╗░░░███╗██╗░░░██╗  ░██████╗██╗░░██╗███████╗██╗░░░░░███████╗██╗███████╗",
                "████╗░████║╚██╗░██╔╝  ██╔════╝██║░░██║██╔════╝██║░░░░░██╔════╝██║██╔════╝",
                "██╔████╔██║░╚████╔╝░  ╚█████╗░███████║█████╗░░██║░░░░░█████╗░░██║█████╗░░",
                "██║╚██╔╝██║░░╚██╔╝░░  ░╚═══██╗██╔══██║██╔══╝░░██║░░░░░██╔══╝░░██║██╔══╝░░",
                "██║░╚═╝░██║░░░██║░░░  ██████╔╝██║░░██║███████╗███████╗██║░░░░░██║███████╗",
                "╚═╝░░░░░╚═╝░░░╚═╝░░░  ╚═════╝░╚═╝░░╚═╝╚══════╝╚══════╝╚═╝░░░░░╚═╝╚══════╝"
        };
        for (int i = 0; i < title.length; i++) {
            for (int j = 0; j < title[i].length(); j++) {
                if (title[i].charAt(j) == '█')
                    System.out.print(letterColor[i] + title[i].charAt(j) + RESET);
                else if (title[i].charAt(j) == '░')
                    System.out.print(CLIGHT + title[i].charAt(j) + RESET);
                else if (title[i].charAt(j) == ' ')
                    System.out.print(title[i].charAt(j));
                else
                    System.out.print(CDARK + title[i].charAt(j) + RESET);
            }
            System.out.println();
        }
        System.out.println(letterColor[5] + "--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--" + RESET);
    }

    /**
     * Shorter version of the main game menu
     */
    private void smallMenu() {
        System.out.println("\u001b[1;4mCommands" + RESET);
        System.out.println("\u001b[1m-p [x,y,direction,num_of_tiles]" + RESET + ": Pick tiles from board.");
        System.out.println("\u001b[1m-i [tiles order][column]" + RESET + ": Insert tiles in your shelf.");
        System.out.println("\u001b[1m-c" + RESET + ": Show chat");
        System.out.println("\u001b[1m-t [text message][player name(default : all)]" + RESET + ": Send message");
        System.out.println("\u001b[1m-h" + RESET + ": Show list of commands");
        System.out.println("\u001b[1m-e" + RESET + ": Exit");
    }

    /**
     * Command in order to show the board and common goals on the scene
     */
    private void showBoard() {
        //BOARD PRINT
        if (client.getBoard() == null)
            return;

        //TOKEN
        String[][] sharedGoals = new String[12][2];
        int n = 0;
        for (Map.Entry<String[], Token> token : client.getTokenInGame().entrySet()) {
            for (int i = 0; i < 11; i++) {
                if (i < 10)
                    sharedGoals[i][n] = token.getKey()[i];
                else
                    sharedGoals[i][n] = token.getKey()[i - 1];
            }
            if (token.getValue() != null) {
                sharedGoals[10][n] = "         ║" + BG_TOKEN + " " + token.getValue().getPoint() + " " + RESET + "║         ";
            } else {
                sharedGoals[10][n] = "         ║   ║         ";
            }
            n++;
        }

        System.out.print("╔ y 0  1  2  3  4  5  6  7  8 ");
        System.out.print("               ");
        for (int k = 0; k < 2; k++) {
            System.out.print(sharedGoals[0][k] + "   ");
        }
        System.out.print("\nx                             ");
        System.out.print("               ");
        for (int k = 0; k < 2; k++) {
            System.out.print(sharedGoals[1][k] + "   ");
        }
        System.out.println();
        Tile[][] spaces = client.getBoard().getMatrix();
        boolean endPointGot = false;
        for (int i = 0; i < 9; i++) {
            System.out.print(i + "  ");
            for (int j = 0; j < 9; j++) {
                if (spaces[i][j] != null) {
                    if (spaces[i][j].isSettable())
                        System.out.print(bgColor(spaces[i][j].getColor()) + txtColor(spaces[i][j].getColor()) + ' ' + spaces[i][j].getType().toString().toUpperCase().charAt(0) + ' ' + RESET);
                    else {
                        if (i == 8 && j == 8) {
                            if (client.getBoard().getEndPoint() != null){
                                System.out.print("\u001b[45m " + client.getBoard().getEndPoint().getPoint() + " \u001b[0;0m");
                            }
                            else{
                                endPointGot = true;
                                System.out.print("   ");
                            }
                        } else
                            System.out.print("   ");
                    }
                } else
                    System.out.print(" O ");
            }
            System.out.print("               ");

            for (int j = 0; j < 2; j++) {
                if (i == 8) {
                    System.out.print(sharedGoals[i + 2][j] + "   ");
                } else
                    System.out.print(sharedGoals[i + 2][j] + "   ");
            }
            System.out.println();
        }
        System.out.print("                                                      ╚═══╝                     ╚═══╝");
        System.out.println();

        if(endPointGot) {
            for(ShelfView sv: client.getShelf()){
                if(sv.getEndPoint() != null)
                    System.out.println("\u001b[35;4m" + sv.getNickname() + "\u001B[0m\u001b[35m got the end point!\u001B[0m");
            }
        }
    }

    /**
     * Command to show all the shelves view on the screen
     *
     * @param shelfView list of all the shelves of all players
     */
    private void printShelf(List<ShelfView> shelfView) {
        Tile[][] grill = new Tile[6][5];
        int personalPoints = client.getPersonalPoints();

        for (Coordinate coord : client.getPGoal().getPattern().keySet()) {
            grill[coord.x()][coord.y()] = new Tile(client.getPGoal().getPattern().get(coord), "");
        }

        if (shelfView.isEmpty()) {
            System.out.println("Shelves not received");
            return;
        }

        //Name printing

        System.out.print("      PERSONAL GOAL    ");

        for (ShelfView s : shelfView) {
            int a = (21 - s.getNickname().length()) / 2;
            int b = 21 - (s.getNickname().length() + a);
            StringBuilder aSpace = new StringBuilder();
            StringBuilder bSpace = new StringBuilder();
            aSpace.append(" ".repeat(Math.max(0, a)));
            bSpace.append(" ".repeat(Math.max(0, b)));

            if (s.getNickname().equals(client.getCurrentTurn())) {
                System.out.print(aSpace + "\u001b[1;4m" + s.getNickname() + "\u001b[0m" + bSpace);
            } else {
                System.out.print(aSpace + s.getNickname() + bSpace);
            }
            System.out.print("  ");
        }

        System.out.println();

        System.out.print("                          ");

        for (ShelfView s : shelfView) {
            int i = 0;
            if (s.getSharedTokens() != null && !s.getSharedTokens().isEmpty()) {
                for (Token t : s.getSharedTokens()) {
                    System.out.print("\u001b[30;41m " + t.getPoint() + " \u001b[0m  ");
                    i++;
                }
                if (i == 1) {
                    System.out.print("   ");
                }
                if (s.getEndPoint() != null) {
                    System.out.print("\u001b[30;45m " + s.getEndPoint().getPoint() + " \u001b[0m");
                } else {
                    System.out.print("   ");
                }
                System.out.print("          ");
            } else {
                System.out.print("                       ");
            }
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
                    System.out.print(C_SHELF + "║" + bgColor(grill[i][k].getColor()) + " " + txtColor(grill[i][k].getColor()) + grill[i][k].getType().toString().toUpperCase().charAt(0) + " " + RESET);
                } else
                    System.out.print(C_SHELF + "║   " + RESET);

            }
            System.out.print(C_SHELF + "║  " + RESET);
            for (ShelfView s : shelfView) {
                for (int j = 0; j < 5; j++) {
                    if (s.getGrill()[i][j] != null) {
                        System.out.print(C_SHELF + "║" + RESET + bgColor(s.getGrill()[i][j].getColor()) + txtColor(s.getGrill()[i][j].getColor()) + " " + s.getGrill()[i][j].getType().toString().toUpperCase().charAt(0) + " " + RESET);
                    } else
                        System.out.print(C_SHELF + "║   " + RESET);
                }
                System.out.print(C_SHELF + "║  " + RESET);
            }

            System.out.println();

            if (i < 5) {
                System.out.print(C_SHELF + "╠═══╬═══╬═══╬═══╬═══╣  " + RESET);
                for (ShelfView ignored : shelfView) {
                    System.out.print(C_SHELF + "╠═══╬═══╬═══╬═══╬═══╣  " + RESET);
                }
                System.out.println();
            } else {
                System.out.print(C_SHELF + "╠═══╩═══╩═══╩═══╩═══╣  " + RESET);
                for (ShelfView ignored : shelfView) {
                    System.out.print(C_SHELF + "╠═══╩═══╩═══╩═══╩═══╣  " + RESET);
                }
                System.out.println();
                System.out.print(C_SHELF + "╠══════╦═╦═╦═╦═╦═╦══╣  " + RESET);
                for (ShelfView ignored : shelfView) {
                    System.out.print(C_SHELF + "╚═══════════════════╝  " + RESET);
                }
                System.out.println();
                showPersonalPoints(personalPoints);
                System.out.println();
            }
        }
    }

    /**
     * Command used to show the number of points that the player currently have
     *
     * @param personalPoints number of points
     */
    private void showPersonalPoints(int personalPoints) {
        int[] personalTiles = {0, 1, 2, 4, 6, 9, 12};
        int index = 0;
        for (int g = 0; g < personalTiles.length; g++) {
            if (personalTiles[g] == personalPoints)
                index = g;
        }
        System.out.print(C_SHELF + "╠" + RESET + "NTILES" + C_SHELF + "╣" + RESET);

        for (int i = 1; i < personalTiles.length; i++) {
            if (i <= index) {
                System.out.print("\u001B[42m");
                if (i == 6)
                    System.out.print(" " + i + RESET);
                else
                    System.out.print(i + RESET);
            } else {
                if (i == 6)
                    System.out.print(" " + i);
                else
                    System.out.print(i);
            }

            if (i != 6)
                System.out.print(C_SHELF + "│" + RESET);
            else
                System.out.print(C_SHELF + "║  \n" + RESET);
        }

        System.out.print(C_SHELF + "╠" + RESET + "POINTS" + C_SHELF + "╣" + RESET);
        for (int i = 1; i < personalTiles.length; i++) {
            if (i <= index)
                System.out.print("\u001B[42m" + personalTiles[i] + RESET);
            else
                System.out.print(personalTiles[i]);
            if (i != 6)
                System.out.print(C_SHELF + "│" + RESET);
            else
                System.out.print(C_SHELF + "║  \n" + RESET);
        }

        System.out.println(C_SHELF + "╚══════╩═╩═╩═╩═╩═╩══╝" + RESET);
    }

    /**
     * On screen text, notifies to the player a new message from the chat
     */
    public void receiveNewMessage() {
        System.out.println("\u001B[32m You received a new message \u001B[0m");
    }

    /**
     * Command used to show on screen all the text messages sent and received
     *
     * @param chat messages
     */
    public void showChat(String chat) {
        System.out.println(chat);
    }

    /**
     * Command used to retrieve the chat from the client state
     */
    private void requestChat() {
        client.showChat();
    }

    /**
     * Command used to print on the screen all the common goals
     *
     * @param shareds Array of string containing name and description of the common goals
     */
    private void showSharedGoals(String[] shareds) {
        for (String s : shareds) {
            System.out.println(s);
        }
    }

    /**
     * Command used to show all the goals currently done from the player
     */
    private void showGoalsDone() {
        ArrayList<Token> achievement = client.getGoalsDone();
        System.out.println("Your goals done are: ");
        for (Token token : achievement) {
            System.out.println("- " + token.getTokenType() + " : with " + token.getPoint() + " points");
        }
    }

    /**
     * Command used to show all the points that the player currently have
     */
    private void showCurrentPoints() {
        System.out.println("Your current points are: " + client.getCurrentPoints());
    }

    public void showPoints(int points) {
        System.out.println("Your current points are: " + points + "\n");
    }

    /**
     * Command used to show the final points gained at the end of the game, and the total amount of points
     *
     * @param additionalPoints final points
     * @param type             type of points gained at the end of the game
     * @param totalPoints      total amount of points
     */
    public void showFinalPoints(int additionalPoints, PointsType type, int totalPoints) {
        if (type.equals(PointsType.ADJACENT))
            System.out.println("You achieved " + additionalPoints + " points thanks to adjacent tiles in your shelf");
        else if (type.equals(PointsType.PERSONAL))
            System.out.println("You achieved " + additionalPoints + " points thanks to your personal goal");
        else if (type.equals(PointsType.COMPLETESHELF))
            System.out.println("Congratulation, you got 1 bonus point for first finishing the shelf!");
        showPoints(totalPoints);
    }

    /**
     * Tells the user that someone else took the token
     *
     * @param newToken Token lost
     * @param player   Player that achieved
     */
    @Override
    public void lostToken(Token newToken, String player) {
        System.out.println(player + " made this common goal: " + newToken.getTokenType());
    }


    /**
     * util colors
     *
     * @param color associated to tile type
     * @return color selected
     */
    private String bgColor(Colors color) {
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

    /**
     * text colors
     *
     * @param color color associated
     * @return color selected
     */
    private String txtColor(Colors color) {
        if (color.equals(Colors.LIGHTBLUE))
            return TXT_PRIZE;
        else if (color.equals(Colors.BLUE))
            return TXT_FRAME;
        else if (color.equals(Colors.PURPLE))
            return TXT_PLANT;
        else if (color.equals(Colors.GREEN))
            return TXT_CAT;
        else if (color.equals(Colors.WHITE))
            return TXT_BOOK;
        else if (color.equals(Colors.YELLOW))
            return TXT_TOY;
        else
            return null;
    }


    /**
     * Show the tiles selected from the user
     *
     * @param tiles Array of tiles selected from the user
     */
    public void showSelectedTiles(Tile[] tiles) {
        System.out.println("Here you have your tiles picked: ");
        for (Tile tile : tiles) {
            System.out.print(bgColor(tile.getColor()) + " " + txtColor(tile.getColor()) + tile.getType().toString().toUpperCase().charAt(0) + " " + RESET + "\t");
        }
        System.out.println();
    }


    /**
     * Prints the warning in case of "Unavailable Service"
     */
    private void printUnavailableService() {
        System.out.println("Unavailable Service.");
    }

    /**
     * Prints on screen the exception
     *
     * @param s        Error text
     * @param nickname nickname of the player that made an error
     */
    public void showException(String s, String nickname) {
        if (nickname.equals(client.getNickname())) {
            System.err.println(s);
            client.resetState(client.getState());
        } else {
            System.err.println(nickname + " made an error.");
        }
    }

    /**
     * Print on screen the disconnection of a player
     */
    @Override
    public void notifyDisconnection() {
        System.err.println("Someone disconnected. Game over.");
    }

    /**
     * Print on screen the leaderboard at the end of the game
     *
     * @param classification ordered map of nickname - points received
     */
    @Override
    public void showClassification(LinkedHashMap<String, Integer> classification) {
        clearScreen();
        int i = 0;
        Map.Entry<String, Integer> firstPlace = classification.entrySet().iterator().next();
        if (firstPlace.getKey().equals(client.getNickname())) {
            System.out.println("\u001B[38;2;56;173;29m");
            System.out.println("""
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░██░░██████░░██░░░░██░░░░░██░░░░░██░░██████░░███░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░██░░██░░░░██░██░░░░██░░░░░██░░░░░██░██░░░░██░████░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░████░░░██░░░░██░██░░░░██░░░░░██░░█░░██░██░░░░██░██░██░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░██░░░░██░██░░░░██░░░░░██░███░██░██░░░░██░██░░██░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░░██████░░░██████░░░░░░░███░███░░░██████░░██░░░████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░""");
        } else {
            System.out.println("\u001B[38;2;212;46;34m");
            System.out.println("""
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░██░░██████░░██░░░░██░░░░░██░░░░░░░██████░░███████░████████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░██░░██░░░░██░██░░░░██░░░░░██░░░░░░██░░░░██░██░░░░░░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░\s
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░████░░░██░░░░██░██░░░░██░░░░░██░░░░░░██░░░░██░███████░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░\s
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░██░░░░██░██░░░░██░░░░░██░░░░░░██░░░░██░░░░░░██░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░\s
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░░██████░░░██████░░░░░░███████░░██████░░███████░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                    ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░""");
        }
        System.out.println("""
                ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░<>-LEADERBOARD-<>░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░-<>--<>--<>-░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░""");
        List<String> positions = new ArrayList<>();
        int maxLength = classification.keySet().stream()
                .mapToInt(String::length)
                .max()
                .orElse(0);
        for (Map.Entry<String, Integer> c : classification.entrySet()) {
            i++;
            int spaces = (maxLength - c.getKey().length())+3;
            positions.add(i + "°  " + c.getKey().toUpperCase() + (" ".repeat(Math.max(0,spaces)) + (c.getValue() > 9 ? "" : " ") + c.getValue()));
        }
        int bDecor = (128 - positions.get(0).length())/2;
        int aDecor = ((positions.get(0).length()%2==0) ? bDecor : bDecor++);
        for(String s: positions){
            System.out.println(("░".repeat(Math.max(0,aDecor)) + s + ("░".repeat(Math.max(0,bDecor)))));
        }
        System.out.println("""
                ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
                \u001B[0m""");
        isGameOver = true;
    }

    /**
     * Used to check if the message we are sending, is directed to a current player
     *
     * @param nicknameToValid nickname of the player the message is directed to
     * @return true if the player exists, false otherwise
     */
    private boolean checkValidMessage(String nicknameToValid) {
        String[] playersNickname = client.getAllNicknames();
        for (String nickname : playersNickname) {
            if (nickname.equals(nicknameToValid) && !nickname.equals(client.getNickname()))
                return true;
        }
        return false;
    }
}