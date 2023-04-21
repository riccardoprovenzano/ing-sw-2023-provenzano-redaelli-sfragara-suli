package org.example.View;

import Model.*;
import Network.ClientImpl;

import java.io.IOException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Scanner;

public class TextualUI extends View{
    ClientImpl client;
    Scanner in;
    public TextualUI(ClientImpl client){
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
        System.out.println("-b: show board");
    }


    public void pickTiles(){

    }

    public void run() throws RemoteException {
        String s;
        do{
            InitialMenu();
            s = in.nextLine();
        }while(!s.equals("-j"));
        client.sendJoinRequest();

        System.out.println("Insert nickname: ");
        s = in.nextLine();
        try {
            client.setNickname(s);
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



        while(true){
            GameMenu();
            s = in.nextLine();
            if(client.isMyTurn()){
                switch (s.substring(0,2)) {
                    case "-p":
                        int x = Integer.parseInt(String.valueOf(s.charAt(4)));
                        int y = Integer.parseInt(String.valueOf(s.charAt(6)));
                        char direction = s.charAt(8);
                        int num = Integer.parseInt(String.valueOf(s.charAt(10)));
                        client.pickTiles(x,y,direction,num);
                        break;
                    case "-i":
                        String indexes = s.substring(s.indexOf("[")+1 , s.indexOf("]"));
                        int column = Integer.parseInt(String.valueOf(s.charAt(s.indexOf("]")+2)));
                        String[] listOfStringIndex = indexes.split(",");
                        int[] listOfIndex = new int[listOfStringIndex.length];
                        for(int i=0; i<listOfIndex.length; i++){
                            listOfIndex[i] = Integer.parseInt(listOfStringIndex[i]);
                        }
                        try {
                            client.selectedOrder(column, listOfIndex);
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                        client.endTurn();
                        break;
                    case "-b":
                        showBoard();
                        break;

                }
            }
            else
                System.out.println("Is not your turn");

        }
    }

    @Override
    public void removeTiles(BoardView boardView) {
        client.setBoard(boardView);
        showBoard();
    }

    private void showBoard(){
        Tile[][] spaces = client.getBoard().getMatrix();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(spaces[i][j]!= null && spaces[i][j].isSettable())
                    System.out.print(i+","+j+" "+spaces[i][j].getType()+"\t");
                else
                    System.out.print("         \t");
            }
            System.out.println("");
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
        for(int i = 0; i < 6; i++){
            for(int j = 0; j < 5; j++){
                if(shelfView.getGrill()[i][j] != null)
                    System.out.print(i+ "," + j + " "+ shelfView.getGrill()[i][j].getType()+"\t");
                else
                    System.out.print("         \t");
            }
            System.out.println("");

        }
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
}




//controllare che posso fare una sola pop per turno