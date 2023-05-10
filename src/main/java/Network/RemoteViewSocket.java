package Network;

import Controller.Match;
import Listener.ClientListener;
import Model.ModelView.BoardView;
import Model.ModelView.GameView;
import Model.ModelView.ShelfView;
import Model.Personal;
import Model.PointsType;
import Model.Token;

import javax.naming.InsufficientResourcesException;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.HashMap;


public class RemoteViewSocket extends Thread implements ClientListener
        {
    private Match controller;
    private Socket socket;
    private DataInputStream in = null;

    public RemoteViewSocket(Match controller, Socket socket) {
        this.controller = controller;
        this.socket = socket;
        this.start();
    }

    @Override
    public void run(){
        while(true){
            System.out.println("Waiting for client input...");
            try {
                in = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
                String line = "";
                line = in.readLine();
                System.out.println(line);

                System.out.println("Closing connection");

                // close connection
                socket.close();
                in.close();
                return;
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }


        }
    }


            @Override
            public void removeTiles(BoardView boardView) {

            }

            @Override
            public void newTurn(GameView gameView) {

            }

            @Override
            public void getNewSelectedTiles(GameView gameView) {

            }

            @Override
            public void insertInShelf(ShelfView shelfView) {

            }

            @Override
            public String getNickname() {
                return null;
            }

            @Override
            public void addPoints(int points) {

            }

            @Override
            public void addFinalPoints(int points, PointsType type) {

            }

            @Override
            public void youMadeNewGoal(Token t) {

            }

            @Override
            public void theyMadeNewGoal(Token t, String player) {

            }

            @Override
            public void sendPersonalGoal(Personal pGoal) {

            }

            @Override
            public void sendPersonalPoints(int personalPoints) {

            }

            @Override
            public void sendShared(String[] shareds) {

            }

            @Override
            public void theWinnerIs(String nickname) {

            }

            @Override
            public void updateToken(HashMap<String, Token> token) {

            }

            @Override
            public void newMessage() {

            }

            @Override
            public void receiveShelf(ShelfView shelfView, int np) {

            }

            @Override
            public void receiveException(String s, String nickname) {

            }
        }
