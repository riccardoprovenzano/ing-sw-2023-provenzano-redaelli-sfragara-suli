package Network;

import View.View;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;


public class ClientControllerSocket implements ClientController{
    private String nickname;
    private Socket socket = null;
    private DataInputStream input = null;
    private DataOutputStream out = null;
    private View view;

    public ClientControllerSocket(String address, int port){
        try {
            socket = new Socket(address, port);
            System.out.println("Connected");

            input = new DataInputStream(System.in);

            out = new DataOutputStream(
                    socket.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        try {
            String line = input.readLine();
            out.writeBytes(line);

            input.close();
            out.close();
            socket.close();
        }
        catch (IOException u) {
            System.out.println(u);
        }
    }
}
