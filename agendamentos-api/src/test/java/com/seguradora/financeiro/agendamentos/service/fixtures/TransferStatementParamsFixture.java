package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;

import java.time.LocalDate;

public class TransferStatementParamsFixture {

    public static TransferStatementParamsDTO validWithoutDestination() {
        TransferStatementParamsDTO params = new TransferStatementParamsDTO();
        params.setSourceAccount("0123456789");
        params.setStartSchedulingDate(LocalDate.of(2026, 12, 1));
        params.setEndSchedulingDate(LocalDate.of(2026, 12, 31));
        params.setStartTransferDate(LocalDate.of(2027, 1, 1));
        params.setEndTransferDate(LocalDate.of(2027, 1, 31));
        return params;
    }

    public static TransferStatementParamsDTO validWithDestination() {
        TransferStatementParamsDTO params = validWithoutDestination();
        params.setDestinationAccount("9876543210");
        return params;
    }
}
