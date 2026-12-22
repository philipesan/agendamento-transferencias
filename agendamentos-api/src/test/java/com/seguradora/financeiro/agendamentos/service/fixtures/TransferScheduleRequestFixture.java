package com.seguradora.financeiro.agendamentos.service.fixtures;


import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferScheduleRequestDTO;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransferScheduleRequestFixture {

    public static final String SOURCE_ACCOUNT = "0123456789";
    public static final String DESTINATION_ACCOUNT = "9876543210";
    public static final BigDecimal AMOUNT = new BigDecimal("1000.00");
    public static final LocalDate TRANSFER_DATE = LocalDate.now().plusDays(5);

    public static TransferScheduleRequestDTO validRequest() {
        TransferScheduleRequestDTO dto = new TransferScheduleRequestDTO();

        dto.setSourceAccount(SOURCE_ACCOUNT);
        dto.setDestinationAccount(DESTINATION_ACCOUNT);
        dto.setAmount(AMOUNT);
        dto.setTransferDate(TRANSFER_DATE);

        return dto;
    }
}
