package com.seguradora.financeiro.agendamentos.exception;

public class InvalidTransferAccountsException extends RuntimeException {
    public InvalidTransferAccountsException() {
        super("Source and destination accounts must be different.");
    }
}
