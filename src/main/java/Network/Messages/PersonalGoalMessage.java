package Network.Messages;

import Model.Personal;
import Network.Client;

import java.rmi.RemoteException;

public class PersonalGoalMessage extends Message{
    private Personal personal;

    public PersonalGoalMessage(Personal personal){
        this.personal = personal;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receivePersonalGoal(personal);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
