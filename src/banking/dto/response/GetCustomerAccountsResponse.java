package banking.dto.response;

import Models.BankAccount;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@ToString
public class GetCustomerAccountsResponse {
    private List<CreateAccountResponse> registeredAccounts;
}
