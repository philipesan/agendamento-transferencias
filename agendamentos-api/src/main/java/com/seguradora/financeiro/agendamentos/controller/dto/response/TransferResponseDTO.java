package com.seguradora.financeiro.agendamentos.controller.dto.response;

import com.seguradora.financeiro.agendamentos.service.TransferSchedule;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class TransferResponseDTO {

    private final Long id;
    private final String sourceAccount;
    private final String sourceAccountNumber;
    private final String destinationAccount;
    private final String destinationAccountNumber;
    private final BigDecimal amount;
    private final BigDecimal fee;
    private final LocalDate transferDate;
    private final LocalDate schedulingDate;

    public static TransferResponseDTO fromTransfer(TransferSchedule transferSchedule) {
        return TransferResponseDTO.builder()
                .id(transferSchedule.getId())
                .sourceAccount(transferSchedule.getSourceAccount().getHolderName())
                .sourceAccountNumber(transferSchedule.getSourceAccount().getAccountNumber())
                .destinationAccount(transferSchedule.getDestinationAccount().getHolderName())
                .destinationAccountNumber(transferSchedule.getDestinationAccount().getAccountNumber())
                .amount(transferSchedule.getAmount())
                .fee(transferSchedule.getFee())
                .transferDate(transferSchedule.getTransferDate())
                .schedulingDate(transferSchedule.getSchedulingDate())
                .build();
    }
}