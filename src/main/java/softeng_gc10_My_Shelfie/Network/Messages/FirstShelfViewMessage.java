package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Network.Client;

import java.io.IOException;


public class FirstShelfViewMessage extends Message{
    ShelfView shelfView;
    int np;

    /**
     * Class constructors
     * @param shelfView ShelfView
     * @param np int
     */
    public FirstShelfViewMessage(ShelfView shelfView, int np){
        this.shelfView = shelfView;
        this.np = np;
    }

    /**
     * Send shelf at the beginning of the game for setting the visual structure
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveNewShelf(shelfView);
        }catch(IOException | InterruptedException e){
            e.printStackTrace();
        }
    }
}
