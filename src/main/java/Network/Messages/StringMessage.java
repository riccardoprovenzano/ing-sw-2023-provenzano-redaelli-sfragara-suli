package Network.Messages;

import Controller.Events;

public class StringMessage extends Message{
    private String message;

    public StringMessage(Events event, String message){
        super(event);
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
