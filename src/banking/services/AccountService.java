package banking.services;

import Models.Bank;
import Models.BankAccount;
import Models.Customer;
import Models.Transaction;
import banking.dto.request.CreateAccountRequest;
import banking.dto.request.DepositWithdrawalsAccountRequest;
import banking.dto.response.CreateAccountResponse;
import banking.dto.response.GetAccountTransactionsResponse;
import banking.dto.response.TransactionResponse;
import banking.exceptions.AccountNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final Bank bank;

    public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        Customer customer = bank.searchCustomer(createAccountRequest.getCustomerId());
        BankAccount createdAccount = bank.createAccount(
                createAccountRequest.getAccountType(),
                createAccountRequest.getOpeningBalance(),
                customer.getCustomerID());

        return new CreateAccountResponse(
                createdAccount.getAccountNumber(),
                createdAccount.getAccountHolder().getCustomerID(),
                createdAccount.getAccountType(),
                createdAccount.balanceInquiry());
    }

    public CreateAccountResponse getAccount(String accountNumber) {
        BankAccount bankAccount = bank.searchAccount(accountNumber);
        if (bankAccount == null) {
            throw new AccountNotFoundException("Account with account number " + accountNumber + " not found");
        }

        return new CreateAccountResponse(
                bankAccount.getAccountNumber(),
                bankAccount.getAccountHolder().getCustomerID(),
                bankAccount.getAccountType(),
                bankAccount.balanceInquiry());
    }


    public void deposit(String accountNumber, DepositWithdrawalsAccountRequest depositWithdrawalsAccountRequest) {
        BankAccount bankAccount = bank.searchAccount(accountNumber);
        if(bankAccount == null) {
            throw new AccountNotFoundException("Account with account number " + accountNumber + " not found");
        }
        else {
            bankAccount.deposit(depositWithdrawalsAccountRequest.getAmount());
        }
    }

    public void withdrawal(String accountNumber,
                           DepositWithdrawalsAccountRequest depositWithdrawalsAccountRequest) {
        BankAccount bankAccount = bank.searchAccount(accountNumber);
        if(bankAccount == null) {
            throw new AccountNotFoundException("Account with account number " + accountNumber + " not found");
        }
        else {
            bankAccount.withdrawal(depositWithdrawalsAccountRequest.getAmount());
        }

    }

    public GetAccountTransactionsResponse getAccountTransactions(String accountNumber) {
        BankAccount bankAccount = bank.searchAccount(accountNumber);
        if (bankAccount == null) {
            throw new AccountNotFoundException("Account with account number " + accountNumber + " not found");
        }

        List<TransactionResponse> transactions = new ArrayList<>();
        for (Transaction transaction : bankAccount.getTransactions()) {
            transactions.add(new TransactionResponse(
                    transaction.getTransactionID(),
                    transaction.getTransactionType(),
                    transaction.getAmount(),
                    transaction.getDate(),
                    transaction.getAccountNumber()));
        }
        return new GetAccountTransactionsResponse(transactions);
    }
}
