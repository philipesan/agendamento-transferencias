package com.seguradora.financeiro.agendamentos.exception;

public class TransferFeeRuleNotFoundException extends RuntimeException {

    public TransferFeeRuleNotFoundException() {
        super("No applicable transfer fee rule was found.");
    }
}
