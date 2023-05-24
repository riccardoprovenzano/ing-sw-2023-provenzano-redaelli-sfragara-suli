package softeng_gc10_My_Shelfie.Network;

import softeng_gc10_My_Shelfie.Controller.Match;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class ServerSocketImpl {
    private Socket socket = null;
    private ServerSocket server = null;
    private Match controller;
    private List<RemoteViewSocket> listOfRemoteViewSocket;
    private ServerRMIImpl serverRMI;

    public ServerSocketImpl(Match controller, int port, ServerRMIImpl serverRMI){
        listOfRemoteViewSocket = new ArrayList<>();
        this.controller = controller;
        this.serverRMI = serverRMI;
        serverRMI.setServerSocket(this);
        try {
            server = new ServerSocket(port);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        while(true){
            try {
                socket = server.accept();

                //listOfRemoteViewSocket.add();
                new RemoteViewSocket(controller, socket, this);
                 //player succesfully connected

            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }
    public void close(){
        System.out.println("Someone disconnected");
        System.exit(1);
    }

    public void notifyServerRMI() {
        try {
            serverRMI.notifyAllClients(); //notifica tutti i clientRMI
        }catch (RemoteException e){
            e.printStackTrace();
        }
    }
}