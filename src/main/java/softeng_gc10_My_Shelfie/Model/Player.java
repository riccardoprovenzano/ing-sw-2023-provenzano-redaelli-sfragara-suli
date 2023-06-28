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

    /**
     * Setup player
     * @param name player's nickname
     * @param pIndex Index of personal goal list
     */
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

    /**
     * @return Nickname
     */
    public String getNickname()
    {
        return this.nickname;
    }

    //FIRST PLAYER

    /**
     * @return if he's the first player
     */
    public boolean isFirstPlayer()
    {
        return this.firstPlayer;
    }
    /**
     * Set player as the first player of the game
     */
    public void setFirstPlayer(){this.firstPlayer = true;}

    /**
     * Set path for couch image
     */
    public void setCouch(){this.couch = "Elements/misc/firstplayertoken.png";}

    //POINTS

    /**
     * @return personal points
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Add point to the personal score
     * @param p points
     */
    public void addPoints(int p) {
        this.points = this.points+p;
        notifyUpdatedPoints();
    }

    /**
     * Add final point to the player (PERSONAL, ADJACENT, COMPLETESHELF)
     * @param p how many points
     * @param type type of points
     */
    public void addFinalPoints(int p, PointsType type) {
        this.points = this.points+p;
        notifyFinalPoints(p, type);
    }

    //SHELF

    /**
     * @return player Shelf
     */
    public Shelf getPlayerShelf(){
        return this.pShelf;
    }

    //PERSONAL & PERSONAL POINTS

    /**
     * @return player personal goal
     */
    public Personal getPersonalGoal() {
        return this.pGoal;
    }

    /**
     * Send personal Goal to the Client
     */
    public void sendPersonalGoal() {
        if(listener!=null)
            listener.sendPersonalGoal(pGoal);
    }

    /**
     * Set the correct points achieved by completing the personal goal:
     * search how many tiles in the correct place were placed by player
     */
    public void setPersonalPoints(){
        this.personalPoints = pGoal.matchingTile(pShelf);
    }

    /**
     * Send to client his personal points after have checked how many tiles were in the correct place for personal goal
     */
    public void sendPersonalPoints() {
        setPersonalPoints();
        if(listener!=null)
            listener.sendPersonalPoints(this.personalPoints);
    }

    //LISTENERS

    /**
     * Add a client listener to Player object
     * @param listener Client listener
     */
    public void addListener(ClientListener listener){
        this.listener = listener;
    }

    /**
     * Notify the point addition to the client
     */
    private void notifyUpdatedPoints() {
        if(listener!=null){
            listener.addPoints(this.points);
        }
    }

    /**
     * Notify the final point at the end of the game
     * @param addPoints points to be added at the score
     * @param type Type of extra point
     */
    private void notifyFinalPoints(int addPoints, PointsType type){
        if(listener!= null)
            listener.addFinalPoints(addPoints, type);
    }
}
