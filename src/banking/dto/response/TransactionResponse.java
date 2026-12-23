package banking.dto.response;

import Models.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class TransactionResponse {
    private final UUID transactionId;
    private final TransactionType type;
    private final BigDecimal amount;
    private final LocalDate date;
    private final String accountNumber;
}
