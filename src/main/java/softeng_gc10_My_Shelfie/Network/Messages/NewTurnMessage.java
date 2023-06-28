package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.ModelView.GameView;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class NewTurnMessage extends Message{
    private final GameView gameView;

    /**
     * Class constructors
     * @param gameView GameView
     */
    public NewTurnMessage(GameView gameView){
        this.gameView = gameView;
    }

    /**
     * Send to client the current turn
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveCurrentTurn(gameView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
