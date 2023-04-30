package Network;

import Controller.Match;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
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
                System.out.println("Client accepted");
                listOfRemoteViewSocket.add(new RemoteViewSocket(controller, socket));
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
}
