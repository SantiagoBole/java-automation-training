package module3;

public class FlakyApiException extends RuntimeException{
    public FlakyApiException(String message){
        super(message);
    }

}
