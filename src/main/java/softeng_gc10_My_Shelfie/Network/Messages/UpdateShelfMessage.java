package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Network.Client;

import java.io.IOException;

public class UpdateShelfMessage extends Message{
    private final ShelfView shelfView;

    /**
     * Class constructors
     * @param shelfView ShelfView
     */
    public UpdateShelfMessage(ShelfView shelfView){
        this.shelfView = shelfView;
    }

    /**
     * Send to client the updated shelf
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveUpdatedShelf(shelfView);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
