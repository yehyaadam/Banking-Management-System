# Banking Management System — Phase 01

**Java OOP & Core Foundations**

This branch builds the in-memory banking model. Customers can open savings or current accounts, deposit and withdraw money, transfer funds, and review transaction history.

## What This Branch Implements

| Component | Responsibility |
| --- | --- |
| `Bank` | Registers customers, creates accounts, and assigns account numbers within the bank. |
| `BankAccount` and `AccountOperations` | Define shared account state and the contract for deposits and withdrawals. |
| `SavingsAccount` and `CurrentAccount` | Apply their own withdrawal rules through the same account API. |
| `BankTransferService` | Coordinates a withdrawal from the source and a deposit into the destination. |
| `Customer` and `Transaction` | Represent customer identity and individual financial records. |

The domain model is in [`src/Models`](src/Models). It uses `UUID` for customer identity, `BigDecimal` for money, and defensive copies for collection getters.

## Business Rules

- Savings accounts require at least 1,000 at opening and after a withdrawal.
- Current accounts support an overdraft of up to 2,000.
- Each successful deposit or withdrawal creates a transaction record with an ID, type, amount, date, and account number.

## Build and Run

Use Git and JDK 8 or later. In IntelliJ IDEA, open the checkout and run `Main`.

```bash
git clone --branch "phase-01-oop-core" https://github.com/yehyaadam/Banking-Management-System.git
cd Banking-Management-System
```

In PowerShell, run the following with a JDK that supports Java 8 compilation.

```powershell
New-Item -ItemType Directory -Path out -Force | Out-Null
$sources = @(Get-ChildItem -Path src -Recurse -File -Filter '*.java' | ForEach-Object { $_.FullName })
javac --release 8 -d out @sources
java -cp out Main
```

With a JDK 8 compiler, use `javac -d out @sources`.

`Main` demonstrates `BigDecimal` immutability and prints `1000.00`. The banking operations are implemented in the domain classes.

## Future Improvements

Phase 02 introduces typed maps for lookups, preserves insertion order in defensive lists, and adds a checked exception for transfers rejected by the source account’s withdrawal rules.

[Continue to Phase 02](https://github.com/yehyaadam/Banking-Management-System/tree/Phase-02-Collections%2CGenerics%26Exceptions) · [Project roadmap](https://github.com/yehyaadam/Banking-Management-System#development-roadmap)
