package Model;

import java.io.IOException;
import java.io.Serializable;
import java.rmi.server.UnicastRemoteObject;

public class Player implements Serializable {
    private final String nickname;
    private boolean firstPlayer;
    private int points;
    private final Shelf pShelf;

    private final Personal pGoal;

    public Player(String name, int pIndex) throws IOException {
        super();
        this.nickname = name;
        this.firstPlayer = false;
        this.points = 0;
        this.pShelf = new Shelf();
        this.pGoal = new Personal(pIndex);
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public boolean isFirstPlayer()
    {
        return this.firstPlayer;
    }
    public void setFirstPlayer(){this.firstPlayer = true;}

    public Personal getPersonalGoal() {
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

