import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BigDecimal balance = new BigDecimal("1000.00");

        BigDecimal amount = new BigDecimal("250.00");

        balance.add(amount);

        System.out.println(balance);
    }
}