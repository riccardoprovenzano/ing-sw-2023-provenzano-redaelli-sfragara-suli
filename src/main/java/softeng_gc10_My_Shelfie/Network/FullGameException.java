package softeng_gc10_My_Shelfie.Network;

/**
 * Ad hoc exception for a game full of players
 */
public class FullGameException extends Exception{
    String errorMsg;
    public FullGameException(String errorMsg){
        super(errorMsg);
        this.errorMsg = errorMsg;
    }

    public String getMsg(){
        return errorMsg;
    }

}
