package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

public class ChooseOrderMessage extends Message{
    private final int column;
    private final int[] listOfIndex;

    /**
     * Class constructors
     * @param column int
     * @param listOfIndex array of int
     */
    public ChooseOrderMessage(int column, int[] listOfIndex){
        this.column = column;
        this.listOfIndex = listOfIndex;
    }

    /**
     * Send to Server the column and order of the tiles to be inserted in shelf
     * @param remoteView Remote View
     */
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.selectedOrder(column, listOfIndex);
    }
}
