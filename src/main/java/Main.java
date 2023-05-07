
import java.rmi.RemoteException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args ) throws RemoteException {
        System.out.println("Hi! Welcome to MyShelfie!\nWhat do you want to launch?");
        System.out.println("0. SERVER\n1. CLIENT (CLI INTERFACE)");
        System.out.println("\n>Type the number of the desired option!");
        System.out.print(">");
        Scanner scanner = new Scanner(System.in);
        int input = 0;
        try {
            input = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("Numeric format requested, application will now close...");
            System.exit(-1);
        }
        switch (input) {
            case 0 -> AppServer.main(null);
            case 1 -> AppClient.main(null);
            default -> System.err.println("Invalid argument, please run the executable again with one of these options:\n0.server\n1.client");
        }
    }
}