package banking.exceptions;

public class InsufficientWithdrawalOperation extends RuntimeException {
    public InsufficientWithdrawalOperation(String message) {
        super(message);
    }
}
