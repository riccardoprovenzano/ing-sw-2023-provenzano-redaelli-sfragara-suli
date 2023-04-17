import Controller.Match;
import Model.Game;
import Network.Server;
import Network.ServerImpl;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class AppServer {
    public static void main(String[] args) throws RemoteException {
        Game model = new Game();
        Match controller = new Match(model);
        controller.setupMatch(1);
        Server server = new ServerImpl(controller);
        Registry registry = LocateRegistry.getRegistry();
        registry.rebind("server", server);
    }
}


//fare setupMatch quando il primo client si collega
//nel caso separare richiesta accettazione server con inserimento nickname