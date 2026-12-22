package com.seguradora.financeiro.agendamentos.exception;

public class InvalidTransferAccountsException extends RuntimeException {
    public InvalidTransferAccountsException() {
        super("As contas de origem e destino devem ser diferentes.");
    }
}
