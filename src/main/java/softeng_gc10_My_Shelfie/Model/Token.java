package softeng_gc10_My_Shelfie.Model;

import java.io.Serializable;

public class Token implements Serializable {
    private final int point;
    private final String tokenType;
    private final String image;

    public Token(int point,String type,String image){
        this.point = point;
        this.tokenType = type;
        this.image = image;
    }
    //POINT
    public int getPoint() {
        return point;
    }
    //TOKEN TYPE
    public String getTokenType() {
        return tokenType;
    }
    //IMAGE
    public String getImage() {
        return image;
    }
}
