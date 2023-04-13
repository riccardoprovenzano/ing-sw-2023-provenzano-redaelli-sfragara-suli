package Model;

public class Token {
    private final int point;
    private final String tokenType;

    public Token(int point,String type){
        this.point=point;
        this.tokenType=type;
    }


    public int getPoint() {
        return point;
    }

    public String getTokenType() {
        return tokenType;
    }

}
