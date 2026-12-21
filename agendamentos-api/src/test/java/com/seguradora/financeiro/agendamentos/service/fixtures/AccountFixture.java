package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.repository.entity.AccountEntity;

public class AccountFixture {

    public static AccountEntity account01() {
        return AccountEntity.builder()
                .id(1L)
                .accountNumber("0123456789")
                .holderName("SEGURADORA TOKYO MARINE")
                .document("12345678000199")
                .build();
    }

    public static AccountEntity account02() {
        return AccountEntity.builder()
                .id(2L)
                .accountNumber("9876543210")
                .holderName("MARIA APARECIDA SOUZA")
                .document("12345678901")
                .build();
    }
}