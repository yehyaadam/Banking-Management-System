# Banking Management System

## Phase 06 — Spring Boot and REST APIs

A Java banking application developed incrementally through Core Java, collections, concurrency, software design, Spring Core, and REST API phases. This branch exposes customer management, account operations, transaction history, and transfers through Spring Boot.

## Technology

- Java 21 and Maven.
- Spring Boot 4.2.1 with Spring MVC and embedded Tomcat.
- Jakarta Bean Validation and Lombok.
- In-memory collections with synchronized banking operations.
- `BigDecimal` for balances and amounts, UUIDs for customers and transactions.

## Run the Application

Load `pom.xml` as a Maven project in IntelliJ IDEA, select JDK 21, and run `banking.BankingApplication`.

With JDK 21 and Maven available in the terminal, run

```powershell
mvn spring-boot:run
```

To build and run the executable JAR, use

```powershell
mvn package
java -jar target/banking-management-system-1.0-SNAPSHOT.jar
```

The default address is `http://localhost:8080`. Storage is in memory. Restarting the application starts a fresh bank.

## Architecture

| Component | Responsibility |
| --- | --- |
| Controllers | Accept HTTP requests, validate request DTOs, and return status codes and responses. |
| Application services | Resolve registered customers and accounts, call banking operations, and map response DTOs. |
| `Bank` | Maintain customers and accounts, perform lookups, and create accounts through `AccountFactory`. |
| Account classes | Enforce account rules and update balances and transaction history under account locks. |
| `BankTransferService` | Validate registered account objects and execute account-to-account transfers. |
| `BankingConfiguration` | Register the shared `Bank` and inject it into the transfer service through Java configuration. |
| `ApiExceptionHandler` | Translate known failures into consistent HTTP error responses. |

Spring components live under `banking` so the application discovers controllers, services, and exception advice. Request and response DTOs define the API contract separately from the domain model.

## API Endpoints

All paths below start with `/api/v1`.

| Method | Path | Request body | Success |
| --- | --- | --- | --- |
| POST | `/customers` | `fullName`, `email`, `phone` | `201` with customer data and a `Location` header. |
| GET | `/customers/{customerId}` | — | `200` with customer data. |
| POST | `/accounts` | `customerId`, `accountType`, `openingBalance` | `201` with account data and a `Location` header. |
| GET | `/accounts/{accountNumber}` | — | `200` with an account summary. |
| GET | `/customers/{customerId}/accounts` | — | `200` with `registeredAccounts`. |
| POST | `/accounts/{accountNumber}/deposits` | `amount` | `204` with an empty body. |
| POST | `/accounts/{accountNumber}/withdrawals` | `amount` | `204` with an empty body. |
| GET | `/accounts/{accountNumber}/transactions` | — | `200` with `accountTransactions`. |
| POST | `/transfers` | `sourceAccountNumber`, `destinationAccountNumber`, `amount` | `204` with an empty body. |

Account summaries contain `accountNumber`, `customerId`, `accountType`, and `balance`. Customer responses use `customerID` with `fullName`, `email`, and `phone`. Transaction responses contain `transactionId`, `type`, `amount`, `date`, and `accountNumber`.

List endpoints return an empty array inside their named response field when a registered customer or account has no entries.

## Banking Rules

- Savings accounts require at least `1000` to open and must retain a balance of at least `1000` after withdrawals or transfers.
- Current accounts can open at `0` and support an overdraft down to `-2000`.
- Deposits, withdrawals, and transfers require an amount greater than zero.
- Every successful deposit or withdrawal creates one transaction record. A successful transfer records a withdrawal at the source and a deposit at the destination.
- A rejected request preserves balances and transaction history.
- Transfers require two existing, distinct accounts.

## Error Responses

Known validation and business failures use `code`, `message`, and `timestamp`. Timestamps use `dd/MM/yyyy HH:mm:ss`.

```json
{
  "code": "ACCOUNT_NOT_FOUND",
  "message": "Account with account number Account-999999 not found",
  "timestamp": "23/12/2026 01:00:00"
}
```

| HTTP status | Error code | Meaning |
| --- | --- | --- |
| `400` | `VALIDATION_ERROR` | Required fields, amounts, JSON, or parameter types are invalid. |
| `400` | `INSUFFICIENT_OPENING_BALANCE` | A Savings opening balance is below the minimum. |
| `400` | `INVALID_TRANSFER` | Source and destination resolve to the same account. |
| `404` | `CUSTOMER_NOT_FOUND` | The requested customer is unregistered. |
| `404` | `ACCOUNT_NOT_FOUND` | A requested account or transfer account is absent. |
| `409` | `INSUFFICIENT_FUNDS_FOR_WITHDRAWAL` | A withdrawal or transfer would violate the source account rules. |

## Repeatable API Demo

Start the application and run this PowerShell example. Each run creates a new customer and two accounts.

```powershell
$api = 'http://localhost:8080/api/v1'
$customerBody = @{ fullName = 'Demo Customer'; email = 'demo@example.com'; phone = '01012345678' } | ConvertTo-Json
$customer = Invoke-RestMethod -Method Post -Uri "$api/customers" -ContentType 'application/json' -Body $customerBody
Invoke-RestMethod -Uri "$api/customers/$($customer.customerID)"

$sourceBody = @{ customerId = $customer.customerID; accountType = 'SAVINGS'; openingBalance = 1500 } | ConvertTo-Json
$source = Invoke-RestMethod -Method Post -Uri "$api/accounts" -ContentType 'application/json' -Body $sourceBody
$destinationBody = @{ customerId = $customer.customerID; accountType = 'CURRENT'; openingBalance = 0 } | ConvertTo-Json
$destination = Invoke-RestMethod -Method Post -Uri "$api/accounts" -ContentType 'application/json' -Body $destinationBody

Invoke-RestMethod -Uri "$api/customers/$($customer.customerID)/accounts"
Invoke-RestMethod -Method Post -Uri "$api/accounts/$($source.accountNumber)/deposits" -ContentType 'application/json' -Body '{"amount":100}'
Invoke-RestMethod -Method Post -Uri "$api/accounts/$($source.accountNumber)/withdrawals" -ContentType 'application/json' -Body '{"amount":100}'

$transferBody = @{ sourceAccountNumber = $source.accountNumber; destinationAccountNumber = $destination.accountNumber; amount = 400 } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "$api/transfers" -ContentType 'application/json' -Body $transferBody
Invoke-RestMethod -Uri "$api/accounts/$($source.accountNumber)"
Invoke-RestMethod -Uri "$api/accounts/$($destination.accountNumber)"
Invoke-RestMethod -Uri "$api/accounts/$($source.accountNumber)/transactions"
```

The source ends at `1100` and the destination at `400`. The source history contains a deposit, a withdrawal, and the transfer withdrawal in insertion order. A subsequent transfer of `200` from the same source returns `409` and preserves both accounts.

## Test with Postman

Import both files from the repository into Postman

- [Phase 06 collection](postman/Phase-06-Banking.postman_collection.json)
- [Local environment](postman/Local.postman_environment.json)

Select the `Banking Phase 06 - Local` environment and set `baseUrl` to the address of the running application. The default is `http://localhost:8080`.

Open the collection, select **Run**, choose a functional run, keep the displayed request order, and start with one iteration and zero delay. The collection creates fresh customers and accounts and saves generated IDs automatically. Run the complete collection again to repeat the workflow with fresh data.

| Folder | What it verifies |
| --- | --- |
| Customers and accounts | Creation, Location headers, account ownership, empty lists, opening balance rules, and validation. |
| Banking workflow | Deposits, withdrawals, transfers, transaction order, error responses, and preserved state after rejected operations. |
| Concurrent requests | Overlapping requests against shared accounts with assertions on final balances and transaction counts. |

The collection contains 73 request entries. Its concurrency scripts send additional HTTP requests and test the final state after every batch completes. Read the assertion results in the Runner to identify which business rule failed.

The `Banking workflow` folder uses the accounts created by `Customers and accounts`. Run both folders in that order. The `Concurrent requests` folder creates its own customers and accounts and can run independently.

### Send concurrent requests

Select **Concurrent requests** and run that folder. In the selected environment, set `concurrentRequests` to an integer from `2` to `50`. The default is `10`.

Each scenario launches requests through asynchronous `pm.sendRequest` calls, waits for the batch with `Promise.all`, and reads balances and history after completion. Postman generates overlapping HTTP traffic, and Tomcat schedules the requests through its server thread pool. The configured batch size controls client-side concurrency. [Postman asynchronous requests](https://learning.postman.com/docs/tests-and-scripts/write-scripts/postman-sandbox-reference/pm-send-request)

| Scenario | Requests and expected result |
| --- | --- |
| Concurrent deposits | Deposit `10` into the same Current account `concurrentRequests` times. The final balance is `10 × concurrentRequests`, with one record per deposit. |
| Competing Savings withdrawals | Send two withdrawals of `400` from Savings `1500`. Expect one `204`, one `409`, balance `1100`, and one withdrawal record. |
| Competing transfers from one source | Send two transfers of `400` from Savings `1500` to Current `0`. Expect one `204`, one `409`, balances `1100` and `400`, and one record on each account. |
| Opposite-direction transfers | Send `concurrentRequests` pairs of opposite transfers of `50` between Current accounts starting at `1000` each. Every request completes, each balance returns to `1000`, and each history contains `2 × concurrentRequests` records. |

Functional iterations repeat the workflow sequentially. The concurrent scenarios launch their batches together within each iteration. A batch submission creates an opportunity for overlapping execution, while the exact scheduling is determined by the server.

For timeout detection, set the Postman request timeout to `10000` milliseconds. The opposite-direction scenario checks completion and verifies balances and history after all its transfers return. The competing scenarios intentionally include a `409` response, which their assertions validate.

### Run multiple virtual users

In the Postman desktop app, select the **Concurrent requests** folder, choose **Run**, then choose **Performance** and the local **App** run method. Start with a **Fixed** profile, **2 virtual users**, and **1 minute**. Each virtual user repeats the selected scenarios in parallel. Inspect failed assertions and response times after completion. [Postman performance configuration](https://learning.postman.com/docs/tests-and-scripts/performance-testing/performance-test-configuration)

Every concurrent scenario creates fresh accounts and keeps their IDs in its script, so separate users and iterations can run against the same server while testing their own account pairs.

### Run the collection from a terminal

With Node.js and npm installed and the application running, execute the collection with the pinned Newman version

```powershell
npx --yes newman@6.2.3 run postman/Phase-06-Banking.postman_collection.json -e postman/Local.postman_environment.json --iteration-count 2 --timeout-request 10000 --timeout-script 60000
```

To run only the independent concurrency checks, use

```powershell
npx --yes newman@6.2.3 run postman/Phase-06-Banking.postman_collection.json -e postman/Local.postman_environment.json --folder "Concurrent requests" --env-var concurrentRequests=20 --timeout-request 10000 --timeout-script 60000
```

### Verified runs

The full collection passed two Newman iterations with 250 HTTP requests and 576 assertions. The independent concurrency folder also passed with `concurrentRequests=20`, making 86 HTTP requests and passing 16 assertions. These totals include asynchronous requests sent by the scripts. The existing `Main` checks for Phases 1–5 also passed.

## Existing Phase Checks

Run `Main` from IntelliJ IDEA to execute the cumulative checks for Phases 1–5, including concurrent withdrawals, deposits, account creation, and competing transfers.

After packaging, these checks can also run from the executable archive

```powershell
java "-Dloader.main=Main" -cp target/banking-management-system-1.0-SNAPSHOT.jar org.springframework.boot.loader.launch.PropertiesLauncher
```

Phase 06 is verified through HTTP scenarios covering all nine endpoints, account balance boundaries, validation failures, missing resources, and unchanged account state after rejected operations.

## Development Roadmap

| Phase | Scope | Status |
| --- | --- | --- |
| 01 | Java OOP and Core Foundations | Completed |
| 02 | Collections, Generics and Exceptions | Completed |
| 03 | Multithreading and Concurrency | Completed |
| 04 | SOLID Principles and Design Patterns | Completed |
| 05 | Spring Core | Completed |
| 06 | Spring Boot and REST APIs | Completed |
| 07 | JPA, Hibernate and SQL | Planned |
| 08 | Transactions and Database Management | Planned |
| 09 | Unit and Integration Testing | Planned |
| 10 | Final Integration and Release | Planned |

## Future Improvements

- Add relational database persistence, entity mappings, and repositories through JPA and Hibernate.
- Apply database transactions and rollback behavior to financial operations.
- Add automated JUnit, Mockito, and HTTP integration tests.
- Complete final integration, API documentation, and release verification.
