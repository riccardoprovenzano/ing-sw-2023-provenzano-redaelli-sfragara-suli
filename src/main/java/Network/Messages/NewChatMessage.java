package Network.Messages;

import Network.Client;

import java.rmi.RemoteException;

public class NewChatMessage extends Message{
    @Override
    public void execute(Client client) {
        try {
            client.notifyNewMessage();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
