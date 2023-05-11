package Network.Messages;

import Network.RemoteViewSocket;

public class SetupGameMessage extends Message{
    private int numOfPlayers;

    public SetupGameMessage(int numOfPlayers) {
        super();
        this.numOfPlayers = numOfPlayers;
    }

    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.setupMatch(numOfPlayers);
    }
}
