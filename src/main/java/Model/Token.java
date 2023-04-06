package Model;

public class Token {
    private final int point;
    private final char tokenType;

    public Token(int point,char type){
        this.point=point;
        this.tokenType=type;
    }

    public int getPoint() {
        return point;
    }

    public char getTokenType() {
        return tokenType;
    }
}
