package com.seguradora.financeiro.agendamentos.service.mapper;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferFeeRuleEntity;
import com.seguradora.financeiro.agendamentos.service.TransferFeeRule;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransferFeeRuleMapper {
    TransferFeeRuleMapper INSTANCE = Mappers.getMapper(TransferFeeRuleMapper.class);

    default TransferFeeRule toTransferFeeRule(TransferFeeRuleEntity entity) {
        return TransferFeeRule.of(entity);
    }
}
