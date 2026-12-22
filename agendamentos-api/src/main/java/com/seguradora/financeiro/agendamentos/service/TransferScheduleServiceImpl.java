package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferScheduleRequestDTO;
import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;
import com.seguradora.financeiro.agendamentos.exception.AccountNumberNotFoundException;
import com.seguradora.financeiro.agendamentos.exception.InvalidTransferAccountsException;
import com.seguradora.financeiro.agendamentos.exception.TransferFeeRuleNotFoundException;
import com.seguradora.financeiro.agendamentos.repository.AccountRepository;
import com.seguradora.financeiro.agendamentos.repository.TransferFeeRuleRepository;
import com.seguradora.financeiro.agendamentos.repository.TransferScheduleRepository;
import com.seguradora.financeiro.agendamentos.repository.entity.AccountEntity;
import com.seguradora.financeiro.agendamentos.repository.entity.TransferFeeRuleEntity;
import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import com.seguradora.financeiro.agendamentos.service.mapper.TransferScheduleMapper;
import com.seguradora.financeiro.agendamentos.util.TransferFeeCalculator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransferScheduleServiceImpl implements TransferScheduleService{

    private final TransferScheduleRepository transferScheduleRepository;
    private final AccountRepository accountRepository;
    private final TransferFeeRuleRepository transferFeeRuleRepository;
    private final TransferScheduleMapper transferScheduleMapper;


    public Page<TransferSchedule> getStatement(
            TransferStatementParamsDTO params,
            Pageable pageable) {

        Long sourceAccountId = null;
        Long destinationAccountId = null;

        if (Objects.nonNull(params.getSourceAccount())) {
            sourceAccountId = getAccount(params.getSourceAccount()).getId();
        }

        if (Objects.nonNull(params.getDestinationAccount())) {
            destinationAccountId = getAccount(params.getDestinationAccount()).getId();
        }

        return transferScheduleRepository.findStatement(
                        sourceAccountId,
                        destinationAccountId,
                        params.getStartSchedulingDate(),
                        params.getEndSchedulingDate(),
                        params.getStartTransferDate(),
                        params.getEndTransferDate(),
                        pageable
                )
                .map(transferScheduleMapper::toTransferSchedule);
    }

    @Override
    @Transactional
    public TransferSchedule schedule(TransferScheduleRequestDTO params) {

        log.info("Started Scheduling Transference");

        log.info("Validating Users");
        AccountEntity sourceAccount = getAccount(params.getSourceAccount());
        log.debug(String.format("Source User %s found", params.getSourceAccount()));

        AccountEntity destinationAccount = getAccount(params.getDestinationAccount());
        log.debug(String.format("Destination User %s found", params.getSourceAccount()));

        validateAccounts(sourceAccount, destinationAccount);

        log.info("Validating Date");
        long days = ChronoUnit.DAYS.between(
                LocalDate.now(ZoneId.systemDefault()),
                params.getTransferDate()
        );

        log.info("Validating Fee");
        TransferFeeRuleEntity feeRule = transferFeeRuleRepository
                .findApplicableRule(Math.toIntExact(days))
                .orElseThrow(TransferFeeRuleNotFoundException::new);

        log.info("Calculating Fee");
        BigDecimal fee = TransferFeeCalculator.calculate(
                params.getAmount(),
                feeRule.getFixedFee(),
                feeRule.getPercentage()
        );

        log.info("Persisting Transference");
        TransferScheduleEntity savedEntity = transferScheduleRepository.save(TransferScheduleEntity.builder()
                        .sourceAccount(sourceAccount)
                        .destinationAccount(destinationAccount)
                        .amount(params.getAmount())
                        .fee(fee)
                        .transferDate(params.getTransferDate())
                        .schedulingDate(LocalDate.now(ZoneId.systemDefault()))
                        .build());

        return transferScheduleMapper.toTransferSchedule(savedEntity);
    }

    private void validateAccounts(
            AccountEntity sourceAccount,
            AccountEntity destinationAccount) {

        if (Objects.equals(sourceAccount.getId(), destinationAccount.getId())) {
            throw new InvalidTransferAccountsException();
        }
    }

    private AccountEntity getAccount(String accountNumber) {
        return accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNumberNotFoundException(accountNumber));
    }
}
