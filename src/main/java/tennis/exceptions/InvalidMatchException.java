package tennis.exceptions;

public class InvalidMatchException extends TennisException {
    public InvalidMatchException(String message) {
        super("Invalid match: " + message);
    }
}
