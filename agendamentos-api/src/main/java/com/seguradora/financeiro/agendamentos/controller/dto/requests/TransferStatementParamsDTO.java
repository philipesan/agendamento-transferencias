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
    private LocalDate startSchedulingDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endSchedulingDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startTransferDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endTransferDate;

    @AssertTrue(message = "A data inicial não pode ser posterior à data final.")
    public boolean isValidDateRange() {
        return isValidRange(startSchedulingDate, endSchedulingDate)
                && isValidRange(startTransferDate, endTransferDate);
    }

    private boolean isValidRange(LocalDate startDate, LocalDate endDate) {
        return startDate == null || endDate == null || !startDate.isAfter(endDate);
    }

    public void setDestinationAccount(String destinationAccount) {
        this.destinationAccount = destinationAccount == null
                || destinationAccount.trim().isEmpty()
                ? null
                : destinationAccount.trim();
    }

}
