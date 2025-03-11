package Tema1;

public class ValidationException extends RuntimeException {

    // Constructor that accepts a message
    public ValidationException(String message) {
        super(message);
    }

    // Constructor that accepts a message and a cause
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}