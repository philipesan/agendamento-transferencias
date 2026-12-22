package com.seguradora.financeiro.agendamentos.controller.dto.requests;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Digits;
import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TransferScheduleRequestDTO {

    @NotBlank(message = "Source account is required.")
    @Pattern(
            regexp = "\\d{10}",
            message = "Source account must contain exactly 10 digits."
    )
    private String sourceAccount;

    @NotBlank(message = "Destination account is required.")
    @Pattern(
            regexp = "\\d{10}",
            message = "Destination account must contain exactly 10 digits."
    )
    private String destinationAccount;

    @NotNull(message = "Transfer amount is required.")
    @DecimalMin(
            value = "0.00",
            inclusive = false,
            message = "Transfer amount must be greater than zero."
    )
    @Digits(
            integer = 17,
            fraction = 2,
            message = "Transfer amount must have at most 2 decimal places."
    )
    private BigDecimal amount;

    @NotNull(message = "Transfer date is required.")
    @FutureOrPresent(message = "Transfer date cannot be in the past.")
    private LocalDate transferDate;
}
