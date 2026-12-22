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

    @NotBlank(message = "A conta de origem é obrigatória.")
    @Pattern(
            regexp = "\\d{10}",
            message = "A conta de origem deve conter exatamente 10 dígitos."
    )
    private String sourceAccount;

    @NotBlank(message = "A conta de destino é obrigatória.")
    @Pattern(
            regexp = "\\d{10}",
            message = "A conta de destino deve conter exatamente 10 dígitos."
    )
    private String destinationAccount;

    @NotNull(message = "O valor da transferência é obrigatório.")
    @DecimalMin(
            value = "0.00",
            inclusive = false,
            message = "O valor da transferência deve ser maior que zero."
    )
    @Digits(
            integer = 17,
            fraction = 2,
            message = "O valor da transferência deve ter no máximo 2 casas decimais."
    )
    private BigDecimal amount;

    @NotNull(message = "A data da transferência é obrigatória.")
    @FutureOrPresent(message = "A data da transferência não pode estar no passado.")
    private LocalDate transferDate;
}
