package softeng_gc10_My_Shelfie;

import softeng_gc10_My_Shelfie.Network.ClientControllerRMI;
import softeng_gc10_My_Shelfie.Network.ClientControllerSocket;
import softeng_gc10_My_Shelfie.View.ViewType;

import java.rmi.RemoteException;
import java.util.Scanner;

public class AppClient {
    /**
     * Print my shelfie title and ask for connection type and IP address
     * @param args main arguments
     * @throws RemoteException exception that can be thrown by "new ClientControllerRMI()" or "new ClientControllerSocket()"
     */
    public static void main(String[] args) throws RemoteException {
        Scanner in = new Scanner(System.in);
        String RESET = "\u001B[0m";
        String CLIGHT = "\u001B[38;2;94;93;90m";
        String CDARK = "\u001B[38;2;88;36;0m";
        String[] letterColor = new String[]{"\u001B[38;2;239;224;181m","\u001B[38;2;241;224;178m","\u001B[38;2;235;213;164m","\u001B[38;2;226;201;147m","\u001B[38;2;222;197;140m","\u001B[38;2;212;184;121m"};
        String[] title = new String[]{"███╗░░░███╗██╗░░░██╗  ░██████╗██╗░░██╗███████╗██╗░░░░░███████╗██╗███████╗",
                                      "████╗░████║╚██╗░██╔╝  ██╔════╝██║░░██║██╔════╝██║░░░░░██╔════╝██║██╔════╝",
                                      "██╔████╔██║░╚████╔╝░  ╚█████╗░███████║█████╗░░██║░░░░░█████╗░░██║█████╗░░",
                                      "██║╚██╔╝██║░░╚██╔╝░░  ░╚═══██╗██╔══██║██╔══╝░░██║░░░░░██╔══╝░░██║██╔══╝░░",
                                      "██║░╚═╝░██║░░░██║░░░  ██████╔╝██║░░██║███████╗███████╗██║░░░░░██║███████╗",
                                      "╚═╝░░░░░╚═╝░░░╚═╝░░░  ╚═════╝░╚═╝░░╚═╝╚══════╝╚══════╝╚═╝░░░░░╚═╝╚══════╝"
        };
        for (int i=0;i<title.length;i++) {
            for (int j = 0; j < title[i].length(); j++) {
                if (title[i].charAt(j) == '█')
                    System.out.print(letterColor[i] + title[i].charAt(j) + RESET);
                else if (title[i].charAt(j) == '░')
                    System.out.print(CLIGHT + title[i].charAt(j) + RESET);
                else if (title[i].charAt(j) == ' ')
                    System.out.print(title[i].charAt(j));
                else
                    System.out.print(CDARK + title[i].charAt(j) + RESET);
            }
            System.out.println();
        }
        String s;
        do {
            System.out.println(letterColor[5] + "--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--<>--" + RESET);
            System.out.println("""
                \u001b[1;4mChoose your connection\u001b[0m:
                \u001b[1m1\u001b[0m: RMI
                \u001b[1m2\u001b[0m: Socket""");
            System.out.print('>');
            s = in.nextLine();
        } while(!s.equals("1") && !s.equals("2"));

        System.out.println("Insert server's ip address");
        String ip = in.nextLine();
        if(s.equals("1")){
            new ClientControllerRMI(ViewType.CLI,null, ip);
        }
        else
            new ClientControllerSocket(ip,5000, ViewType.CLI, null);

    }

}
