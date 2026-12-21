package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferFeeRuleEntity;

import java.math.BigDecimal;

public final class FeeRuleFixture {

    public static final Long ID = 1L;
    public static final Integer MIN_DAYS = 0;
    public static final Integer MAX_DAYS = 1;
    public static final BigDecimal FIXED_FEE = BigDecimal.valueOf(3);
    public static final BigDecimal PERCENTAGE = BigDecimal.valueOf(0.0250);

    public static TransferFeeRuleEntity feeRule01() {
        return TransferFeeRuleEntity.builder()
                .id(ID)
                .minDays(MIN_DAYS)
                .maxDays(MAX_DAYS)
                .fixedFee(FIXED_FEE)
                .percentage(PERCENTAGE)
                .build();
    }
}
