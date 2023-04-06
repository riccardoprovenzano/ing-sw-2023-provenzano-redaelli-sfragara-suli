package Model;


import java.util.Stack;

public abstract class Shared {

    private final Stack<Token> sPoints;
    private char romanNum;

    public Shared(int numOfPlayers) {
        sPoints= new Stack<>();
        if (numOfPlayers == 2){
            sPoints.push(new Token(4,'p'));
            sPoints.push(new Token(8,'p'));
        }
        if (numOfPlayers == 3) {
            sPoints.push(new Token(4,'p'));
            sPoints.push(new Token(6,'p'));
            sPoints.push(new Token(8,'p'));
        }
        if (numOfPlayers == 4) {
            sPoints.push(new Token(2,'p'));
            sPoints.push(new Token(4,'p'));
            sPoints.push(new Token(6,'p'));
            sPoints.push(new Token(8,'p'));
        }
    }

    public Token getPoints() {
        return this.sPoints.pop();
    }

    public abstract boolean checkPattern(Shelf check) throws IllegalArgumentException;

    public void setRomanNum(char romanNum) {
        this.romanNum = romanNum;
    }

    public char getRomanNum() {
        return romanNum;
    }
}

