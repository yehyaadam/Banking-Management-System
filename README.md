# Banking Management System — Phase 02

**Collections, Generics & Exceptions**

This branch builds on the Phase 01 banking model. It adds typed customer and account lookups and gives callers a specific checked exception when a transfer exceeds the source account’s withdrawal limit.

## What Changed in Phase 02

| Change | Behavior |
| --- | --- |
| Typed maps | `Bank` uses `LinkedHashMap<UUID, Customer>` and `LinkedHashMap<String, BankAccount>` for lookups. Customer registration uses the customer’s own UUID. |
| Defensive list copies | Customer and account getters return separate lists in insertion order. Adding or removing an entry from a returned list leaves the bank’s maps intact. |
| Account membership | A transfer checks that both account objects are registered with the bank. Two different banks can issue the same account number. |
| Checked exception | A valid request denied by the source account’s withdrawal rules throws `InsufficientFundsException`. Invalid requests throw `IllegalArgumentException`. |

## Example Transfer

Transferring 200 from a savings account with 1,500 to a current account with 500 leaves balances of 1,300 and 700. The source records one withdrawal and the destination records one deposit. A transfer rejected during validation leaves both balances and histories unchanged.

Start with [`Bank.java`](src/Models/Bank.java), [`BankTransferService.java`](src/Models/BankTransferService.java), and [`InsufficientFundsException.java`](src/Exceptions/InsufficientFundsException.java).

## Build and Run

Use Git and JDK 8 or later. In IntelliJ IDEA, open the checkout and run `Main`.

```bash
git clone --branch "Phase-02-Collections,Generics&Exceptions" https://github.com/yehyaadam/Banking-Management-System.git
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

`Main` runs the `BigDecimal` demonstration and prints `1000.00`. Transfer behavior lives in `BankTransferService`.

## Future Improvements

Phase 03 protects account and bank operations when threads read or update the same objects at the same time.

[Phase 01 foundations](https://github.com/yehyaadam/Banking-Management-System/tree/phase-01-oop-core) · [Continue to Phase 03](https://github.com/yehyaadam/Banking-Management-System/tree/Phase-03-Multithreading%26Concurrency) · [Project roadmap](https://github.com/yehyaadam/Banking-Management-System#development-roadmap)
