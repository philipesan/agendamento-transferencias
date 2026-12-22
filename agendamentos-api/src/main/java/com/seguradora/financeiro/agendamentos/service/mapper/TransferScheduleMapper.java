package com.seguradora.financeiro.agendamentos.service.mapper;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import com.seguradora.financeiro.agendamentos.service.TransferSchedule;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransferScheduleMapper {
    TransferScheduleMapper INSTANCE = Mappers.getMapper(TransferScheduleMapper.class);

    default TransferSchedule toTransferSchedule(TransferScheduleEntity entity) {
    return TransferSchedule.fromTransferEntity(entity);
    }
}
