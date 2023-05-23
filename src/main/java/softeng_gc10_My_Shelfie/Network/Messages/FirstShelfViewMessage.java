package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.ModelView.ShelfView;
import softeng_gc10_My_Shelfie.Network.Client;

import java.io.IOException;


public class FirstShelfViewMessage extends Message{
    ShelfView shelfView;
    int np;
    public FirstShelfViewMessage(ShelfView shelfView, int np){
        this.shelfView = shelfView;
        this.np = np;
    }

    @Override
    public void execute(Client client) {
        try {
            client.receiveNewShelf(shelfView, np);
        }catch(IOException e){
            e.printStackTrace();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
