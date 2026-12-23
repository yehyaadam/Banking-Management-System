package Models;

import banking.exceptions.InsufficientOpeningBalance;
import banking.exceptions.InsufficientWithdrawalOperation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public abstract class BankAccount implements AccountOperations{
    private final String accountNumber;
    private final Customer accountHolder;
    private BigDecimal balance;
    private final ArrayList<Transaction> transactions;

    public BankAccount(BigDecimal balance, String accountNumber, Customer accountHolder) {
        if( balance != null && balance.compareTo(BigDecimal.ZERO) >= 0 && accountNumber != null
                && accountHolder != null && !accountNumber.trim().isEmpty()) {
            this.balance = balance;
            this.accountNumber = accountNumber.trim();
            this.accountHolder = accountHolder;
            transactions = new ArrayList<>();
        }
        else
            throw new IllegalArgumentException("Cannot Create Account With Invalid Data or Negative Balance");
    }

    public abstract AccountType getAccountType();
    protected abstract  boolean canWithdraw(BigDecimal amount);

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getAccountHolder() {
        return accountHolder;
    }

    public synchronized ArrayList<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }



    @Override
    public final synchronized void  withdrawal(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Cannot Withdraw Negative, Zero or NULL Amount");
        }
        else if (!canWithdraw(amount)) {
            throw new InsufficientWithdrawalOperation("Cannot Withdraw Based on Account Rules");
        }
        else
        {
            Transaction withdrawalTransaction = new Transaction(TransactionType.WITHDRAWAL, amount, LocalDate.now() , this.accountNumber);
            transactions.add(withdrawalTransaction);
            balance = balance.subtract(amount);
        }

    }




    @Override
    public synchronized void deposit(BigDecimal amount) {
        if( amount  == null || amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Cannot Deposit Negative, Zero or NULL Amount");
        }
        else {
            Transaction depositTransaction = new Transaction(TransactionType.DEPOSIT, amount, LocalDate.now() , this.accountNumber);
            transactions.add(depositTransaction);
            balance = balance.add(amount);
        }
    }

    public boolean canWithdrawAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            return false;

        return canWithdraw(amount);
    }

    @Override
    public synchronized BigDecimal balanceInquiry() {
        return this.balance;
    }
}
