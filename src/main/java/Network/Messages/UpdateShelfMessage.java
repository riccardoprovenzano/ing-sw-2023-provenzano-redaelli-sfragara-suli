package Network.Messages;

import Model.ModelView.ShelfView;
import Network.Client;

import java.io.IOException;

public class UpdateShelfMessage extends Message{
    private ShelfView shelfView;

    public UpdateShelfMessage(ShelfView shelfView){
        this.shelfView = shelfView;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receiveUpdatedShelf(shelfView);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
