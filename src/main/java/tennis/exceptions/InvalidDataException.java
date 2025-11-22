package tennis.exceptions;

public class InvalidDataException extends TennisException {
    public InvalidDataException(String field, String reason) {
        super("Invalid data for '" + field + "': " + reason);
    }
}