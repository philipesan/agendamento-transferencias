package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;
import com.seguradora.financeiro.agendamentos.exception.AccountNumberNotFound;
import com.seguradora.financeiro.agendamentos.repository.AccountRepository;
import com.seguradora.financeiro.agendamentos.repository.TransferScheduleRepository;
import com.seguradora.financeiro.agendamentos.repository.entity.AccountEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TransferScheduleServiceImpl implements TransferScheduleService{

    private final TransferScheduleRepository transferScheduleRepository;
    private final AccountRepository accountRepository;

    public Page<TransferSchedule> getStatement(
            TransferStatementParamsDTO params,
            Pageable pageable) {

        AccountEntity sourceAccount = getAccount(params.getSourceAccount());
        Long destinationAccountId = null;

        if (Objects.nonNull(params.getDestinationAccount())) {
            destinationAccountId = getAccount(params.getDestinationAccount()).getId();
        }

        return transferScheduleRepository.findStatement(
                        sourceAccount.getId(),
                        destinationAccountId,
                        params.getStartDate(),
                        params.getEndDate(),
                        pageable
                )
                .map(TransferSchedule::fromTransferEntity);
    }

    private AccountEntity getAccount(String accountNumber) {
        return accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNumberNotFound(accountNumber));
    }
}
