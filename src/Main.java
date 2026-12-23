import Models.AccountFactory;
import Models.AccountType;
import Models.Bank;
import Models.BankAccount;
import Models.BankTransferService;
import Models.CurrentAccount;
import Models.Customer;
import Models.SavingsAccount;
import Models.TransactionType;
import banking.BankingConfiguration;
import banking.exceptions.AccountNotFoundException;
import banking.exceptions.InvalidTransferException;
import banking.exceptions.CustomerNotFoundException;
import banking.exceptions.InsufficientOpeningBalance;
import banking.exceptions.InsufficientWithdrawalOperation;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws Exception {
        checkPhase01();
        checkPhase02();
        checkPhase03();
        checkPhase04();
        checkPhase05();
    }

    private static void checkPhase01() throws Exception {
        Bank bank = new Bank();
        Customer customer = registerCustomer(bank);
        BankAccount savings = bank.createAccount(AccountType.SAVINGS, money(1500), customer.getCustomerID());
        BankAccount current = bank.createAccount(AccountType.CURRENT, money(0), customer.getCustomerID());

        require(savings.getAccountHolder() == customer, "Account belongs to the registered customer");
        require(savings.getAccountType() == AccountType.SAVINGS, "Savings account type");
        require(current.getAccountType() == AccountType.CURRENT, "Current account type");

        savings.deposit(money(100));
        savings.withdrawal(money(400));
        expectException(InsufficientWithdrawalOperation.class, () -> savings.withdrawal(money(300)));
        checkAccount(savings, 1200, 2);
        require(savings.getTransactions().get(0).getTransactionType() == TransactionType.DEPOSIT,
                "Deposit is recorded first");
        require(savings.getTransactions().get(1).getTransactionType() == TransactionType.WITHDRAWAL,
                "Withdrawal is recorded second");

        current.withdrawal(money(2000));
        expectException(InsufficientWithdrawalOperation.class, () -> current.withdrawal(money(1)));
        checkAccount(current, -2000, 1);
        System.out.println("Phase 01 passed: account types, minimum balance, overdraft, and transaction history.");
    }

    private static void checkPhase02() throws Exception {
        Bank bank = new Bank();
        Customer customer = registerCustomer(bank);
        BankAccount source = bank.createAccount(AccountType.SAVINGS, money(1500), customer.getCustomerID());
        BankAccount destination = bank.createAccount(AccountType.CURRENT, money(500), customer.getCustomerID());
        BankTransferService service = new BankTransferService(bank);

        expectException(IllegalArgumentException.class, () -> bank.addCustomer(customer));
        require(bank.searchCustomer(customer.getCustomerID()) == customer, "Customer lookup by UUID");
        require(bank.searchAccount(" " + source.getAccountNumber() + " ") == source, "Trimmed account lookup");
        require(bank.getBankAccounts().equals(Arrays.asList(source, destination)), "Account creation order");
        bank.getCustomers().clear();
        bank.getBankAccounts().clear();
        require(bank.getCustomers().size() == 1 && bank.getBankAccounts().size() == 2, "Defensive list copies");

        service.transfer(source, destination, money(200));
        expectException(InsufficientWithdrawalOperation.class, () -> service.transfer(source, destination, money(400)));
        expectException(InvalidTransferException.class, () -> service.transfer(source, source, money(1)));

        Bank foreignBank = new Bank();
        Customer foreignCustomer = registerCustomer(foreignBank);
        BankAccount foreign = foreignBank.createAccount(AccountType.SAVINGS, money(1500), foreignCustomer.getCustomerID());
        require(foreign.getAccountNumber().equals(source.getAccountNumber()), "Cross-bank account number match");
        expectException(AccountNotFoundException.class, () -> service.transfer(foreign, destination, money(1)));

        checkAccount(source, 1300, 1);
        checkAccount(destination, 700, 1);
        checkAccount(foreign, 1500, 0);
        System.out.println("Phase 02 passed: lookups, defensive copies, transfers, and validation failures.");
    }

    private static void checkPhase03() throws Exception {
        ExecutorService workers = Executors.newFixedThreadPool(3);
        try {
            checkConcurrentWithdrawalsAndDeposits(workers);
            checkConcurrentAccountCreation(workers);
            checkConcurrentTransfers(workers);
        } finally {
            workers.shutdownNow();
        }

        System.out.println("Phase 03 passed: concurrent withdrawals, deposits, account lookups, and transfers.");
    }

    private static void checkPhase04() throws Exception {
        Bank bank = new Bank();
        Customer customer = registerCustomer(bank);
        AccountFactory factory = new AccountFactory();

        BankAccount factorySavings = factory.createAccount(AccountType.SAVINGS, money(1000), "Factory-1", customer);
        BankAccount factoryCurrent = factory.createAccount(AccountType.CURRENT, BigDecimal.ZERO, "Factory-2", customer);
        require(factorySavings instanceof SavingsAccount && factoryCurrent instanceof CurrentAccount,
                "Factory creates the requested account types");
        require(factorySavings.getAccountHolder() == customer && factoryCurrent.getAccountHolder() == customer,
                "Factory preserves the account holder");
        checkAccount(factorySavings, 1000, 0);
        checkAccount(factoryCurrent, 0, 0);
        expectException(IllegalArgumentException.class,
                () -> factory.createAccount(null, money(1500), "Factory-3", customer));
        expectException(IllegalArgumentException.class,
                () -> factory.createAccount(AccountType.CURRENT, BigDecimal.ZERO, null, customer));

        BankAccount savings = bank.createAccount(AccountType.SAVINGS, money(1000), customer.getCustomerID());
        BankAccount current = bank.createAccount(AccountType.CURRENT, BigDecimal.ZERO, customer.getCustomerID());
        require(bank.searchAccount(savings.getAccountNumber()) == savings
                        && bank.searchAccount(current.getAccountNumber()) == current,
                "Bank registers the same objects it returns");
        require(!savings.getAccountNumber().equals(current.getAccountNumber()), "Bank assigns distinct account numbers");

        int accountCount = bank.getBankAccounts().size();
        expectException(InsufficientOpeningBalance.class,
                () -> bank.createAccount(AccountType.SAVINGS, money(999), customer.getCustomerID()));
        expectException(IllegalArgumentException.class,
                () -> bank.createAccount(AccountType.CURRENT, money(-1), customer.getCustomerID()));
        Customer unregistered = new Customer("Unregistered Customer", "unregistered@example.com", "01012345679");
        expectException(CustomerNotFoundException.class,
                () -> bank.createAccount(AccountType.CURRENT, BigDecimal.ZERO, unregistered.getCustomerID()));
        require(bank.getBankAccounts().size() == accountCount, "Rejected accounts are not registered");

        System.out.println("Phase 04 passed: account factory, registration, and opening balance rules.");
    }

    private static void checkPhase05() {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(BankingConfiguration.class)) {
            Bank bank = context.getBean(Bank.class);
            BankTransferService service = context.getBean(BankTransferService.class);
            Customer customer = registerCustomer(bank);
            BankAccount savings = bank.createAccount(AccountType.SAVINGS, money(1500), customer.getCustomerID());
            BankAccount current = bank.createAccount(AccountType.CURRENT, money(500), customer.getCustomerID());

            service.transfer(savings, current, money(200));

            checkAccount(savings, 1300, 1);
            checkAccount(current, 700, 1);
            require(savings.getTransactions().get(0).getTransactionType() == TransactionType.WITHDRAWAL,
                    "Spring transfer records a source withdrawal");
            require(current.getTransactions().get(0).getTransactionType() == TransactionType.DEPOSIT,
                    "Spring transfer records a destination deposit");
        }

        System.out.println("Phase 05 passed: Spring Java configuration, transfer balances, and transaction history.");
    }

    private static void checkConcurrentWithdrawalsAndDeposits(ExecutorService workers) throws Exception {
        Bank bank = new Bank();
        Customer customer = registerCustomer(bank);
        BankAccount savings = bank.createAccount(AccountType.SAVINGS, money(1500), customer.getCustomerID());
        List<Boolean> withdrawals = runTogether(workers, Arrays.asList(
                () -> tryWithdrawal(savings), () -> tryWithdrawal(savings)));
        require(!withdrawals.get(0).equals(withdrawals.get(1)), "Exactly one concurrent withdrawal succeeds");
        checkAccount(savings, 1100, 1);

        BankAccount current = bank.createAccount(AccountType.CURRENT, money(1500), customer.getCustomerID());
        List<Callable<Void>> deposits = Arrays.asList(
                Executors.callable(() -> current.deposit(money(100)), null),
                Executors.callable(() -> current.deposit(money(200)), null));
        runTogether(workers, deposits);
        checkAccount(current, 1800, 2);
    }

    private static void checkConcurrentAccountCreation(ExecutorService workers) throws Exception {
        Bank bank = new Bank();
        Customer customer = registerCustomer(bank);
        Runnable createAccounts = () -> {
            for (int index = 0; index < 5; index++) {
                bank.createAccount(AccountType.CURRENT, money(0), customer.getCustomerID());
            }
        };
        Runnable readAccounts = () -> {
            int previousSize = 0;
            for (int index = 0; index < 200; index++) {
                int size = bank.searchBankAccountsWithCustomer(customer.getCustomerID()).size();
                require(size >= previousSize && size <= 10, "Consistent account snapshots during creation");
                previousSize = size;
            }
        };
        List<Callable<Void>> tasks = Arrays.asList(
                Executors.callable(createAccounts, null),
                Executors.callable(createAccounts, null),
                Executors.callable(readAccounts, null));
        runTogether(workers, tasks);

        List<BankAccount> accounts = bank.searchBankAccountsWithCustomer(customer.getCustomerID());
        Set<String> accountNumbers = new HashSet<>();
        for (BankAccount account : accounts) {
            accountNumbers.add(account.getAccountNumber());
        }
        require(accounts.size() == 10 && accountNumbers.size() == 10, "Ten stored accounts with unique numbers");
    }

    private static void checkConcurrentTransfers(ExecutorService workers) throws Exception {
        Bank bank = new Bank();
        Customer customer = registerCustomer(bank);
        BankAccount source = bank.createAccount(AccountType.SAVINGS, money(1500), customer.getCustomerID());
        BankAccount destination = bank.createAccount(AccountType.CURRENT, money(500), customer.getCustomerID());

        BankTransferService firstService = new BankTransferService(bank);
        BankTransferService secondService = new BankTransferService(bank);
        List<Boolean> transfers = runTogether(workers, Arrays.asList(
                () -> tryTransfer(firstService, source, destination),
                () -> tryTransfer(secondService, source, destination)));

        require(!transfers.get(0).equals(transfers.get(1)), "One transfer succeeds and one has insufficient funds");
        checkAccount(source, 1100, 1);
        checkAccount(destination, 900, 1);
    }

    private static boolean tryWithdrawal(BankAccount account) {
        try {
            account.withdrawal(money(400));
            return true;
        } catch (InsufficientWithdrawalOperation rejected) {
            return false;
        }
    }

    private static boolean tryTransfer(BankTransferService service, BankAccount source, BankAccount destination) {
        try {
            service.transfer(source, destination, money(400));
            return true;
        } catch (InsufficientWithdrawalOperation rejected) {
            return false;
        }
    }

    private static <T> List<T> runTogether(ExecutorService workers, List<Callable<T>> tasks) throws Exception {
        CountDownLatch ready = new CountDownLatch(tasks.size());
        CountDownLatch start = new CountDownLatch(1);
        List<Future<T>> futures = new ArrayList<>();
        for (Callable<T> task : tasks) {
            futures.add(workers.submit(() -> {
                ready.countDown();
                start.await();
                return task.call();
            }));
        }

        try {
            require(ready.await(5, TimeUnit.SECONDS), "All workers reach the start gate");
        } finally {
            start.countDown();
        }

        List<T> results = new ArrayList<>();
        for (Future<T> future : futures) {
            results.add(future.get(5, TimeUnit.SECONDS));
        }
        return results;
    }

    private static void expectException(Class<? extends Exception> expected, CheckedAction action) throws Exception {
        try {
            action.run();
        } catch (Exception actual) {
            if (expected.isInstance(actual)) {
                return;
            }
            throw actual;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }

    @FunctionalInterface
    private interface CheckedAction {
        void run() throws Exception;
    }

    private static Customer registerCustomer(Bank bank) {
        Customer customer = new Customer("Demo Customer", "demo@example.com", "01012345678");
        bank.addCustomer(customer);
        return customer;
    }

    private static BigDecimal money(int amount) {
        return BigDecimal.valueOf(amount);
    }

    private static void checkAccount(BankAccount account, int balance, int transactionCount) {
        require(account.balanceInquiry().compareTo(money(balance)) == 0,
                account.getAccountNumber() + " balance should be " + balance);
        require(account.getTransactions().size() == transactionCount,
                account.getAccountNumber() + " transaction count should be " + transactionCount);
    }

    private static void require(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}
