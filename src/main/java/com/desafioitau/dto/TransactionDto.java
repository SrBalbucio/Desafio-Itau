package com.desafioitau.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@ToString
public class TransactionDto {

    @NotNull(message = "A transação deve conter um valor.")
    private BigDecimal valor;
    @NotNull(message = "A transação deve conter o horário que foi realizada.")
    @Past(message = "A transação não pode ter ocorrido no futuro.")
    private OffsetDateTime dataHora;
}
