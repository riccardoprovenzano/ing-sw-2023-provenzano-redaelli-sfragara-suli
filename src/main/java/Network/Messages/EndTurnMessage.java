package Network.Messages;

import Network.RemoteViewSocket;

public class EndTurnMessage extends Message{

    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.endTurn();
    }
}
