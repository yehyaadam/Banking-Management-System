package Models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class Transaction {
    private final UUID transactionID;
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private final LocalDate date;
    private final String accountNumber;

    public Transaction(TransactionType transactionType, BigDecimal amount, LocalDate date, String accountNumber) {
        if(transactionType != null && amount != null
                && date != null && accountNumber != null
                && !accountNumber.trim().isEmpty() && amount.compareTo(BigDecimal.ZERO) > 0) {
            this.transactionType = transactionType;
            this.amount = amount;
            this.date = date;
            this.accountNumber = accountNumber.trim();
            this.transactionID = UUID.randomUUID();
        }
        else
            throw new IllegalArgumentException("Cannot Create Transaction with Invalid Data");
    }

    public UUID getTransactionID() {
        return transactionID;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getAccountNumber() {
        return accountNumber;
    }


    @Override
    public String toString() {
        return "Transaction{" +
                "transactionID=" + transactionID +
                ", transactionType=" + transactionType +
                ", amount=" + amount +
                ", date=" + date +
                ", accountNumber='" + accountNumber + '\'' +
                '}';
    }
}
