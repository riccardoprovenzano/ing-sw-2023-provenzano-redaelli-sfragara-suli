package Network.Messages;

import Model.ModelView.GameView;
import Network.Client;

import java.rmi.RemoteException;

public class NewTurnMessage extends Message{
    private GameView gameView;

    public NewTurnMessage(GameView gameView){
        this.gameView = gameView;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receiveCurrentTurn(gameView);
            System.out.println("L'ho letto");
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
