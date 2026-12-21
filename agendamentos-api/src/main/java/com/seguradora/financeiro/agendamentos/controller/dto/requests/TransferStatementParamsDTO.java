package com.seguradora.financeiro.agendamentos.controller.dto.requests;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.AssertTrue;
import java.time.LocalDate;

@Getter
@Setter
public class TransferStatementParamsDTO {

    private String sourceAccount;
    private String destinationAccount;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

    @AssertTrue(message = "The start date cannot be lower than the end date")
    public boolean isValidDateRange() {
        if (startDate == null || endDate == null) {
            return true;
        }

        return !startDate.isAfter(endDate);
    }

    public void setDestinationAccount(String destinationAccount) {
        this.destinationAccount = destinationAccount == null
                || destinationAccount.trim().isEmpty()
                ? null
                : destinationAccount.trim();
    }

}
