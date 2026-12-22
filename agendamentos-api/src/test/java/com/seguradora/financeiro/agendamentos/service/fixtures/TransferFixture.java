package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TransferFixture {

    public static final Long ID = 1L;
    public static final BigDecimal AMOUNT = new BigDecimal("1000.00");
    public static final BigDecimal FEE = new BigDecimal("28.00");

    public static final LocalDate TRANSFER_DATE =
            LocalDate.of(2026, 12, 21);

    public static final LocalDate SCHEDULING_DATE =
            LocalDate.of(2026, 12, 21);

    public static TransferScheduleEntity transfer01() {
        return TransferScheduleEntity.builder()
                .id(ID)
                .sourceAccount(AccountFixture.account01())
                .destinationAccount(AccountFixture.account02())
                .amount(AMOUNT)
                .fee(FEE)
                .transferDate(TRANSFER_DATE)
                .schedulingDate(SCHEDULING_DATE)
                .build();
    }
}