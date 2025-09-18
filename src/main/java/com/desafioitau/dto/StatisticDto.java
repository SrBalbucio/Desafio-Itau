package com.desafioitau.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.math.RoundingMode;

@ToString
@EqualsAndHashCode
public class StatisticDto {

    @JsonProperty("count")
    private long count;
    @JsonProperty("sum")
    private BigDecimal sum;
    @JsonProperty("avg")
    private BigDecimal avg;
    @JsonProperty("min")
    private BigDecimal min;
    @JsonProperty("max")
    private BigDecimal max;

    public StatisticDto(long count, BigDecimal sum, BigDecimal avg, BigDecimal max, BigDecimal min) {
        this.count = count;
        this.sum = sum.setScale(3, RoundingMode.HALF_UP);
        this.avg = avg.setScale(3, RoundingMode.HALF_UP);
        this.max = max.setScale(3, RoundingMode.HALF_UP);
        this.min = min.setScale(3, RoundingMode.HALF_UP);
    }
}
