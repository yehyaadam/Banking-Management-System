package Models;


import banking.exceptions.InsufficientOpeningBalance;

import java.math.BigDecimal;

public class SavingsAccount extends BankAccount {
    public static final BigDecimal MINIMUM_BALANCE = new BigDecimal("1000.0");

    public SavingsAccount(BigDecimal balance, String accountNumber, Customer accountHolder) {
        super(validateMinimumBalance(balance), accountNumber, accountHolder);
    }

    @Override
    protected synchronized boolean canWithdraw(BigDecimal amount) {
        return balanceInquiry()
                .subtract(amount)
                .compareTo(MINIMUM_BALANCE) >= 0;
    }

    private static BigDecimal validateMinimumBalance(BigDecimal balance) {
        if(balance == null || balance.compareTo(MINIMUM_BALANCE) < 0)
            throw new InsufficientOpeningBalance("Cannot Open an Account With a Balance less than Minimum Balance");
        return balance;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.SAVINGS;
    }
}
