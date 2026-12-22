package com.seguradora.financeiro.agendamentos.utils;


import com.seguradora.financeiro.agendamentos.util.TransferFeeCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;


class TransferFeeCalculatorTest {

    @Test
    @DisplayName("must calculate fixed fee")
    void mustCalculateFixedFee() {
        // given
        BigDecimal amount = new BigDecimal("1000.00");
        BigDecimal fixedFee = new BigDecimal("12.00");
        BigDecimal percentage = BigDecimal.ZERO;

        // when
        BigDecimal result = TransferFeeCalculator.calculate(
                amount, fixedFee, percentage);

        // then
        assertEquals(new BigDecimal("12.00"), result);
    }

    @Test
    @DisplayName("must calculate percentage fee")
    void mustCalculatePercentageFee() {
        // given
        BigDecimal amount = new BigDecimal("1000.00");
        BigDecimal fixedFee = BigDecimal.ZERO;
        BigDecimal percentage = new BigDecimal("0.025");

        // when
        BigDecimal result = TransferFeeCalculator.calculate(
                amount, fixedFee, percentage);

        // then
        assertEquals(new BigDecimal("25.00"), result);
    }

    @Test
    @DisplayName("must calculate combined fee")
    void mustCalculateCombinedFee() {
        // given
        BigDecimal amount = new BigDecimal("1000.00");
        BigDecimal fixedFee = new BigDecimal("3.00");
        BigDecimal percentage = new BigDecimal("0.025");

        // when
        BigDecimal result = TransferFeeCalculator.calculate(
                amount, fixedFee, percentage);

        // then
        assertEquals(new BigDecimal("28.00"), result);
    }

    @Test
    @DisplayName("must round fee using HALF_UP")
    void mustRoundFeeUsingHalfUp() {
        // given
        BigDecimal amount = new BigDecimal("100.00");
        BigDecimal fixedFee = BigDecimal.ZERO;
        BigDecimal percentage = new BigDecimal("0.1255");

        // when
        BigDecimal result = TransferFeeCalculator.calculate(
                amount, fixedFee, percentage);

        // then
        assertEquals(new BigDecimal("12.55"), result);
    }
}

