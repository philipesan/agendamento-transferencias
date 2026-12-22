package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.repository.entity.AccountEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class Account {
    private Long id;
    private String accountNumber;
    private String holderName;
    private String document;

    public static Account fromAccountHolderEntity(AccountEntity entity) {
    return Account.builder()
        .id(entity.getId())
        .accountNumber(entity.getAccountNumber())
        .holderName(entity.getHolderName())
        .document(entity.getDocument())
        .build();
    }
}
