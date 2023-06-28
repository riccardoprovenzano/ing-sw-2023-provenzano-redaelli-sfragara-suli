package softeng_gc10_My_Shelfie.Network.Messages;

import softeng_gc10_My_Shelfie.Model.Tile;
import softeng_gc10_My_Shelfie.Network.Client;
import softeng_gc10_My_Shelfie.Network.RemoteViewSocket;

import java.rmi.RemoteException;

public class PickTilesMessage extends Message{
    private int x, y, num;
    private char direction;
    private Tile[] tiles;

    /**
     * Class constructors
     * @param x int
     * @param y int
     * @param direction char
     * @param num int
     */
    public PickTilesMessage(int x, int y, char direction, int num){
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.num = num;
    }

    /**
     * Class constructors
     * @param tiles array of tiles
     */
    public PickTilesMessage(Tile[] tiles){
        this.tiles = tiles;
    }

    /**
     * Send to server the pick request from client
     * @param remoteView Remote View
     */
    @Override
    public void execute(RemoteViewSocket remoteView) {
        remoteView.pickTiles(this.x, this.y, this.direction, this.num);
    }

    /**
     * Send to client the actual tiles taken from the board
     * @param client Client
     */
    @Override
    public void execute(Client client) {
            try {
                client.receiveSelectedTiles(tiles);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
    }
}
