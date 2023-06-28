package softeng_gc10_My_Shelfie.Model;

import java.io.Serializable;

public class Token implements Serializable {
    private final int point;
    private final String tokenType;
    private final String image;

    /**
     * Constructor that sets all the attributes
     * @param point token's corresponding points
     * @param type token's type
     * @param image token's image path
     */
    public Token(int point,String type,String image){
        this.point = point;
        this.tokenType = type;
        this.image = image;
    }
    //POINT

    /**
     * @return token's corresponding point
     */
    public int getPoint() {
        return point;
    }
    //TOKEN TYPE

    /**
     * @return token's type
     */
    public String getTokenType() {
        return tokenType;
    }
    //IMAGE

    /**
     * @return token's image path
     */
    public String getImage() {
        return image;
    }
}
