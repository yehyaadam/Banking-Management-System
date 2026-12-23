package banking.dto.request;

import Models.AccountType;
import jakarta.validation.constraints.*;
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
public class CreateAccountRequest {

    @NotNull
    private UUID customerId;

    @NotNull
    private AccountType accountType;

    @NotNull
    @PositiveOrZero
    private BigDecimal openingBalance;

}
