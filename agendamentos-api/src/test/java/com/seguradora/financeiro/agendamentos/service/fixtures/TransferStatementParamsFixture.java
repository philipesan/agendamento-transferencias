package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;

import java.time.LocalDate;

public class TransferStatementParamsFixture {

    public static TransferStatementParamsDTO validWithoutDestination() {
        TransferStatementParamsDTO params = new TransferStatementParamsDTO();
        params.setSourceAccount("0123456789");
        params.setStartDate(LocalDate.of(2026, 12, 1));
        params.setEndDate(LocalDate.of(2026, 12, 31));
        return params;
    }

    public static TransferStatementParamsDTO validWithDestination() {
        TransferStatementParamsDTO params = validWithoutDestination();
        params.setDestinationAccount("9876543210");
        return params;
    }
}