package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class NewChatMessage extends Message{
    String s;
    /**
     * Class constructors
     * @param s string
     */
    public NewChatMessage(String s){
        this.s = s;
    }

    /**
     * Send to client a new chat message
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.notifyNewMessage(s);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
