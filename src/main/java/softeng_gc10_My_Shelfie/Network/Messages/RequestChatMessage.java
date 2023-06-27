package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

public class RequestChatMessage extends Message{
    private String msg;
    private String nickname;

    public RequestChatMessage(String msg, String nickname){
        this.msg = msg;
        this.nickname = nickname;
    }
    /**
     * Client send the message to Server
     */
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.receiveChatMessage(msg, nickname);
    }
}
