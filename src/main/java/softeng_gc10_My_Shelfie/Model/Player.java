package softeng_gc10_My_Shelfie.Model;

import softeng_gc10_My_Shelfie.Listener.ClientListener;

import java.io.Serializable;

public class Player implements Serializable {
    private final String nickname;
    private boolean firstPlayer;
    private int points;
    private final Shelf pShelf;
    private final Personal pGoal;
    private int personalPoints;
    private String couch;
    ClientListener listener;

    public Player(String name, int pIndex) {
        super();
        this.nickname = name;
        this.firstPlayer = false;
        this.points = 0;
        this.pShelf = new Shelf();
        this.pGoal = new Personal(pIndex);
        this.personalPoints = 0;
    }

    //NICKNAME
    public String getNickname()
    {
        return this.nickname;
    }

    //FIRST PLAYER
    public boolean isFirstPlayer()
    {
        return this.firstPlayer;
    }
    public void setFirstPlayer(){this.firstPlayer = true;}
    public void setCouch(){this.couch = "Elements/misc/firstplayertoken.png";}

    //POINTS
    public int getPoints() {
        return this.points;
    }
    public void addPoints(int p) {
        this.points = this.points+p;
        notifyUpdatedPoints();
    }

    public void addFinalPoints(int p, PointsType type) {
        this.points = this.points+p;
        notifyFinalPoints(p, type);
    }

    //SHELF
    public Shelf getPlayerShelf(){
        return this.pShelf;
    }

    //PERSONAL & PERSONAL POINTS
    public Personal getPersonalGoal() {
        return this.pGoal;
    }
    public void sendPersonalGoal() {
        if(listener!=null)
            listener.sendPersonalGoal(pGoal);
    }
    public void setPersonalPoints(){
        this.personalPoints = pGoal.matchingTile(pShelf);
    }
    public void sendPersonalPoints() {
        setPersonalPoints();
        if(listener!=null)
            listener.sendPersonalPoints(this.personalPoints);
    }

    //LISTENERS
    public void addListener(ClientListener listener){
        this.listener = listener;
    }

    private void notifyUpdatedPoints() {
        if(listener!=null){
            listener.addPoints(this.points);
        }
    }
    private void notifyFinalPoints(int addPoints, PointsType type){
        if(listener!= null)
            listener.addFinalPoints(addPoints, type);
    }
}
