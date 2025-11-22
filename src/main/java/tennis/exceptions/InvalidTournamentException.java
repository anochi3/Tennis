package tennis.exceptions;

public class InvalidTournamentException extends TennisException {
    public InvalidTournamentException(String message) {
        super("Invalid tournament: " + message);
    }
}