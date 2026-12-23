package banking.services;

import Models.Bank;
import Models.BankAccount;
import Models.BankTransferService;
import banking.dto.request.TransferRequest;
import banking.exceptions.AccountNotFoundException;
import banking.exceptions.InvalidTransferException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferService {
    private final Bank bank;
    private final BankTransferService bankTransferService;

    public void transfer(TransferRequest transferRequest) {
        BankAccount sourceAccount = bank.searchAccount(transferRequest.getSourceAccountNumber());
        if (sourceAccount == null) {
            throw new AccountNotFoundException(
                    "Source account " + transferRequest.getSourceAccountNumber() + " not found");
        }

        BankAccount destinationAccount = bank.searchAccount(transferRequest.getDestinationAccountNumber());
        if (destinationAccount == null) {
            throw new AccountNotFoundException(
                    "Destination account " + transferRequest.getDestinationAccountNumber() + " not found");
        }

        if (sourceAccount == destinationAccount) {
            throw new InvalidTransferException("Source and destination accounts must be different");
        }

        bankTransferService.transfer(sourceAccount, destinationAccount, transferRequest.getAmount());
    }
}
