package Network;

import Controller.Match;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class ServerSocketImpl {
    private Socket socket = null;
    private ServerSocket server = null;
    private Match controller;
    private List<RemoteViewSocket> listOfRemoteViewSocket;

    public ServerSocketImpl(Match controller, int port){
        listOfRemoteViewSocket = new ArrayList<>();
        this.controller = controller;
        try {
            server = new ServerSocket(port);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        while(true){
            try {
                System.out.println("Waiting for client");
                socket = server.accept();


                boolean locked = controller.isLocked();
                boolean connected = controller.isGameCreated() || !locked;
                if(connected) {
                    System.out.println("Client accepted");
                    //listOfRemoteViewSocket.add();
                    new RemoteViewSocket(controller, socket);
                     //player succesfully connected
                }

                /*else if (locked) {
                    out.writeInt(0); //server locked, someone else is creating the game
                }
                else
                    out.writeInt(-2); //Game is full


                 */

            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
}
