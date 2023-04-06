package Network.Messages;

import Controller.Events;

public class CreateLobby extends Message {
    private final int numOfPlayers;

    public CreateLobby(Events events, int numOfPlayers){
        super(events);
        this.numOfPlayers = numOfPlayers;
    }

    public int getNumOfPlayers(){
        return this.numOfPlayers;
    }
}
