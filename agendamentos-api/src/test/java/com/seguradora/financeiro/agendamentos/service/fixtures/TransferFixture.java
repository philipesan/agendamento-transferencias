package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TransferFixture {

    public static TransferScheduleEntity transfer01() {
        return TransferScheduleEntity.builder()
                .id(1L)
                .sourceAccount(AccountFixture.account01())
                .destinationAccount(AccountFixture.account02())
                .amount(new BigDecimal("1000.00"))
                .fee(new BigDecimal("28.00"))
                .transferDate(LocalDate.of(2026, 12, 21))
                .schedulingDate(LocalDate.of(2026, 12, 21))
                .build();
    }
}