package Model.ModelView;

import Model.Board;
import Model.Tile;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class BoardView implements Serializable {
    private final int dim = 9;
    private Tile[][] spaces;
    public BoardView (Board board) throws RemoteException {
        super();
        spaces = new Tile[dim][dim];
        for(int i=0; i<dim; i++){
            for(int j=0; j<dim; j++){
                spaces[i][j] = board.getTile(i,j);
            }
        }

    }

    public Tile[][] getMatrix(){
        return spaces;
    }
}
