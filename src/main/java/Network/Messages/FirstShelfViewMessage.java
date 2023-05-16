package Network.Messages;

import Model.ModelView.ShelfView;
import Network.Client;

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
