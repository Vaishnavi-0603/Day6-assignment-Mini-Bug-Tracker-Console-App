package exceptions;

public class EmptyTitleException extends Exception {
    public EmptyTitleException() {
        super("Bug title cannot be blank or null.");
    }
}
