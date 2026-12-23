package banking.services;

import Models.Bank;
import Models.BankAccount;
import Models.Customer;
import banking.dto.request.CreateCustomerRequest;
import banking.dto.response.CreateAccountResponse;
import banking.dto.response.CreateCustomerResponse;
import banking.dto.response.GetCustomerAccountsResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CustomerService {

    private final Bank bank;

    public CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {
        Customer newCustomer =  new Customer(createCustomerRequest.getFullName(), createCustomerRequest.getEmail(), createCustomerRequest.getPhone());
        bank.addCustomer(newCustomer);
        return new CreateCustomerResponse(newCustomer.getCustomerID(), newCustomer.getFullName()
        , newCustomer.getEmail(), newCustomer.getPhone());
    }

    public CreateCustomerResponse getCustomer(UUID customerID) {
            Customer foundCustomer = bank.searchCustomer(customerID);
            return new CreateCustomerResponse(
                    foundCustomer.getCustomerID(), foundCustomer.getFullName()
                    , foundCustomer.getEmail(), foundCustomer.getPhone());
    }

    public GetCustomerAccountsResponse getCustomerAccounts(UUID customerId) {
        List<CreateAccountResponse> registeredAccounts = new ArrayList<>();
        ArrayList<BankAccount> bankAccounts = bank.searchBankAccountsWithCustomer(customerId);
        for(BankAccount bankAccount : bankAccounts) {
            registeredAccounts.add(new CreateAccountResponse(
                    bankAccount.getAccountNumber(),
                    bankAccount.getAccountHolder().getCustomerID(),
                    bankAccount.getAccountType(),
                    bankAccount.balanceInquiry()
            ));
        }
        return new GetCustomerAccountsResponse(registeredAccounts);
    }
}
