package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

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
