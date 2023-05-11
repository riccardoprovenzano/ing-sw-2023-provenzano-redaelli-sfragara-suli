package Network.Messages;

import Network.Client;

import java.rmi.RemoteException;

public class setFirstPlayerMessage extends Message{

    @Override
    public void execute(Client client) {
        try {
            client.setFirstPlayer();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
