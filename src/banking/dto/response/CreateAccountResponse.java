package banking.dto.response;

import Models.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@ToString
public class CreateAccountResponse {
    private String accountNumber;
    private UUID customerId;
    private AccountType accountType;
    private BigDecimal balance;
}
