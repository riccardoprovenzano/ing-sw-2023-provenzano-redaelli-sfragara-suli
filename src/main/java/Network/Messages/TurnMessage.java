package Network.Messages;

import Network.RemoteViewSocket;

public class TurnMessage extends Message{
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.isNotMyTurn();
    }
}
