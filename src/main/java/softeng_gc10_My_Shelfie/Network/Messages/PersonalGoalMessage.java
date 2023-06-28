package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.Personal;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class PersonalGoalMessage extends Message{
    private final Personal personal;
    /**
     * Class constructors
     * @param personal Personal
     */
    public PersonalGoalMessage(Personal personal){
        this.personal = personal;
    }

    /**
     * Send to client his personal goal
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receivePersonalGoal(personal);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
