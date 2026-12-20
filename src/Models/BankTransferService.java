package Models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class BankTransferService {
    private final Bank bank;

    public BankTransferService(Bank bank) {
        if(bank == null)
            throw new IllegalArgumentException("Bank cannot be null");
        this.bank = bank;
    }
    public void transfer(BankAccount source, BankAccount destination, BigDecimal amount) {
        ArrayList<BankAccount> bankAccounts = bank.getBankAccounts();
        if(source == null || destination == null || amount == null)
            throw new IllegalArgumentException("Cannot transfer null accounts or value");
        else if(amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Cannot transfer negative or zero amount");
        else if(source == destination)
            throw new IllegalArgumentException("Cannot transfer to the same account");
        else if(!checkAccountExist(source, bankAccounts))
            throw new IllegalArgumentException("Source account does not exist");
        else if(!checkAccountExist(destination, bankAccounts))
            throw new IllegalArgumentException("Destination account does not exists");
        else if(!source.canWithdraw(amount))
            throw new IllegalArgumentException("Source account does not have enough money");
        else{
            source.withdrawal(amount);
            destination.deposit(amount);
        }
    }

    private boolean checkAccountExist(BankAccount account, ArrayList<BankAccount> accounts) {
        for(BankAccount ac : accounts){
            if(ac.equals(account))
                return true;
        }
        return false;
    }

}
