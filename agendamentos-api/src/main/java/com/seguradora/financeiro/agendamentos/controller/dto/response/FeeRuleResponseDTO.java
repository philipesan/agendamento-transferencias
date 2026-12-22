package com.seguradora.financeiro.agendamentos.controller.dto.response;

import com.seguradora.financeiro.agendamentos.service.TransferFeeRule;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class FeeRuleResponseDTO {
    private Integer minDays;
    private Integer maxDays;
    private BigDecimal fixedFee;
    private BigDecimal percentage;

    public static FeeRuleResponseDTO fromTransferFeeRule(TransferFeeRule transferFeeRule) {
        return FeeRuleResponseDTO.builder()
                .minDays(transferFeeRule.getMinDays())
                .maxDays(transferFeeRule.getMaxDays())
                .fixedFee(transferFeeRule.getFixedFee())
                .percentage(transferFeeRule.getPercentage())
                .build();
    }
}
