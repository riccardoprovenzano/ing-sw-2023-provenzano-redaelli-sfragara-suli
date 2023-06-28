package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class PersonalPointsMessage extends Message{
    private final int personalPoints;
    /**
     * Class constructors
     * @param personalPoints int
     */
    public PersonalPointsMessage(int personalPoints){
        this.personalPoints = personalPoints;
    }

    /**
     * Send to client his personal points
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receivePersonalPoints(personalPoints);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
