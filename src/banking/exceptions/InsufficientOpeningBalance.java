package banking.exceptions;

public class InsufficientOpeningBalance extends RuntimeException {
    public InsufficientOpeningBalance(String message) {
      super(message);
    }
}
