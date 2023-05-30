package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;
import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

import java.rmi.RemoteException;

public class ShowChatMessage extends Message{
    String chat;
    String nickname;
    public ShowChatMessage(String nickname){
        this.nickname = nickname;
    }

    public ShowChatMessage(String chat, String additiveMessage){
        this.chat = chat;
    }

    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.showChat(nickname);
    }

    @Override
    public void execute(Client client) {
        try {
            client.sendChat(chat);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
