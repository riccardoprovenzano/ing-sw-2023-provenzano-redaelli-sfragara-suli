package Network.Messages;

import Controller.Events;

public class Message {
    private Events event;
    public Message(Events event){
        this.event = event;
    }

    public Events getEvent(){
        return event;
    }
}
