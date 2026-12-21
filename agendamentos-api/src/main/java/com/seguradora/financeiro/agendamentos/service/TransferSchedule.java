package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class TransferSchedule {

    private final Long id;
    private final Account sourceAccount;
    private final Account destinationAccount;
    private final BigDecimal amount;
    private final BigDecimal fee;
    private final LocalDate transferDate;
    private final LocalDate schedulingDate;

    public static TransferSchedule fromTransferEntity(TransferScheduleEntity entity) {
        return TransferSchedule.builder()
            .id(entity.getId())
            .sourceAccount(Account.fromAccountHolderEntity(entity.getSourceAccount()))
            .destinationAccount(Account.fromAccountHolderEntity(entity.getDestinationAccount()))
            .amount(entity.getAmount())
            .fee(entity.getFee())
            .transferDate(entity.getTransferDate())
            .schedulingDate(entity.getSchedulingDate())
        .build();
    }
}
