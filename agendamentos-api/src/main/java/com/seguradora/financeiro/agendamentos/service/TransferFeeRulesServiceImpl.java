package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.repository.TransferFeeRuleRepository;
import com.seguradora.financeiro.agendamentos.service.mapper.TransferFeeRuleMapper;
import java.util.List;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransferFeeRulesServiceImpl implements TransferFeeRulesService {
  private final TransferFeeRuleMapper transferFeeRuleMapper;
  private final TransferFeeRuleRepository transferFeeRuleRepository;

  @Override
  public List<TransferFeeRule> fetchTransferFeeRules() {
    return transferFeeRuleRepository.findAll().stream()
            .map(transferFeeRuleMapper::toTransferFeeRule)
            .collect(Collectors.toList());
  }
}
