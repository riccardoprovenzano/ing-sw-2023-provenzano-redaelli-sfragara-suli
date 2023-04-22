import Network.ClientController;
import Network.Server;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class AppClient {
    public static void main(String[] args) throws RemoteException, NotBoundException {
        ClientController client = new ClientController();
        Thread thread = new Thread(client);
        thread.start();
    }

}
