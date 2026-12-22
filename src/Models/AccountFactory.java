package Models;

import java.math.BigDecimal;

public class AccountFactory {
    public BankAccount createAccount(AccountType accountType, BigDecimal balance, String accountNumber, Customer accountHolder){
        if(accountType == null){
            throw new IllegalArgumentException("Invalid account type");
        }
        else {
            switch (accountType) {
                case SAVINGS:
                    return new SavingsAccount(balance, accountNumber, accountHolder);
                case CURRENT:
                    return new CurrentAccount(balance, accountNumber, accountHolder);
                default:
                        throw new IllegalArgumentException("Invalid account type");
            }
        }
    }
}
