package Network.Messages;

import Network.RemoteViewSocket;

public class ChooseOrderMessage extends Message{
    private int column;
    private int[] listOfIndex;

    public ChooseOrderMessage(int column, int[] listOfIndex){
        this.column = column;
        this.listOfIndex = listOfIndex;
    }

    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.selectedOrder(column, listOfIndex);
    }
}
