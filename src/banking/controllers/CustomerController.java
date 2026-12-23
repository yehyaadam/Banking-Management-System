package banking.controllers;


import banking.dto.request.CreateCustomerRequest;
import banking.dto.response.CreateCustomerResponse;
import banking.dto.response.GetCustomerAccountsResponse;
import banking.services.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<CreateCustomerResponse> createCustomer (@Valid @RequestBody CreateCustomerRequest createCustomerRequest){
        CreateCustomerResponse createCustomerResponse = customerService.createCustomer(createCustomerRequest);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{customerId}")
                .buildAndExpand(createCustomerResponse.getCustomerID())
                .toUri();

        return ResponseEntity.created(location)
                .body(createCustomerResponse);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CreateCustomerResponse> getCustomer (@Valid @PathVariable UUID customerId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(customerService.getCustomer(customerId));
    }

    @GetMapping("/{customerId}/accounts")
    public ResponseEntity<GetCustomerAccountsResponse> getCustomerAccounts(@Valid @PathVariable UUID customerId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(customerService.getCustomerAccounts(customerId));
    }
}
