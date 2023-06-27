package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.PointsType;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class FinalPointsMessage extends Message{
    private int points;
    private PointsType type;
    public FinalPointsMessage(int points, PointsType type){
        this.points = points;
        this.type = type;

    }

    /**
     * Send to client the final points (PERSONAL, ADJACENT, COMPLETESHELF)
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveFinalPoints(points,type);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
