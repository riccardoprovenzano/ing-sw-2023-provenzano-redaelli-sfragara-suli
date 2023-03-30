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

