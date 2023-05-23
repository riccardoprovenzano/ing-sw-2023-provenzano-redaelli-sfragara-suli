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

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    public String getImagePath() {
        return imagePath;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription(){
        return this.description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String[] getSmallDescr(){
        return this.smallDescr;
    }
    public void setSmallDescr(String[] smallDescr) {
        this.smallDescr = smallDescr;
    }
    public Token getToken() {
        return this.sPoints.pop();
    }
    public Token getLastToken(){
        if(!this.sPoints.isEmpty()){
            return this.sPoints.lastElement();
        }
        return null;

    }
    public abstract boolean checkPattern(Shelf check) throws IllegalArgumentException;
}

