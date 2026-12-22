# Banking Management System — Phase 05

**Spring Core with XML configuration**

This branch uses the Spring IoC container to create the in-memory bank and its transfer service. Spring injects the same `Bank` instance that the application uses to register customers and open accounts.

## What Changed in Phase 05

| File | Responsibility |
| --- | --- |
| [`pom.xml`](pom.xml) | Compiles for Java 8 and brings in `spring-context` 5.3.39. Java sources are under `src`, and Maven copies `resources` to the classpath. |
| [`applicationContext.xml`](resources/applicationContext.xml) | Defines `bank1` and injects it into `BankTransferService` through `constructor-arg`. |
| [`SpringXmlDemo`](src/config/SpringXmlDemo.java) | Loads the XML context and reports the number of bean definitions. |
| [`Main`](src/Main.java) | Runs the checks for Phases 1–5. The Phase 5 check creates accounts through the Spring-managed bank and transfers funds through the Spring-managed service. |

## Build and Run

Use JDK 8 and Maven 3.9. Open `pom.xml` as a Maven project in IntelliJ IDEA and run `Main` to run all five checks. Run `config.SpringXmlDemo` to verify that the XML context loads with two bean definitions.

```bash
git clone --branch "Phase-05-SpringCore" https://github.com/yehyaadam/Banking-Management-System.git
cd Banking-Management-System
```

To build and run the checks from PowerShell with `mvn` on your PATH, run the following commands.

```powershell
mvn compile org.apache.maven.plugins:maven-dependency-plugin:3.6.1:build-classpath '-Dmdep.outputFile=target/runtime-classpath.txt'
$dependencies = (Get-Content target/runtime-classpath.txt -Raw).Trim()
java -cp "target/classes;$dependencies" Main
```

The Phase 5 check transfers 200 between accounts with opening balances of 1,500 and 500. It checks final balances of 1,300 and 700 and one transaction on each account.

## Future Improvements

- **Phase 06 — Spring Boot & REST APIs.** Expose customer, account, and transfer operations through REST APIs.
- **Phase 07 — JPA, Hibernate & SQL.** Persist customers, accounts, and transactions in a relational database.
- **Phase 08 — Transactions & Database Management.** Commit the debit, credit, and transaction records together and verify database rollback.
- **Phase 09 — Unit & Integration Testing.** Add automated tests for business rules, REST APIs, and database operations.
- **Phase 10 — Final Integration & Release.** Verify the complete flow from a fresh clone, document setup and usage, and publish a tagged release.

[Phase 04 account factory](https://github.com/yehyaadam/Banking-Management-System/tree/Phase-04-SOLID%2CDesignPatterns%26CleanCode)
