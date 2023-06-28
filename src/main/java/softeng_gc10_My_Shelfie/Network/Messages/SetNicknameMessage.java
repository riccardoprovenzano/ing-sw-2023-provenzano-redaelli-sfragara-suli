package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

public class SetNicknameMessage extends Message{
    private final String nickname;

    /**
     * Class constructors
     * @param nickname string
     */
    public SetNicknameMessage(String nickname){
        super();
        this.nickname = nickname;
    }

    /**
     * Forward the set nickname request to Server
     * @param remoteView Remote View
     */
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.setNickname(nickname);
    }
}
