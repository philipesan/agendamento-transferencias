package com.seguradora.financeiro.agendamentos.controller.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ApiErrorDTO {

    private final String type;
    private final String title;
    private final Integer status;
    private final String detail;
    private final String instance;
    private final LocalDateTime timestamp;
    private final Map<String, String> errors;
}