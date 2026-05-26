package exceptions;

public class InvalidSeverityException extends Exception {
    public InvalidSeverityException(String severity) {
        super("Invalid severity: '" + severity + "'. Must be Low, Medium, or High.");
    }
}
