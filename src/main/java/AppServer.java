import Controller.Match;
import Model.Game;
import Network.ServerRMI;
import Network.ServerRMIImpl;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class AppServer {
    public static void main(String[] args) throws RemoteException {
        Game model = new Game();
        Match controller = new Match(model);
        ServerRMI serverRMI = new ServerRMIImpl(controller);
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("server", serverRMI);
    }
}


//fare setupMatch quando il primo client si collega
//nel caso separare richiesta accettazione server con inserimento nickname