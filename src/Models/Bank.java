package Models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class Bank {
    private final List<BankAccount> bankAccounts = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final AtomicLong accountNumCounter = new AtomicLong(1000);

    public void addCustomer(Customer customer){
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        else{
            for(Customer customer1 : customers){
                if(customer1.equals(customer)) {
                    throw new IllegalArgumentException("Customer already exists");
                }
            }
        }
        customers.add(customer);
    }

    public BankAccount createAccount(AccountType accountType, BigDecimal balance, Customer accountHolder){
        BankAccount bankAccount = null;
        Customer registeredCustomer = null;
        if(accountHolder == null){
            throw new IllegalArgumentException("Account holder cannot be null");
        }
        else if(accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }
        else {
            for(Customer customer1 : customers){
                if(customer1.equals(accountHolder)) {
                    registeredCustomer = customer1;
                   break;
                }
            }
            if(registeredCustomer == null) {
                throw new IllegalArgumentException("Customer does not exist");
            }
        }
            switch(accountType){
                case CURRENT:
                    bankAccount = new CurrentAccount(balance, generateUniqueAccountNumber(), registeredCustomer);
                    bankAccounts.add(bankAccount);
                    break;

                case SAVINGS:
                    bankAccount = new SavingsAccount(balance, generateUniqueAccountNumber(), registeredCustomer);
                    bankAccounts.add(bankAccount);
                    break;
            }
        return bankAccount;
    }

    public BankAccount searchAccount(String accountNumber){
        if(accountNumber != null && !accountNumber.trim().isEmpty()){
            for (BankAccount bankAccount : bankAccounts) {
                if (bankAccount.getAccountNumber().equals(accountNumber.trim())) {
                    return bankAccount;
                }
            }
        }
            return null;
    }

    public Customer searchCustomer(UUID customerID){
        if(customerID == null){
            throw new IllegalArgumentException("Customer ID cannot be null");
        }
        for (Customer customer : customers) {
            if (customer.getCustomerID().equals(customerID)) {
                return customer;
            }
        }
        throw new IllegalArgumentException("Customer does not exist");
    }



    public ArrayList<BankAccount> searchBankAccountsWithCustomer(Customer customer){
        if(customer == null){
           throw new IllegalArgumentException("Customer cannot be null");
        }
        ArrayList<BankAccount> customerAccounts = new ArrayList<>();
        for (BankAccount bankAccount : bankAccounts) {
            if(bankAccount.getAccountHolder().equals(customer))
                customerAccounts.add(bankAccount);
        }
        return customerAccounts;
    }

    public ArrayList<BankAccount> getBankAccounts() {
        return new ArrayList<>(bankAccounts);
    }

    public ArrayList<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    private String generateUniqueAccountNumber(){
        return "Account-" +    accountNumCounter.getAndIncrement();
    }
}
