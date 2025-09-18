package com.desafioitau.service;

import com.desafioitau.dto.StatisticDto;
import com.desafioitau.dto.TransactionDto;
import com.desafioitau.entities.Transaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;

@Service
public class TransactionService {

    private final Logger logger = Logger.getLogger(TransactionService.class.getName());
    private final List<Transaction> transactions = new CopyOnWriteArrayList<>();

    public StatisticDto getStatistic() {

        long currentTime = System.currentTimeMillis();
        OffsetDateTime now = OffsetDateTime.now().minusSeconds(60);
        List<Transaction> lastTransactions = transactions.stream().filter((transaction -> transaction.getDate().isAfter(now))).toList();
        List<BigDecimal> values = lastTransactions.stream().map(Transaction::getAmount).toList();
        BigDecimal sum = values.stream().reduce(BigDecimal::add).orElse(new BigDecimal(0));


        StatisticDto dto = new StatisticDto(
                lastTransactions.size(),
                sum,
                (sum.intValue() > 0 ? sum.divide(new BigDecimal(lastTransactions.size()), RoundingMode.HALF_UP) : new BigDecimal(0)),
                values.stream().max(Comparator.naturalOrder()).orElse(new BigDecimal(0)),
                values.stream().min(Comparator.naturalOrder()).orElse(new BigDecimal(0))
        );

        logger.info("As estatísticas foram carregadas em " + (System.currentTimeMillis() - currentTime) + " milisegundos");

        return dto;
    }

    public void clear() {
        transactions.clear();
        logger.info("Todas as transações foram apagadas com sucesso!");
    }

    public void save(TransactionDto dto) {
        Transaction transaction = new Transaction(dto.getValor(), dto.getDataHora());
        transactions.add(transaction);
        logger.info("Salvando uma nova transação no valor de R$" + dto.getValor().setScale(2, RoundingMode.HALF_UP) + " realizada no horário " + dto.getDataHora());
    }
}
