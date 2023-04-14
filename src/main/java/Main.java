import Controller.Match;
import Model.*;
import Network.Client;
import Network.RemoteView;

import javax.naming.InsufficientResourcesException;

public class Main {
    Match controller;
    public static void main(String[] args) throws InsufficientResourcesException {
        Game model = new Game();

        Match controller = new Match(model);
        RemoteView remoteView = new RemoteView(controller);
        controller.setupMatch(1);

        Client client = new Client(remoteView);
        remoteView.setClient(client);

        client.start();
    }

}