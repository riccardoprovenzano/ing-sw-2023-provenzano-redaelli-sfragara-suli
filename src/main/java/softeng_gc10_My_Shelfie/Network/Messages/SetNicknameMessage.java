package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

public class SetNicknameMessage extends Message{
    private String nickname;
    public SetNicknameMessage(String nickname){
        super();
        this.nickname = nickname;
    }
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.setNickname(nickname);
    }
}
