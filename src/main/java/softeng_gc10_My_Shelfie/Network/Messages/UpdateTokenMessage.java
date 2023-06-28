package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;
import java.util.HashMap;

public class UpdateTokenMessage extends Message{
    private final HashMap<String[], Token> token;

    /**
     * Class constructors
     * @param token hashmap of array of strings and token
     */
    public UpdateTokenMessage(HashMap<String[], Token> token){
        this.token = token;
    }

    /**
     * Send to Client the token he achieved
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.updateToken(token);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
