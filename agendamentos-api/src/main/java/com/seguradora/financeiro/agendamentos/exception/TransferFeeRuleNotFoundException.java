package com.seguradora.financeiro.agendamentos.exception;

public class TransferFeeRuleNotFoundException extends RuntimeException {

    public TransferFeeRuleNotFoundException() {
        super("Nenhuma regra de tarifa de transferência aplicável foi encontrada.");
    }
}
