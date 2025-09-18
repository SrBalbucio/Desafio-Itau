package com.desafioitau.entities;

import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Transaction {

    private BigDecimal amount;
    private OffsetDateTime date;

}
