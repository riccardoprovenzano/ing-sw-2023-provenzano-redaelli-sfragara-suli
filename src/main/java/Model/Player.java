package Model;

import Listener.ClientListener;
import Model.CommonGoals.PatternType;

import java.io.Serializable;
import java.rmi.RemoteException;

public class Player implements Serializable {
    private final String nickname;
    private boolean firstPlayer;
    private int points;
    private final Shelf pShelf;
    private final Personal pGoal;
    private int personalPoints;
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

    //POINTS
    public int getPoints() {
        return this.points;
    }
    public void addPoints(int p) throws RemoteException {
        this.points = this.points+p;
        notifyUpdatedPoints();
    }

    public void addFinalPoints(int p, PointsType type) throws RemoteException {
        this.points = this.points+p;
        notifyFinalPoints(p, type);
    }

    //SHELF
    public Shelf getPlayerShelf(){
        return this.pShelf;
    }

    //PERSONAL
    public Personal getPersonalGoal() {
        return this.pGoal;
    }
    public void sendPersonalGoal() throws RemoteException {
        listener.sendPersonalGoal(pGoal);
    }

    //PERSONAL POINTS
    public void setPersonalPoints(){
        this.personalPoints = pGoal.matchingTile(pShelf);
    }
    public void sendPersonalPoints() throws RemoteException {
        setPersonalPoints();
        listener.sendPersonalPoints(this.personalPoints);
    }

    //LISTENERS
    public void addListener(ClientListener listener){
        this.listener = listener;
    }

    private void notifyUpdatedPoints() throws RemoteException {
        if(listener!=null){
            listener.addPoints(this.points);
        }
    }

    private void notifyFinalPoints(int addPoints, PointsType type) throws RemoteException {
        listener.addFinalPoints(addPoints, type);
    }
}
