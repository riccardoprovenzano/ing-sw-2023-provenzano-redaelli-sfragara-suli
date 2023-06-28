package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.Token;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class LostTokenMessage extends Message{
    private final Token t;
    private final String player;
    /**
     * Class constructors
     * @param t token
     * @param player string
     */
    public LostTokenMessage(Token t, String player){
        this.t = t;
        this.player = player;
    }

    /**
     * Notify to client who made the shared achievement and what token he picked
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.lostToken(t, player);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
