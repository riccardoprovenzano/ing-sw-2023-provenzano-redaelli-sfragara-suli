import Controller.Match;
import Model.Game;
import Network.Server;
import Network.ServerRMIImpl;
import Network.ServerSocketImpl;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class AppServer {
    public static void main(String[] args) throws RemoteException {

        Game model = new Game();
        Match controller = new Match(model);


        Server serverRMI = new ServerRMIImpl(controller);
        Registry registry = LocateRegistry.createRegistry(1100);
        registry.rebind("server", serverRMI);

        ServerSocketImpl server = new ServerSocketImpl(controller, 5000);
    }
}
