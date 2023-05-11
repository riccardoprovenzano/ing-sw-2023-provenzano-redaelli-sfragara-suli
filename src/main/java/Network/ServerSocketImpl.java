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


                ObjectOutputStream out = new ObjectOutputStream(new DataOutputStream(socket.getOutputStream()));
                boolean locked = controller.isLocked();
                boolean connected = controller.isGameCreated() || !locked;
                if(connected) {
                    System.out.println("Client accepted");
                    listOfRemoteViewSocket.add(new RemoteViewSocket(controller, socket, out));
                    out.writeInt(1); //player succesfully connected
                } else if (locked) {
                    out.writeInt(0); //server locked, someone else is creating the game
                }
                else
                    out.writeInt(-1); //Game is full

                out.flush();

            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
}
