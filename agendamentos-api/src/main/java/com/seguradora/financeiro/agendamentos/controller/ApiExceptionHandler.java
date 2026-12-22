package com.seguradora.financeiro.agendamentos.controller;

import com.seguradora.financeiro.agendamentos.controller.dto.response.ApiErrorDTO;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import com.seguradora.financeiro.agendamentos.exception.AccountNumberNotFoundException;
import com.seguradora.financeiro.agendamentos.exception.InvalidTransferAccountsException;
import com.seguradora.financeiro.agendamentos.exception.TransferFeeRuleNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorDTO> handleValidation(
            MethodArgumentNotValidException exception,
            HttpServletRequest request) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(error.getField(), error.getDefaultMessage())
                );

        exception.getBindingResult()
                .getGlobalErrors()
                .forEach(error ->
                        errors.put(error.getObjectName(), error.getDefaultMessage())
                );

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Erro de validação",
                "Um ou mais campos contêm valores inválidos.",
                errors,
                request
        );
    }

    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            MissingServletRequestParameterException.class,
            HttpMessageNotReadableException.class
    })
    public ResponseEntity<ApiErrorDTO> handleBadRequest(
            Exception exception,
            HttpServletRequest request) {

        log.warn("Requisição inválida: {}", exception.getMessage());

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Requisição inválida",
                "Os parâmetros fornecidos são inválidos ou estão malformados.",
                null,
                request
        );
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<ApiErrorDTO> handleBindException(
            BindException exception,
            HttpServletRequest request) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : exception.getBindingResult().getFieldErrors()) {

            String message;

            if (error.isBindingFailure()
                    && error.getCode() != null
                    && error.getCode().startsWith("typeMismatch")) {

                if ("startSchedulingDate".equals(error.getField())
                        || "endSchedulingDate".equals(error.getField())
                        || "startTransferDate".equals(error.getField())
                        || "endTransferDate".equals(error.getField())) {

                    message = "Formato de data inválido. Formato esperado: yyyy-MM-dd.";
                } else {
                    message = "Valor inválido para este campo.";
                }

            } else {
                message = error.getDefaultMessage();
            }

            errors.put(error.getField(), message);
        }

        for (ObjectError error : exception.getBindingResult().getGlobalErrors()) {
            errors.put("dateRange", error.getDefaultMessage());
        }

        return buildResponse(
                HttpStatus.BAD_REQUEST,
                "Parâmetros de requisição inválidos",
                "Um ou mais parâmetros da requisição contêm valores inválidos.",
                errors,
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorDTO> handleGeneric(
            Exception exception,
            HttpServletRequest request) {

        log.error(
                "Unexpected error processing request [{}]",
                request.getRequestURI(),
                exception
        );

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno do servidor",
                "Ocorreu um erro inesperado ao processar a requisição.",
                null,
                request
        );
    }

    @ExceptionHandler(AccountNumberNotFoundException.class)
    public ResponseEntity<ApiErrorDTO> handleAccountNumberNotFoundException(
            AccountNumberNotFoundException exception,
            HttpServletRequest request) {

        log.warn("Exceção de conta não encontrada: {}", exception.getMessage());

        return buildResponse(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "Conta não encontrada",
                exception.getMessage(),
                null,
                request
        );
    }

    @ExceptionHandler(TransferFeeRuleNotFoundException.class)
    public ResponseEntity<ApiErrorDTO> handleTransferFeeRuleNotFoundException(
            TransferFeeRuleNotFoundException exception,
            HttpServletRequest request) {

        log.warn("Regra de tarifa de transferência não encontrada: {}", exception.getMessage());

        return buildResponse(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "Regra de tarifa de transferência não encontrada",
                exception.getMessage(),
                null,
                request
        );
    }

    @ExceptionHandler(InvalidTransferAccountsException.class)
    public ResponseEntity<ApiErrorDTO> handleInvalidTransferAccountsException(
            InvalidTransferAccountsException exception,
            HttpServletRequest request) {

        log.warn("Contas de transferência inválidas: {}", exception.getMessage());

        return buildResponse(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "Contas de transferência inválidas",
                exception.getMessage(),
                null,
                request
        );
    }

    private ResponseEntity<ApiErrorDTO> buildResponse(
            HttpStatus status,
            String title,
            String detail,
            Map<String, String> errors,
            HttpServletRequest request) {

        ApiErrorDTO body = ApiErrorDTO.builder()
                .type("about:blank")
                .title(title)
                .status(status.value())
                .detail(detail)
                .instance(request.getRequestURI())
                .timestamp(LocalDateTime.now(ZoneId.systemDefault()))
                .errors(errors)
                .build();

        return ResponseEntity.status(status).body(body);
    }
}
