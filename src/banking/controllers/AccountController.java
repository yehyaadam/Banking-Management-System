package banking.controllers;

import banking.dto.request.CreateAccountRequest;
import banking.dto.request.DepositWithdrawalsAccountRequest;
import banking.dto.response.CreateAccountResponse;
import banking.dto.response.GetAccountTransactionsResponse;
import banking.services.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<CreateAccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest) {
        CreateAccountResponse createAccountResponse = accountService.createAccount(createAccountRequest);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{accountNumber}")
                .buildAndExpand(createAccountResponse.getAccountNumber())
                .toUri();
        return ResponseEntity.created(location)
                .body(createAccountResponse);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<CreateAccountResponse> getAccount(@Valid @PathVariable String accountNumber) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(accountService.getAccount(accountNumber));
    }

    @PostMapping("/{accountNumber}/deposits")
    public ResponseEntity<Void> deposits(@Valid @PathVariable String accountNumber, @Valid @RequestBody DepositWithdrawalsAccountRequest depositWithdrawalsAccountRequest) {
        accountService.deposit(accountNumber, depositWithdrawalsAccountRequest);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{accountNumber}/withdrawals")
    public ResponseEntity<Void> withdrawals(@Valid @PathVariable String accountNumber,
                                            @Valid @RequestBody DepositWithdrawalsAccountRequest depositWithdrawalsAccountRequest){
        accountService.withdrawal(accountNumber, depositWithdrawalsAccountRequest);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{accountNumber}/transactions")
    public ResponseEntity<GetAccountTransactionsResponse> getAccountTransactions(@Valid @PathVariable String accountNumber){
        return ResponseEntity.status(HttpStatus.OK)
                .body(accountService.getAccountTransactions(accountNumber));
    }


}
