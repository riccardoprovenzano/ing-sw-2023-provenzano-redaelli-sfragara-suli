package softeng_gc10_My_Shelfie;

import softeng_gc10_My_Shelfie.Controller.Match;
import softeng_gc10_My_Shelfie.Model.Game;
import softeng_gc10_My_Shelfie.Network.Server;
import softeng_gc10_My_Shelfie.Network.ServerRMIImpl;
import softeng_gc10_My_Shelfie.Network.ServerSocketImpl;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class AppServer {
    public static void main(String[] args) throws RemoteException {
        Scanner s = new Scanner(System.in);
        Game model = new Game();
        Match controller = new Match(model);


        Server serverRMI = new ServerRMIImpl(controller);

        //Thread per controllare ogni 2 secondi se un client si è disconnesso
        new Thread(() -> {
            try {
                serverRMI.disconnectedClient();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();
        System.out.println("Insert server's ip address");
        String ip = s.nextLine();
        System.setProperty("java.rmi.server.hostname", ip);
        Registry registry = LocateRegistry.createRegistry(1100);
        registry.rebind("server", serverRMI);

        ServerSocketImpl server = new ServerSocketImpl(controller, 5000, (ServerRMIImpl) serverRMI);
        System.out.println("Server started...");
    }
}
