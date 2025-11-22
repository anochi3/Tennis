package tennis.exceptions;

public class InvalidPlayerException extends TennisException {
    public InvalidPlayerException(String message) {
        super("Invalid player: " + message);
    }
}
