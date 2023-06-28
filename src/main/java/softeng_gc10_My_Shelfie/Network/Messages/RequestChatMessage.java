package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

public class RequestChatMessage extends Message{
    private final String msg;
    private final String nickname;

    /**
     * Class constructors
     * @param msg string
     */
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
