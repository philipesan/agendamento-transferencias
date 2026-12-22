package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.repository.entity.AccountEntity;

public class AccountFixture {

    public static Long ACCOUNT_1_ID = 1L;
    public static String ACCOUNT_1_NUMBER = "0123456789";
    public static String ACCOUNT_1_NAME = "SEGURADORA TOKYO MARINE";
    public static String ACCOUNT_1_DOCUMENT = "12345678000199";

    public static Long ACCOUNT_2_ID = 2L;
    public static String ACCOUNT_2_NUMBER = "9876543210";
    public static String ACCOUNT_2_NAME = "MARIA APARECIDA SOUZA";
    public static String ACCOUNT_2_DOCUMENT = "12345678901";


    public static AccountEntity account01() {
        return AccountEntity.builder()
                .id(ACCOUNT_1_ID)
                .accountNumber(ACCOUNT_1_NUMBER)
                .holderName(ACCOUNT_1_NAME)
                .document(ACCOUNT_1_DOCUMENT)
                .build();
    }

    public static AccountEntity account02() {
        return AccountEntity.builder()
                .id(ACCOUNT_2_ID)
                .accountNumber(ACCOUNT_2_NUMBER)
                .holderName(ACCOUNT_2_NAME)
                .document(ACCOUNT_2_DOCUMENT)
                .build();
    }
}