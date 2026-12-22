package com.seguradora.financeiro.agendamentos.exception;

import lombok.Getter;

@Getter
public class AccountNumberNotFoundException extends RuntimeException {

    private final String accountNumber;

    public AccountNumberNotFoundException(String accountNumber) {
        super("Conta não encontrada: " + accountNumber);
        this.accountNumber = accountNumber;
    }
}
