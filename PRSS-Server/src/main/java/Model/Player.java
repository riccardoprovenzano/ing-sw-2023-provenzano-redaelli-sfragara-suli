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



    public int countAdjacent(Tile[][] checkAdj,int i,int j) {
        int countNearBy = 0;
        int totPoints = 0;
        for (; i > 0; i--) {
            for (; j < COLUMNS; j++) {

                if (checkAdj[i][j] != null) {

                    if (i > 0 && checkAdj[i][j] == checkAdj[i - 1][j]) {
                        countNearBy++;
                        checkAdj[i][j] = null;
                        countNearBy = countAdjacent(checkAdj, i - 1, j);
                    }

                    if (i < ROWS && checkAdj[i][j] == checkAdj[i + 1][j]) {
                        countNearBy++;
                        checkAdj[i][j] = null;
                        countNearBy = countAdjacent(checkAdj, i + 1, j);
                    }

                    if (j > 0 && checkAdj[i][j] == checkAdj[i][j-1]) {
                        countNearBy++;
                        checkAdj[i][j] = null;
                        countNearBy = countAdjacent(checkAdj, i , j - 1);
                    }

                    if (j < COLUMNS && checkAdj[i][j] == checkAdj[i][j + 1]) {
                        countNearBy++;
                        checkAdj[i][j] = null;
                        countNearBy = countAdjacent(checkAdj, i, j + 1);
                    }

                    //brutto brutto lo so, sono aperta a migliorie varia
                    if (countNearBy >= 6)
                        totPoints += 8;
                    else if (countNearBy == 5)
                        totPoints += 5;
                    else if (countNearBy == 4)
                        totPoints += 3;
                    else if (countNearBy == 3)
                        totPoints += 2;
                    else
                        totPoints+= 0;

                    }

             }
        }

        return totPoints;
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

