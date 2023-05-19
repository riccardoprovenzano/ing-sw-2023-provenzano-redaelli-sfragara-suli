package Network.Messages;

import Network.Client;

import java.rmi.RemoteException;

public class WinnerMessage extends Message{
    private String nickname;
    public WinnerMessage(String nickname){
        this.nickname = nickname;
    }

    @Override
    public void execute(Client client) {
        try {
            client.theWinnerIs(nickname);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
