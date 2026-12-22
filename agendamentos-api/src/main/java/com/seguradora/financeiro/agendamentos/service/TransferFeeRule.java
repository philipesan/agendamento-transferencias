package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferFeeRuleEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class TransferFeeRule {
    private Integer minDays;
    private Integer maxDays;
    private BigDecimal fixedFee;
    private BigDecimal percentage;

    public static TransferFeeRule of(TransferFeeRuleEntity entity) {
        return TransferFeeRule.builder()
                .minDays(entity.getMinDays())
                .maxDays(entity.getMaxDays())
                .fixedFee(entity.getFixedFee())
                .percentage(entity.getPercentage())
                .build();
    }
}
