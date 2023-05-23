package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Client;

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
