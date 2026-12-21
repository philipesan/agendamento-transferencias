package com.seguradora.financeiro.agendamentos.controller.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class FeeRulesResponseDTO {
    List<FeeRuleResponseDTO> feeRules;
}
