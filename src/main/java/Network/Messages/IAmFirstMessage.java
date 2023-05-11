package Network.Messages;

import Network.Client;
import Network.RemoteViewSocket;


public class IAmFirstMessage extends Message{
    private String nickname;
    public IAmFirstMessage(String nickname){
        this.nickname = nickname;
    }

    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.areYouFirst(nickname);
    }
}
