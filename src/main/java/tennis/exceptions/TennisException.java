package tennis.exceptions;

public class TennisException extends Exception {
    public TennisException(String message) {
        super(message);
    }
    
    public TennisException(String message, Throwable cause) {
        super(message, cause);
    }
}