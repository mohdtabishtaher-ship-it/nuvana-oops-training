public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
    public InsufficientBalanceException(String message, Throwable cause) {
        super(message, cause);
    }
    public InsufficientBalanceException(Throwable cause) {
        super(cause);
    }
    public int getErrorCode() {
        return 402; // Payment Required
    }
    public String getErrorMessage() {
        return "Insufficient balance";
    }
    public String getErrorDetails() {
        return "The account balance is insufficient to complete the transaction.";
    }
    public final String getErrorMessageWithDetails() {
        return getErrorMessage() + ": " + getErrorDetails();
    }
}