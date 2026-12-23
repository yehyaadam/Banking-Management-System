package banking;

import Models.Bank;
import Models.BankTransferService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration(proxyBeanMethods = false)
public class BankingConfiguration {
    @Bean
    public Bank bank() {
        return new Bank();
    }

    @Bean
    @Scope("prototype")
    public BankTransferService bankTransferService(Bank bank) {
        return new BankTransferService(bank);
    }

}
