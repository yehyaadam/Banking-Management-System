package banking.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class TransferRequest {

    @NotNull
    @NotBlank
    private String sourceAccountNumber;

    @NotNull
    @NotBlank
    private String destinationAccountNumber;

    @NotNull
    @Positive
    private BigDecimal amount;
}
