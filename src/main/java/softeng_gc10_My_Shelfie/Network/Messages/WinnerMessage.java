package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;
import java.util.LinkedHashMap;

public class WinnerMessage extends Message{
    private LinkedHashMap<String, Integer> classification;
    public WinnerMessage(LinkedHashMap<String, Integer> classification){
        this.classification = classification;
    }

    /**
     * Send to client the final leaderboard
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.notifyClassification(classification);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
