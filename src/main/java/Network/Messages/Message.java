package Network.Messages;

import Network.Client;
import Network.RemoteViewSocket;

import java.io.Serializable;

public abstract class Message implements Serializable {
    public void execute(Client client){

    }
    public void execute(RemoteViewSocket remoteView){

    }

}
