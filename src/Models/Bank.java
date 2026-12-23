package Models;

import banking.exceptions.CustomerNotFoundException;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class Bank {
    private final LinkedHashMap<String, BankAccount> bankAccounts = new LinkedHashMap<>();
    private final LinkedHashMap<UUID, Customer> customers = new LinkedHashMap<>();
    private final AtomicLong accountNumCounter = new AtomicLong(1000);
    private final AccountFactory accountFactory = new AccountFactory();

    public synchronized void addCustomer(Customer customer){
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        else{
            if(customers.containsKey(customer.getCustomerID())){
                throw new IllegalArgumentException("Customer with ID " + customer.getCustomerID() + " already exists");
            }
        }
        customers.put(customer.getCustomerID(), customer);
    }

    public synchronized BankAccount createAccount(AccountType accountType, BigDecimal balance, UUID customerId){
        BankAccount bankAccount = null;
        Customer registeredCustomer = null;
        String accountNumber = null;
        if(accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }
        else {
            registeredCustomer = customers.get(customerId);
            if(registeredCustomer == null) {
                throw new CustomerNotFoundException("Customer with ID " + customerId + " does not exist");
            }
        }
        accountNumber = generateUniqueAccountNumber();
        bankAccount = accountFactory.createAccount(accountType, balance, accountNumber, registeredCustomer);
        bankAccounts.put(accountNumber, bankAccount);
        return bankAccount;
    }

    public synchronized BankAccount searchAccount(String accountNumber){
        if(accountNumber != null && !accountNumber.trim().isEmpty()){
            return bankAccounts.get(accountNumber.trim());
        }
            return null;
    }

    public synchronized Customer searchCustomer(UUID customerID){
        if(customerID == null){
            throw new IllegalArgumentException("Customer ID cannot be null");
        }
       else if(!customers.containsKey(customerID)){
            throw new CustomerNotFoundException("Customer with ID " + customerID + " does not exist");
        }
           return customers.get(customerID);
    }



    public synchronized ArrayList<BankAccount> searchBankAccountsWithCustomer(UUID customerId){
        Customer customer = searchCustomer(customerId);
        if(customer == null){
            throw new CustomerNotFoundException("Customer with ID " + customerId + " does not exist");
        }

        ArrayList<BankAccount> customerAccounts = new ArrayList<>();
        for(BankAccount bankAccount : bankAccounts.values()){
            if(bankAccount.getAccountHolder().equals(customer)){
                customerAccounts.add(bankAccount);
            }
        }
        return customerAccounts;
    }

    public synchronized ArrayList<BankAccount> getBankAccounts() {
        return new ArrayList<>(bankAccounts.values());
    }

    public synchronized ArrayList<Customer> getCustomers() {
        return new ArrayList<>(customers.values());
    }

    private String generateUniqueAccountNumber(){
        return "Account-" +    accountNumCounter.getAndIncrement();
    }

    public List<BankAccount> findExistingAccounts(List<String> accountNumbers){
        if(accountNumbers == null)
            throw new IllegalArgumentException("Account numbers cannot be null");
        Set<BankAccount> foundBankAccounts = new LinkedHashSet<>();
        for(String accountNumber : accountNumbers){
                BankAccount bankAccount = searchAccount(accountNumber);
                if(bankAccount != null){
                    foundBankAccounts.add(bankAccount);
            }
        }
        return new ArrayList<>(foundBankAccounts);
    }

}
