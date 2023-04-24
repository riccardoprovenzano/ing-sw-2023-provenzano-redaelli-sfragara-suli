import Network.ClientController;
import java.rmi.RemoteException;

public class AppClient {
    public static void main(String[] args) throws RemoteException {
        ClientController client = new ClientController();
        Thread thread = new Thread(client);
        thread.start();
    }

}
