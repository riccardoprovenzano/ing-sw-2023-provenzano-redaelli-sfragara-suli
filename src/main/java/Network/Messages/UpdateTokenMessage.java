package Network.Messages;

import Model.Token;
import Network.Client;

import java.rmi.RemoteException;
import java.util.HashMap;

public class UpdateTokenMessage extends Message{
    private HashMap<String[], Token> token;

    public UpdateTokenMessage(HashMap<String[], Token> token){
        this.token = token;
    }

    @Override
    public void execute(Client client) {
        try {
            client.updateToken(token);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
