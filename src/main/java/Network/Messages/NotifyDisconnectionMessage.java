package Network.Messages;

import Network.Client;

import java.rmi.RemoteException;

public class NotifyDisconnectionMessage extends Message{

    @Override
    public void execute(Client client) {
        try {
            client.notifyDisconnection();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
