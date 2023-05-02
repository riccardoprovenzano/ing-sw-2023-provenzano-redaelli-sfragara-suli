package Model;
import java.io.Serializable;
import java.util.*;


public abstract class Shared implements Serializable {

    private String name;
    private String description;
    private Stack<Token> sPoints;

    public Shared() {
    }

    public void setsPoints(int numOfPlayers,String type) {
        sPoints = new Stack<>();
        if (numOfPlayers == 2){
            sPoints.push(new Token(4,type));
            sPoints.push(new Token(8,type));
        }
        if (numOfPlayers == 3){
            sPoints.push(new Token(4,type));
            sPoints.push(new Token(6,type));
            sPoints.push(new Token(8,type));
        }
        if (numOfPlayers == 4) {
            sPoints.push(new Token(2, type));
            sPoints.push(new Token(4, type));
            sPoints.push(new Token(6, type));
            sPoints.push(new Token(8, type));
        }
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

