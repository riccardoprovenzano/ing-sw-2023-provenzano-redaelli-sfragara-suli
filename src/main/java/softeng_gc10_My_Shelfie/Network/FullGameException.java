package softeng_gc10_My_Shelfie.Network;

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
