package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class SharedMessage extends Message{
    private final String[] shared;

    /**
     * Class constructors
     * @param shared array of string
     */
    public SharedMessage(String[] shared){
        this.shared = shared;
    }

    /**
     * Send to client shared Goals
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveSharedGoals(shared);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
