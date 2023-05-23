package softeng_gc10_My_Shelfie.Network.Messages;
import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class AddTokenMessage extends Message {
    private Token t;

    public AddTokenMessage(Token t){
        this.t = t;
    }

    @Override
    public void execute(Client client) {
        try {
            client.addToken(t);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
