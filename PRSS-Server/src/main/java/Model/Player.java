package Model;

public class Player {
    private final int ROWS = 6;
    private final int COLUMNS = 5;
    private final String nickname;
    private final boolean firstPlayer;
    private int points;
    private final Shelf pShelf;
    private final Personal pGoal;

    public Player(String name, boolean first)
    {
        this.nickname = name;
        this.firstPlayer = first;
        this.points = 0;
        this.pShelf = new Shelf();
        this.pGoal = new Personal();
    }



    public int assign(Shelf toBeChecked) {
        int countNearBy = 0;
        int totPoints = 0;
        Tile[][] checkAdj = toBeChecked.getGrill();

        for(int k = ROWS-1; k > 0; k--){
            for(int n = 0;n < COLUMNS; n++){
                if(checkAdj[k][n]!= null)
                    countNearBy=countAdjacent(checkAdj,k,n,checkAdj[k][n].getType()) + 1;

                if (countNearBy >= 6)
                    totPoints += 8;
                else if (countNearBy == 5)
                    totPoints += 5;
                else if (countNearBy == 4)
                    totPoints += 3;
                else if (countNearBy == 3)
                    totPoints += 2;
                else
                    totPoints += 0;
            }
        }

        return totPoints;
    }

    public int countAdjacent(Tile[][] checkAdj, int i, int j,TileType type){
        int counter = 0;

            if (checkAdj[i][j] == checkAdj[i - 1][j]) {
                counter = countAdjacent(checkAdj, i - 1, j,type);
                counter++;
            }

            if (i>ROWS-1 && checkAdj[i][j] == checkAdj[i + 1][j]) {
                counter = countAdjacent(checkAdj, i + 1, j,type);
                counter++;
            }

            if (j>0 && checkAdj[i][j] == checkAdj[i][j - 1]) {
                counter = countAdjacent(checkAdj, i, j - 1,type);
                counter++;
            }

            if (j<COLUMNS-1 && checkAdj[i][j] == checkAdj[i][j + 1]) {
                counter = countAdjacent(checkAdj, i, j + 1,type);
                counter++;
            }

            checkAdj[i][j] = null;

        return counter;
    }



    public String getNickname()
    {
        return this.nickname;
    }

    public boolean getFirstPlayer()
    {
        return this.firstPlayer;
    }

    public Personal getPersonalGoal(){
        return this.pGoal;
    }

    public Shelf getPlayerShelf(){
        return this.pShelf;
    }

    public int getPoints() {
        return this.points;
    }

    public void addPoints(int p) {
        this.points = this.points+p;
    }

}

