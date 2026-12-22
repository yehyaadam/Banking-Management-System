# Banking Management System — Phase 03

**Multithreading & Concurrency**

This branch builds on the previous in-memory banking implementation. It protects account operations and registry access when multiple threads use the same bank or account.

## What Changed in Phase 03

| Component | How it handles concurrency |
| --- | --- |
| `Bank` | Customer registration, account creation, registry lookups, and collection snapshots use the bank's lock. `AtomicLong` generates account numbers within each bank. |
| `BankAccount` | Withdrawal eligibility, the debit, and the transaction entry share the account lock. Deposits, balance reads, and transaction snapshots also use that lock. |
| `BankTransferService` | The source account's lock spans the eligibility check and debit, including calls from separate service instances. The source lock is released before depositing into the destination. |
| `Main` | Runs checks for Phases 1–3. Concurrency checks submit tasks through `ExecutorService` and wait for their results with `Future.get()`. |

If two threads each try to withdraw 400 from savings with a balance of 1,500 and a minimum of 1,000, one withdrawal succeeds. The balance ends at 1,100 with one new withdrawal record.

## Checks Included

- **Phase 01.** Account types, deposits and withdrawals, minimum balance, overdraft, and transaction history.
- **Phase 02.** Typed lookups, defensive list copies, valid transfers, insufficient funds, and rejection of foreign accounts.
- **Phase 03.** Competing withdrawals, concurrent deposits and account creation, registry lookup during creation, and transfers through two service instances.

## Build and Run

Use Git and JDK 8 or later. In IntelliJ IDEA, open the checkout and run `Main`.

```bash
git clone --branch "Phase-03-Multithreading&Concurrency" https://github.com/yehyaadam/Banking-Management-System.git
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

`Main` prints one pass message per phase. A failed check throws an exception.

## Future Improvements

- **Phase 04 — SOLID, Design Patterns & Clean Code.** Apply SOLID principles and design patterns where they simplify the model.
- **Phase 05 — Spring Core.** Introduce Spring-managed components and constructor injection.
- **Phase 06 — Spring Boot & REST APIs.** Expose customer, account, and transfer operations through REST APIs.
- **Phase 07 — JPA, Hibernate & SQL.** Persist customers, accounts, and transactions in a relational database.
- **Phase 08 — Transactions & Database Management.** Commit the debit, credit, and transaction records together and verify database rollback.
- **Phase 09 — Unit & Integration Testing.** Add automated tests for business rules, REST APIs, and database operations.
- **Phase 10 — Final Integration & Release.** Verify the complete flow from a fresh clone, document setup and usage, and publish a tagged release.

[Phase 02 collections and exceptions](https://github.com/yehyaadam/Banking-Management-System/tree/Phase-02-Collections%2CGenerics%26Exceptions) · [Project roadmap](https://github.com/yehyaadam/Banking-Management-System#development-roadmap)
