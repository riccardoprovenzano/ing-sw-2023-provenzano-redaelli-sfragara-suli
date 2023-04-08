package Model;
import java.util.*;


public abstract class Shared {

    private final Stack<Token> sPoints;

    private char romanNumber;
    //stack
    public Shared(int numOfPlayers) {
        sPoints = new Stack<>();
        if (numOfPlayers == 2){
            sPoints.push(new Token(4,'s'));
            sPoints.push(new Token(8,'s'));
        }
        if (numOfPlayers == 3){
            sPoints.push(new Token(4,'s'));
            sPoints.push(new Token(6,'s'));
            sPoints.push(new Token(8,'s'));
        }
        if (numOfPlayers == 4) {
            sPoints.push(new Token(2, 's'));
            sPoints.push(new Token(4, 's'));
            sPoints.push(new Token(6, 's'));
            sPoints.push(new Token(8, 's'));
        }
    }

    public int getPoints() {
        return this.sPoints.pop().getPoint();
    }

    //will be used in view
    public char getRomanNumber() {
        return romanNumber;
    }

    public void setRomanNumber(char romanNumber) {
        this.romanNumber = romanNumber;
    }

    public abstract boolean checkPattern(Shelf check) throws IllegalArgumentException;
}

