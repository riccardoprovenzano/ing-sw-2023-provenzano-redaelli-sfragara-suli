package Network.Messages;

import Model.PointsType;
import Network.Client;

import java.rmi.RemoteException;

public class FinalPointsMessage extends Message{
    private int points;
    private PointsType type;
    public FinalPointsMessage(int points, PointsType type){
        this.points = points;
        this.type = type;

    }

    @Override
    public void execute(Client client) {
        try {
            client.receiveFinalPoints(points,type);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
