package Network.Messages;

import Network.Client;
import Network.RemoteViewSocket;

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
