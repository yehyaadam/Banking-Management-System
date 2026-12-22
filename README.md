# Banking Management System — Phase 04

**SOLID, Design Patterns & Clean Code**

This branch refactors account creation in the in-memory banking system. A Simple Factory constructs the requested account, and the bank manages customer validation, account numbering, and registration.

## What Changed in Phase 04

| Component | Responsibility |
| --- | --- |
| [`AccountFactory`](src/Models/AccountFactory.java) | Selects `SavingsAccount` or `CurrentAccount` and returns it as a `BankAccount`. |
| [`Bank`](src/Models/Bank.java) | Looks up the registered customer, assigns an account number, delegates construction, and stores the resulting account. |
| `SavingsAccount` and `CurrentAccount` | Enforce the account-specific rules for opening balances and withdrawals. |

The account type switch lives in the factory. `Bank` registers the returned account through one insertion path under its existing lock. A current account can open with a balance of zero, and a savings account still requires an opening balance of at least 1,000.

## Build and Run

Use Git and JDK 8 or later. Open the checkout in your Java IDE and run `Main`.

```bash
git clone --branch "Phase-04-SOLID,DesignPatterns&CleanCode" https://github.com/yehyaadam/Banking-Management-System.git
cd Banking-Management-System
```

In PowerShell, run the following with a JDK that supports Java 8 compilation.

```powershell
New-Item -ItemType Directory -Path out -Force | Out-Null
$sources = @(Get-ChildItem -Path src -Recurse -File -Filter '*.java' | ForEach-Object { $_.FullName })
javac --release 8 -d out @sources
java -cp out Main
```

With a JDK 8 compiler, use `javac -d out @sources`. `Main` runs the Phase 01–03 regression checks for account rules, transfers, and concurrent operations against the refactored code.

## Future Improvements

- **Phase 05 — Spring Core.** Introduce Spring-managed components and constructor injection.
- **Phase 06 — Spring Boot & REST APIs.** Expose customer, account, and transfer operations through REST APIs.
- **Phase 07 — JPA, Hibernate & SQL.** Persist customers, accounts, and transactions in a relational database.
- **Phase 08 — Transactions & Database Management.** Commit the debit, credit, and transaction records together and verify database rollback.
- **Phase 09 — Unit & Integration Testing.** Add automated tests for business rules, REST APIs, and database operations.
- **Phase 10 — Final Integration & Release.** Verify the complete flow from a fresh clone, document setup and usage, and publish a tagged release.

[Phase 03 concurrency](https://github.com/yehyaadam/Banking-Management-System/tree/Phase-03-Multithreading%26Concurrency)
