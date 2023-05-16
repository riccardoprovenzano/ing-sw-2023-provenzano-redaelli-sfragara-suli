import Network.ClientControllerRMI;
import Network.ClientControllerSocket;
import View.ViewType;

import java.rmi.RemoteException;
import java.util.Scanner;

public class AppClient {
    public static void main(String[] args) throws RemoteException {
        Scanner in = new Scanner(System.in);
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
                \u001b[1;4mChoose your connection\u001b[0m:
                \u001b[1m1\u001b[0m: RMI
                \u001b[1m2\u001b[0m: Socket""");
        System.out.print('>');
        String s = in.nextLine();
        if(s.equals("1")){
            new ClientControllerRMI(ViewType.CLI, null);
        }

        else if(s.equals("2"))
            new ClientControllerSocket("localhost",5000);
        else
            new ClientControllerRMI(ViewType.CLI,null);
    }

}
