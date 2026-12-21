package com.seguradora.financeiro.agendamentos.controller.mapper;

import com.seguradora.financeiro.agendamentos.controller.dto.response.TransferResponseDTO;
import com.seguradora.financeiro.agendamentos.service.TransferSchedule;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransferWebMapper {
    TransferWebMapper INSTANCE = Mappers.getMapper(TransferWebMapper.class);

    default TransferResponseDTO toTransferResponseDTO(TransferSchedule transferSchedule) {
        return TransferResponseDTO.fromTransfer(transferSchedule);
    }
}
