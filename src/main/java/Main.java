import Controller.Match;
import Model.*;
import Network.Client;
import Network.RemoteView;

import javax.naming.InsufficientResourcesException;

public class Main {
    public static void main(String[] args) throws InsufficientResourcesException {
        Game model = new Game();
        Board board = new Board(1);
        board.setBag(new Bag());

        Match controller = new Match(model);
        RemoteView remoteView = new RemoteView(controller);
        board.addListener(remoteView);
        controller.setupMatch(1);

        Client client = new Client(remoteView);
        remoteView.setClient(client);


        client.start();
    }
}