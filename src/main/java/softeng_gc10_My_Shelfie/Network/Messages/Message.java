package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.Client;
import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

import java.io.Serializable;

/**
 * General message for communication via Socket between Server and Client
 */
public abstract class Message implements Serializable {
    public void execute(Client client){

    }
    public void execute(RemoteViewSocket remoteView){

    }

}
