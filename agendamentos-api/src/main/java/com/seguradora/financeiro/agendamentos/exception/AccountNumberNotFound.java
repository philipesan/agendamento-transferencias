package com.seguradora.financeiro.agendamentos.exception;

import lombok.Getter;

@Getter
public class AccountNumberNotFound extends RuntimeException {

    private final String accountNumber;

    public AccountNumberNotFound(String accountNumber) {
        super("Account Not Found: " + accountNumber);
        this.accountNumber = accountNumber;
    }
}
