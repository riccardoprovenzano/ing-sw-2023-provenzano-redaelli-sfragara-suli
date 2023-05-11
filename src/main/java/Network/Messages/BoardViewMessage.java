package Network.Messages;

import Model.ModelView.BoardView;
import Network.Client;

import java.rmi.RemoteException;

public class BoardViewMessage extends Message{
    private BoardView boardView;

    public BoardViewMessage(BoardView boardView){
        this.boardView = boardView;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receiveBoard(boardView);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
