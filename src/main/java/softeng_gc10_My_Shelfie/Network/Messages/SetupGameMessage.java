package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

public class SetupGameMessage extends Message{
    private int numOfPlayers;

    public SetupGameMessage(int numOfPlayers) {
        super();
        this.numOfPlayers = numOfPlayers;
    }

    /**
     * Send to Server the num of players for creating the game
     * @param remoteView Server
     */
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.setupMatch(numOfPlayers);
    }
}
