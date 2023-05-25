package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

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
