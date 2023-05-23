package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;
import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

import java.rmi.RemoteException;

public class ShowChatMessage extends Message{
    String chat;
    public ShowChatMessage(){

    }

    public ShowChatMessage(String chat){
        this.chat = chat;
    }

    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.showChat();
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
