package Network.Messages;

import Network.Client;

import java.rmi.RemoteException;

public class UpdatePointsMessage extends Message{
    private int points;

    public UpdatePointsMessage(int points){
        this.points = points;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receivePoints(points);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
