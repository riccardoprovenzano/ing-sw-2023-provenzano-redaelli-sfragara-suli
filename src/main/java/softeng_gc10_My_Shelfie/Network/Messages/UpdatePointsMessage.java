package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class UpdatePointsMessage extends Message{
    private final int points;

    /**
     * Class constructors
     * @param points int
     */
    public UpdatePointsMessage(int points){
        this.points = points;
    }

    /**
     * Send client the personal score
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receivePoints(points);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
