package Network.Messages;

import Network.RemoteViewSocket;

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
