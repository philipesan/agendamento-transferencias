package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;
import com.seguradora.financeiro.agendamentos.exception.AccountNumberNotFound;
import com.seguradora.financeiro.agendamentos.repository.AccountRepository;
import com.seguradora.financeiro.agendamentos.repository.TransferScheduleRepository;
import com.seguradora.financeiro.agendamentos.repository.entity.AccountEntity;
import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import com.seguradora.financeiro.agendamentos.service.fixtures.AccountFixture;
import com.seguradora.financeiro.agendamentos.service.fixtures.TransferFixture;
import com.seguradora.financeiro.agendamentos.service.fixtures.TransferStatementParamsFixture;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class TransferScheduleServiceTest {

    @Mock
    TransferScheduleRepository transferScheduleRepository;

    @Mock
    AccountRepository accountRepository;

    @InjectMocks
    TransferScheduleServiceImpl transferScheduleService;

    @Test
    @DisplayName("must fetch transfer statement without destination account")
    void mustFetchStatementWithoutDestinationAccount() {
        // given
        AccountEntity sourceAccount = AccountFixture.account01();

        TransferScheduleEntity transferEntity = TransferFixture.transfer01();

        Pageable pageable = PageRequest.of(0, 10);

        TransferStatementParamsDTO params = TransferStatementParamsFixture.validWithoutDestination();

        given(accountRepository.findByAccountNumber(sourceAccount.getAccountNumber()))
                .willReturn(Optional.of(sourceAccount));

        given(transferScheduleRepository.findStatement(
                sourceAccount.getId(),
                null,
                params.getStartDate(),
                params.getEndDate(),
                pageable
        )).willReturn(new PageImpl<>(List.of(transferEntity), pageable, 1));

        // when
        Page<TransferSchedule> result =
                transferScheduleService.getStatement(params, pageable);

        // then
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getContent().size());

        then(accountRepository).should(times(1))
                .findByAccountNumber(sourceAccount.getAccountNumber());

        then(transferScheduleRepository).should(times(1))
                .findStatement(
                        sourceAccount.getId(),
                        null,
                        params.getStartDate(),
                        params.getEndDate(),
                        pageable
                );

        assertEquals(transferEntity.getAmount(), result.getContent().get(0).getAmount());
        assertEquals(transferEntity.getFee(), result.getContent().get(0).getFee());
    }

    @Test
    @DisplayName("must fetch transfer statement with destination account")
    void mustFetchStatementWithDestinationAccount() {
        // given
        AccountEntity sourceAccount = AccountFixture.account01();
        AccountEntity destinationAccount = AccountFixture.account02();

        Pageable pageable = PageRequest.of(0, 10);

        TransferScheduleEntity transferEntity = TransferFixture.transfer01();

        TransferStatementParamsDTO params =
                TransferStatementParamsFixture.validWithDestination();

        given(accountRepository.findByAccountNumber(sourceAccount.getAccountNumber()))
                .willReturn(Optional.of(sourceAccount));

        given(accountRepository.findByAccountNumber(destinationAccount.getAccountNumber()))
                .willReturn(Optional.of(destinationAccount));

        given(transferScheduleRepository.findStatement(
                sourceAccount.getId(),
                destinationAccount.getId(),
                params.getStartDate(),
                params.getEndDate(),
                pageable
        )).willReturn(new PageImpl<>(List.of(transferEntity), pageable, 1));

        // when
        Page<TransferSchedule> result =
                transferScheduleService.getStatement(params, pageable);

        // then
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getContent().size());

        then(accountRepository).should(times(1))
                .findByAccountNumber(sourceAccount.getAccountNumber());

        then(accountRepository).should(times(1))
                .findByAccountNumber(destinationAccount.getAccountNumber());

        then(transferScheduleRepository).should(times(1))
                .findStatement(
                        sourceAccount.getId(),
                        destinationAccount.getId(),
                        params.getStartDate(),
                        params.getEndDate(),
                        pageable
                );

        assertEquals(transferEntity.getAmount(), result.getContent().get(0).getAmount());
        assertEquals(transferEntity.getFee(), result.getContent().get(0).getFee());
    }

    @Test
    @DisplayName("must throw exception when source account does not exist")
    void mustThrowExceptionWhenSourceAccountDoesNotExist() {
        // given
        TransferStatementParamsDTO params =
                TransferStatementParamsFixture.validWithoutDestination();

        Pageable pageable = PageRequest.of(0, 10);

        given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                .willReturn(Optional.empty());

        // when / then
        assertThrows(
                AccountNumberNotFound.class,
                () -> transferScheduleService.getStatement(params, pageable)
        );

        then(transferScheduleRepository).shouldHaveNoInteractions();
    }
}