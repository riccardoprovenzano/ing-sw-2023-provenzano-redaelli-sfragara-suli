package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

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
