package softeng_gc10_My_Shelfie.Network;

/**
 * Ad hoc exception for a game full of players
 */
public class FullGameException extends Exception{
    String errorMsg;
    /**
     * Creates a full game exception
     * @param errorMsg message of the exception
     */
    public FullGameException(String errorMsg){
        super(errorMsg);
        this.errorMsg = errorMsg;
    }
    /**
     * Returns a message with the exception
     * @return string containing message
     */
    public String getMsg(){
        return errorMsg;
    }

}
