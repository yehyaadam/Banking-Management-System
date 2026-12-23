package banking.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class GetAccountTransactionsResponse {
    private List<TransactionResponse> accountTransactions;
}
