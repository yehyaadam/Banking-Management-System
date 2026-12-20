package Models;

import java.math.BigDecimal;

public interface AccountOperations {
    void withdrawal(BigDecimal amount);
    void deposit(BigDecimal amount);
    BigDecimal balanceInquiry();
}
