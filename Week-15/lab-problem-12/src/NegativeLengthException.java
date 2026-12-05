/**
 * Custom exception for negative side lengths
 * GeeksforGeeks showed custom exceptions (https://www.geeksforgeeks.org/java/user-defined-custom-exception-in-java/)
 */
public class NegativeLengthException extends Exception {

    /**
     * Creates an exception with an error message
     * @param message the error message
     */
    public NegativeLengthException(String message) {
        super(message);
    }
}
