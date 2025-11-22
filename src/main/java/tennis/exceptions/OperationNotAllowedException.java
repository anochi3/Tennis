package tennis.exceptions;

public class OperationNotAllowedException extends TennisException {
    public OperationNotAllowedException(String operation, String reason) {
        super("Operation '" + operation + "' not allowed: " + reason);
    }
}