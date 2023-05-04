package Network;

import Controller.Match;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;


public class RemoteViewSocket extends Thread
        //implements ClientListener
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


}
