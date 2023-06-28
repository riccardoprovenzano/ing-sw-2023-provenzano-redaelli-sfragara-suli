package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.ModelView.BoardView;
import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class BoardViewMessage extends Message{
    private final BoardView boardView;

    /**
     * Class constructors
     * @param boardView BoardView
     */
    public BoardViewMessage(BoardView boardView){
        this.boardView = boardView;
    }

    /**
     * Save in client the updated Board
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveBoard(boardView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
