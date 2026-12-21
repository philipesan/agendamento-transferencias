package com.seguradora.financeiro.agendamentos.controller;

import com.seguradora.financeiro.agendamentos.controller.dto.response.FeeRulesResponseDTO;
import com.seguradora.financeiro.agendamentos.controller.mapper.TransferFeeRulesWebMapper;
import com.seguradora.financeiro.agendamentos.service.TransferFeeRulesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/fee-rules")
@RequiredArgsConstructor
public class TransferFeeRulesController {

    private final TransferFeeRulesService transferFeeRulesService;
    private final TransferFeeRulesWebMapper transferFeeRulesWebMapper;

    @GetMapping
    public ResponseEntity<FeeRulesResponseDTO> getFeeRules() {
        return ResponseEntity.ok(FeeRulesResponseDTO.builder()
                .feeRules(transferFeeRulesService.fetchTransferFeeRules()
                        .stream()
                        .map(transferFeeRulesWebMapper::toFeeRuleResponse)
                        .collect(Collectors.toList()))
                .build());
    };
}
