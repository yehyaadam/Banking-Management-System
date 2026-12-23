package Models;

import Exceptions.InsufficientFundsException;
import banking.exceptions.AccountNotFoundException;
import banking.exceptions.InsufficientWithdrawalOperation;
import banking.exceptions.InvalidTransferException;

import java.math.BigDecimal;


public class BankTransferService {
    private final Bank bank;

    public BankTransferService(Bank bank) {
        if(bank == null)
            throw new IllegalArgumentException("Bank cannot be null");
        this.bank = bank;
    }
    public  void transfer(BankAccount source, BankAccount destination, BigDecimal amount) {
        if(source == null || destination == null)
            throw new IllegalArgumentException("Cannot transfer null source or null destination");

        BankAccount registeredSource = bank.searchAccount(source.getAccountNumber());
        BankAccount registeredDestination = bank.searchAccount(destination.getAccountNumber());

        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 )
            throw new IllegalArgumentException("Cannot transfer negative or zero amount");
        else if (registeredSource != source)
            throw new AccountNotFoundException("source account is not registered in this bank");
        else if(registeredDestination != destination)
            throw new AccountNotFoundException("destination account is not registered in this bank");
        else if(source.equals(destination))
            throw new InvalidTransferException("Cannot transfer to the same account");
        else{
            synchronized (registeredSource) {
                if (!registeredSource.canWithdraw(amount)) {
                    throw new InsufficientWithdrawalOperation("Insufficient withdrawal from source account");
                }

                registeredSource.withdrawal(amount);
            }

            registeredDestination.deposit(amount);
        }
    }

}
