package com.desafioitau.configuration;

import com.desafioitau.service.TransactionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public TransactionService transactionService() {
        return new TransactionService();
    }
}
