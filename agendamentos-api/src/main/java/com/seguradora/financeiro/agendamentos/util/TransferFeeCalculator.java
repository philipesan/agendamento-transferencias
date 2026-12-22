package com.seguradora.financeiro.agendamentos.util;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class TransferFeeCalculator {

    private TransferFeeCalculator() {
        /* This utility class should not be instantiated */
    }

    private static final int SCALE = 2;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    public static BigDecimal calculate(
            BigDecimal amount,
            BigDecimal fixedFee,
            BigDecimal percentage) {

        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(fixedFee, "Fixed fee cannot be null");
        Objects.requireNonNull(percentage, "Percentage cannot be null");

        BigDecimal percentageFee = amount.multiply(percentage);

        return fixedFee
                .add(percentageFee)
                .setScale(SCALE, ROUNDING_MODE);
    }
}

