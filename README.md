# Banking Management System

A Java-based Banking Management System developed through structured development phases, demonstrating Core Java, Object-Oriented Programming (OOP), software design principles, and backend development concepts.

The project follows an incremental development approach, with each phase maintained in a dedicated Git branch and versioned releases tracking new features, code improvements, and architectural evolution.

## Project Overview

The system simulates fundamental banking operations, including customer management, bank account creation, deposits, withdrawals, transaction tracking, and account-to-account transfers.

It is designed to apply software engineering concepts through practical implementation, focusing on clean code, encapsulation, maintainability, and separation of responsibilities.

## Current Features

- Customer registration and management.
- Savings and Current account creation.
- Unique account number generation.
- Deposit and withdrawal operations.
- Account-specific withdrawal rules.
- Transaction creation and tracking.
- Account and customer search.
- Account-to-account money transfers.
- Input validation and business rule enforcement.
- Defensive copying to protect internal collections.

## Phase 02 — Collections, Generics & Exceptions

- The bank uses typed `LinkedHashMap` collections to look up customers by UUID and accounts by account number.
- Customer and account getters return separate lists in insertion order.
- Transfers verify that both account objects are registered with the same bank. Two banks can issue the same account number.
- Invalid requests throw `IllegalArgumentException`. If the source account's withdrawal rules reject a valid amount, the service throws the checked `InsufficientFundsException`.
- A successful transfer records one withdrawal and one deposit. Transfers rejected during validation leave balances and transaction histories unchanged.

## Phase 03 — Multithreading & Concurrency

- `Bank` uses the same lock for customer registration, account creation, lookups, and collection snapshots. `AtomicLong` keeps account number generation atomic within each bank.
- `BankAccount` uses one lock per account for balance changes and transaction history. A withdrawal checks the account rules, updates the balance, and records the transaction while holding that lock.
- `BankTransferService` holds the source account's lock across the eligibility check and debit. It releases that lock before calling `deposit()` on the destination.
- `Main.java` runs local checks for Phases 1–3. The concurrency checks use `ExecutorService` and wait for task completion with `Future.get()`.

## Architecture & Class Responsibilities

| Class | Responsibility |
|---|---|
| `Bank` | Manages registered customers, bank accounts, and account creation. |
| `BankAccount` | Abstract base class containing shared account properties and operations. |
| `SavingsAccount` | Implements savings account rules and minimum balance restrictions. |
| `CurrentAccount` | Implements current account rules and overdraft limits. |
| `Customer` | Represents a bank customer and manages customer information. |
| `Transaction` | Represents an immutable financial transaction. |
| `BankTransferService` | Handles account-to-account transfer operations. |
| `AccountOperations` | Defines the contract for account operations. |
| `InsufficientFundsException` | Reports when the source account's withdrawal rules reject a transfer. |

## Technical Concepts Applied

### Object-Oriented Programming

- Encapsulation and data hiding.
- Inheritance and abstraction.
- Runtime polymorphism.
- Method overloading and overriding.
- Interfaces and abstract classes.
- Composition and object relationships.

### Java Core

- Constructors and initialization.
- Enums.
- `BigDecimal` for financial calculations.
- `UUID` for unique identifiers.
- `AtomicLong` for account number generation.
- Java 8 functional interfaces and lambda expressions.

### Software Design & Best Practices

- Template Method design pattern.
- Separation of responsibilities.
- Constructor validation.
- Immutable objects.
- Defensive copying.
- Dependency injection through constructors.
- Input validation and exception handling.

## Business Rules

### Savings Account
- Requires a minimum opening balance of 1,000.
- Withdrawals must preserve the minimum required balance.

### Current Account
- Supports an overdraft limit of 2,000.
- Withdrawals cannot exceed the available balance and overdraft limit.

### Transactions
- Every successful deposit and withdrawal creates a transaction record.
- Each transaction has a unique identifier, type, amount, date, and associated account number.

## Development Roadmap

The project is organized into ten development phases:

| Phase | Scope | Status |
|---|---|---|
| 01 | Java OOP & Core Foundations | Completed |
| 02 | Collections, Generics & Exceptions | Implemented |
| 03 | Multithreading & Concurrency | Implemented |
| 04 | SOLID Principles & Design Patterns | Planned |
| 05 | Spring Core | Planned |
| 06 | Spring Boot & REST APIs | Planned |
| 07 | JPA, Hibernate & SQL | Planned |
| 08 | Transactions & Database Management | Planned |
| 09 | Unit & Integration Testing (JUnit & Mockito) | Planned |
| 10 | Final Integration & Release | Planned |

## Branching & Versioning Strategy

Each development phase is maintained in a dedicated Git branch to track implementation progress and architectural changes independently.

Version tags are used to identify completed milestones and stable project versions.

Example:

- `phase-01-oop-core` — Phase 1 implementation.
- `Phase-02-Collections,Generics&Exceptions` — Phase 2 implementation.
- `Phase-03-Multithreading&Concurrency` — Phase 3 implementation.
- `v1.0.0` — First completed project milestone.

## Getting Started

### Prerequisites

- Java Development Kit (JDK 8 or later).
- IntelliJ IDEA or another Java IDE.
- Git.

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/yehyaadam/Banking-Management-System.git
   ```

2. Open the project in your preferred Java IDE.
3. Check out `Phase-03-Multithreading&Concurrency`.
4. Build the project in your IDE and run `Main` to check Phases 1–3.

### Run the checks from PowerShell

From the repository root, use the following commands with a JDK 9 or later that supports Java 8 compilation.

```powershell
New-Item -ItemType Directory -Path out -Force | Out-Null
$sources = @(Get-ChildItem -Path src -Recurse -File -Filter '*.java' | ForEach-Object { $_.FullName })
javac --release 8 -d out @sources
java -cp out Main
```

With a JDK 8 compiler, use `javac -d out @sources`. `Main` prints a pass message for each phase and throws if a check fails.

## Future Improvements

- **Phase 04 — SOLID, Design Patterns & Clean Code.** Apply SOLID principles and additional design patterns where they simplify the code.
- **Phase 05 — Spring Core.** Introduce Spring-managed components and constructor dependency injection.
- **Phase 06 — Spring Boot & REST APIs.** Expose customer, account, and transfer operations through REST APIs.
- **Phase 07 — JPA, Hibernate & SQL.** Persist customers, accounts, and transactions in a relational database.
- **Phase 08 — Transactions & Database Management.** Make transfers atomic and verify that failures roll back both balance changes and transaction records.
- **Phase 09 — Unit & Integration Testing.** Add automated tests for business rules, REST APIs, and database operations.
- **Phase 10 — Final Integration & Release.** Verify the complete banking flow from a fresh clone, document setup and usage, and publish a tagged release.

---

**Project Focus:** Java Backend Development | Object-Oriented Programming | Software Design | Backend Engineering
