class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
    public InvalidAmountException(Throwable cause) {
        super(cause);
    }
    public int getErrorCode() {
        return 400; // Bad Request
    }
    public String getErrorMessage() {
        return "Invalid amount";
    }
    public String getErrorDetails() {
        return "The amount entered is invalid. Please enter a valid amount.";
    }
    public final String getErrorMessageWithDetails() {
        return getErrorMessage() + ": " + getErrorDetails();
    }                       
}