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

    //WE HAVE TO IMPLEMENT THE METHOD FOR THE BOARD'S GOALS, I was attempting a ricorsive algorithm

    //VIN: it is supposed to be called at the end of the game
   /* public int checkBoardGoals(Shelf check){
        Tile[][] toBeChecked = check.getGrill();
        int totPoints = 0;
        countAdjacent(toBeChecked,ROWS-1,0);

        return totPoints;
    }*/

    public int countAdjacent(Tile[][] checkAdj,int i,int j) {
        int countNearBy = 0;
        for (; i > 0; i--) {
            for (; j < COLUMNS; j++) {
                if (checkAdj[i][j] != null) {
                    if (i < 0 && checkAdj[i][j] == checkAdj[i - 1][j]) {
                        countNearBy++;
                        checkAdj[i][j] = null;
                        countNearBy = countAdjacent(checkAdj, i - 1, j);
                        //sum of the points for that group
                    }

                    //next ifs are supposed to go the same way as the previous one
                    if (j < COLUMNS - 1 && checkAdj[i][j] == checkAdj[i][j + 1]) {
                        countNearBy++;
                        checkAdj[i][j] = null;
                    }
                }
            }
        }
    }

    //THE NEW CODE SECTION ENDS HERE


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

