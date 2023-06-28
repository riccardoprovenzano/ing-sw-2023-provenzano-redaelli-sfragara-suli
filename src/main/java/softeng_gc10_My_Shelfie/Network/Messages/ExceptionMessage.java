package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;

import java.rmi.RemoteException;

public class ExceptionMessage extends Message{
    private String s;
    private String nickname;
    public ExceptionMessage(String s, String nickname){
        this.s = s;
        this.nickname = nickname;
    }

    /**
     * Notify an exception to client with a description and the nickname of who send a bad request
     * @param client Client
     */
    @Override
    public void execute(Client client) {
        try {
            client.receiveException(s, nickname);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
    }
}
