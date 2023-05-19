package Network.Messages;

import Network.Client;

import java.rmi.RemoteException;

public class PersonalPointsMessage extends Message{
    private int personalPoints;

    public PersonalPointsMessage(int personalPoints){
        this.personalPoints = personalPoints;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receivePersonalPoints(personalPoints);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
