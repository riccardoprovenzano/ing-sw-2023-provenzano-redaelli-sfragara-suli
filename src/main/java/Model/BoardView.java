package Model;

public class BoardView {
    private final int dim = 9;
    private Tile[][] spaces;
    public BoardView (Board board){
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
