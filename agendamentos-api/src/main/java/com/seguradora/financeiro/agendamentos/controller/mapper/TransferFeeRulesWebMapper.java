package com.seguradora.financeiro.agendamentos.controller.mapper;

import com.seguradora.financeiro.agendamentos.controller.dto.response.FeeRuleResponseDTO;
import com.seguradora.financeiro.agendamentos.service.TransferFeeRule;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransferFeeRulesWebMapper {
    TransferFeeRulesWebMapper INSTANCE = Mappers.getMapper(TransferFeeRulesWebMapper.class);

    default FeeRuleResponseDTO toFeeRuleResponse(TransferFeeRule transferFeeRule) {
        return FeeRuleResponseDTO.fromTransferFeeRule(transferFeeRule);
    }
}
