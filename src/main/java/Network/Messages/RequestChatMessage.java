package Network.Messages;

import Network.RemoteViewSocket;

public class RequestChatMessage extends Message{
    private String msg;

    public RequestChatMessage(String msg){
        this.msg = msg;
    }
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.receiveChatMessage(msg);
    }
}
