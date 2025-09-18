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

@Service
public class TransactionService {

    private final List<Transaction> transactions = new CopyOnWriteArrayList<>();

    public StatisticDto getStatistic() {

        OffsetDateTime now = OffsetDateTime.now().minusSeconds(60);
        List<Transaction> lastTransactions = transactions.stream().filter((transaction -> transaction.getDate().isAfter(now))).toList();
        List<BigDecimal> values = lastTransactions.stream().map(Transaction::getAmount).toList();
        BigDecimal sum = values.stream().reduce(BigDecimal::add).orElse(new BigDecimal(0));

        return new StatisticDto(
                lastTransactions.size(),
                sum,
                (sum.intValue() > 0 ? sum.divide(new BigDecimal(lastTransactions.size()), RoundingMode.HALF_UP) : new BigDecimal(0)),
                values.stream().min(Comparator.naturalOrder()).orElse(new BigDecimal(0)),
                values.stream().max(Comparator.naturalOrder()).orElse(new BigDecimal(0))
        );
    }

    public void clear() {
        transactions.clear();
    }

    public void save(TransactionDto dto) {
        Transaction transaction = new Transaction(dto.getValor(), dto.getDataHora());
        transactions.add(transaction);
    }
}
