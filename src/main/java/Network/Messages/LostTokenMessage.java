package Network.Messages;

import Model.Token;
import Network.Client;

import java.rmi.RemoteException;

public class LostTokenMessage extends Message{
    private Token t;
    private String player;
    public LostTokenMessage(Token t, String player){
        this.t = t;
        this.player = player;
    }

    @Override
    public void execute(Client client) {
        try {
            client.lostToken(t, player);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
