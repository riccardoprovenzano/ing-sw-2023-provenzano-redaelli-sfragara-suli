package softeng_gc10_My_Shelfie.Model;
import java.io.Serializable;
import java.util.*;


public abstract class Shared implements Serializable {

    private String name;
    private String description;
    private String[] smallDescr;
    private Stack<Token> sPoints;
    private String imagePath;
    public Shared() {
    }

    /**
     * Initialize reward tiles for completing the shared goal (2, 4, 6 or 8) depending on n° of players
     * @param numOfPlayers number of players
     * @param type Name of the shared goal
     */
    public void setsPoints(int numOfPlayers, String type) {
        sPoints = new Stack<>();
        if (numOfPlayers == 2){
            sPoints.push(new Token(4,type,"Elements/scoring tokens/scoring_4.jpg"));
            sPoints.push(new Token(8,type,"Elements/scoring tokens/scoring_8.jpg"));
        }
        if (numOfPlayers == 3){
            sPoints.push(new Token(4,type,"Elements/scoring tokens/scoring_4.jpg"));
            sPoints.push(new Token(6,type,"Elements/scoring tokens/scoring_6.jpg"));
            sPoints.push(new Token(8,type,"Elements/scoring tokens/scoring_8.jpg"));
        }
        if (numOfPlayers == 4) {
            sPoints.push(new Token(2, type,"Elements/scoring tokens/scoring_2.jpg"));
            sPoints.push(new Token(4, type,"Elements/scoring tokens/scoring_4.jpg"));
            sPoints.push(new Token(6, type,"Elements/scoring tokens/scoring_6.jpg"));
            sPoints.push(new Token(8, type,"Elements/scoring tokens/scoring_8.jpg"));
        }
    }

    /**
     * Set shared goal image path
     * @param imagePath Image path
     */
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    /**
     * @return name representing the goal
     */
    public String getName(){
        return this.name;
    }

    /**
     * Set the name of the goal
     * @param name name of the goal
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Return a description of the goal
     * @return Textual description
     */
    public String getDescription(){
        return this.description;
    }

    /**
     * Set the description for the goal
     * @param description Textual description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get a shorter description
     * @return small description of the goal
     */
    public String[] getSmallDescr(){
        return this.smallDescr;
    }
    /**
     * Set a shorter description
     * @param smallDescr Short description
     */
    public void setSmallDescr(String[] smallDescr) {
        this.smallDescr = smallDescr;
    }

    /**
     * @return the highest token in the stack
     */
    public Token getToken() {
        return this.sPoints.pop();
    }

    /**
     * @return Returns the last token of the vector
     */
    public Token getLastToken(){
        if(!this.sPoints.isEmpty()){
            return this.sPoints.lastElement();
        }
        return null;

    }

    /**
     * Common method to all pattern types used to check whether the pattern has been completed or not
     * @param check shelf to be checked
     * @return outcome of the check
     */
    public abstract boolean checkPattern(Shelf check);
}

