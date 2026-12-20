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
| 02 | Collections, Generics & Exceptions | Planned |
| 03 | Multithreading & Concurrency | Planned |
| 04 | SOLID Principles & Design Patterns | Planned |
| 05 | Spring Core | Planned |
| 06 | Spring Boot & REST APIs | Planned |
| 07 | JPA, Hibernate & SQL | Planned |
| 08 | Transactions & Database Management | Planned |
| 09 | Unit Testing (JUnit & Mockito) | Planned |

## Branching & Versioning Strategy

Each development phase is maintained in a dedicated Git branch to track implementation progress and architectural changes independently.

Version tags are used to identify completed milestones and stable project versions.

Example:

- `phase-01-oop-core` — Phase 1 implementation.
- `phase-02-collections` — Phase 2 implementation.
- `v1.0.0` — First completed project milestone.

## Getting Started

### Prerequisites

- Java Development Kit (JDK).
- IntelliJ IDEA or another Java IDE.
- Git.

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/yehyaadam/Banking-Management-System.git
   ```

2. Open the project in your preferred Java IDE.
3. Checkout the required development branch.
4. Build and run the project.

## Future Improvements

- Introduce the Java Collections Framework where appropriate.
- Improve exception handling with custom exceptions.
- Implement thread-safe banking operations.
- Apply SOLID principles and additional design patterns.
- Introduce Spring Boot and RESTful APIs.
- Integrate relational database persistence using JPA and Hibernate.
- Add automated unit and integration testing.

---

**Project Focus:** Java Backend Development | Object-Oriented Programming | Software Design | Backend Engineering
