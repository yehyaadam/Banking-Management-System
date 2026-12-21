package Models;

import java.math.BigDecimal;

public class CurrentAccount extends BankAccount {
    private static final BigDecimal OVERDRAFT_LIMIT  = new BigDecimal("2000.00");

    public CurrentAccount(BigDecimal balance, String accountNumber, Customer accountHolder) {
        super(balance, accountNumber, accountHolder);
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.CURRENT;
    }

    public BigDecimal getOverdraftLimit() {
        return OVERDRAFT_LIMIT;
    }


    @Override
    protected synchronized boolean canWithdraw(BigDecimal amount) {
        return balanceInquiry()
                .subtract(amount)
                .compareTo(OVERDRAFT_LIMIT.negate()) >= 0;
    }
}
