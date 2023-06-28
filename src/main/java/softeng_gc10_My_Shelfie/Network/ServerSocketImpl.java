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

    /**
     * Creates a new ServerSocket on the specified port and stays on listening for a new connections.
     * For every accept() connection it creates a new RemoteViewSocket (Thread) that handles the specific connection.
     * Right after the server returns to listen for a new connection
     * @param controller controller reference
     * @param port socket port
     * @param serverRMI RMI server reference
     */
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
                listOfRemoteViewSocket.add(new RemoteViewSocket(controller, socket, this));
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * @return number of RemoteViewSocket created
     */
    public int getRMVSize(){
        if(listOfRemoteViewSocket != null)
            return listOfRemoteViewSocket.size();
        else
            return 0;
    }

    /**
     * Close the server after a disconnection
     */
    public void close(){
        System.out.println("Someone disconnected");
        System.exit(1);
    }

    /**
     * Notify all the RMI client the disconnection caused by a Socket Client
     */
    public void notifyServerRMI() {
        try {
            serverRMI.notifyAllClients(); //notify all RMI clients
        }catch (RemoteException e){
            e.printStackTrace();
        }
    }
}