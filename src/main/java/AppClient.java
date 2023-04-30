import Network.ClientController;
import Network.ClientControllerRMI;
import Network.ClientControllerSocket;

import java.rmi.RemoteException;
import java.util.Scanner;

public class AppClient {
    public static void main(String[] args) throws RemoteException {
        Scanner in = new Scanner(System.in);
        ClientController client;
        System.out.println("""
                 __  __          _____  _            _   __  _      \s
                |  \\/  |        / ____|| |          | | / _|(_)     \s
                | \\  / | _   _ | (___  | |__    ___ | || |_  _   ___\s
                | |\\/| || | | | \\___ \\ | '_ \\  / _ \\| ||  _|| | / _ \\
                | |  | || |_| | ____) || | | ||  __/| || |  | ||  __/
                |_|  |_| \\__, ||_____/ |_| |_| \\___||_||_|  |_| \\___|
                          __/ |                                     \s
                         |___/                                      \s
                """);
        System.out.println("_______________________________________________________________________");
        System.out.println("""
                Which type of connection do you want to use?"
                1) RMI
                2) Socket
                """);
        String s = in.nextLine();
        if(s.equals("1"))
            client = new ClientControllerRMI();
        else if(s.equals("2"))
            client = new ClientControllerSocket("localhost",5000);
        else
            client = new ClientControllerRMI();
        Thread thread = new Thread(client);
        thread.start();
    }

}
