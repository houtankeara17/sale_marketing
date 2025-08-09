package edu.keara.sale_maketing.exception;

/**
 * Custom business exception for application-specific errors
 */
public class CustomBusinessException extends RuntimeException {

    private final int statusCode;

    public CustomBusinessException(String message) {
        super(message);
        this.statusCode = 400; // Default to BAD_REQUEST
    }

    public int getStatusCode() {
        return statusCode;
    }
}
