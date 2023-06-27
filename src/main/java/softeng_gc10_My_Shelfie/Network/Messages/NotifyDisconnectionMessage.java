package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class NotifyDisconnectionMessage extends Message{

    /**
     * Notify to client that someone has disconnected
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.notifyDisconnection();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
