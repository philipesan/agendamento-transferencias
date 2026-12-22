package com.seguradora.financeiro.agendamentos.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.times;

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
import com.seguradora.financeiro.agendamentos.service.fixtures.AccountFixture;
import com.seguradora.financeiro.agendamentos.service.fixtures.FeeRuleFixture;
import com.seguradora.financeiro.agendamentos.service.fixtures.TransferFixture;
import com.seguradora.financeiro.agendamentos.service.fixtures.TransferScheduleRequestFixture;
import com.seguradora.financeiro.agendamentos.service.fixtures.TransferStatementParamsFixture;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.seguradora.financeiro.agendamentos.service.mapper.TransferScheduleMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class TransferScheduleServiceTest {

    @Mock
    TransferScheduleRepository transferScheduleRepository;

    @Spy
    TransferScheduleMapper transferScheduleMapper =
            Mappers.getMapper(TransferScheduleMapper.class);

    @Mock
    AccountRepository accountRepository;

    @Mock
    TransferFeeRuleRepository transferFeeRuleRepository;


    @InjectMocks
    TransferScheduleServiceImpl transferScheduleService;

    @Nested
    class Statement {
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
                    params.getStartSchedulingDate(),
                    params.getEndSchedulingDate(),
                    params.getStartTransferDate(),
                    params.getEndTransferDate(),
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
                            params.getStartSchedulingDate(),
                            params.getEndSchedulingDate(),
                            params.getStartTransferDate(),
                            params.getEndTransferDate(),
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
                    params.getStartSchedulingDate(),
                    params.getEndSchedulingDate(),
                    params.getStartTransferDate(),
                    params.getEndTransferDate(),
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
                            params.getStartSchedulingDate(),
                            params.getEndSchedulingDate(),
                            params.getStartTransferDate(),
                            params.getEndTransferDate(),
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
                    AccountNumberNotFoundException.class,
                    () -> transferScheduleService.getStatement(params, pageable)
            );

            then(transferScheduleRepository).shouldHaveNoInteractions();
        }

        @Test
        @DisplayName("must throw exception when destination account does not exist")
        void mustThrowExceptionWhenDestinationAccountDoesNotExist() {
            // given
            AccountEntity sourceAccount = AccountFixture.account01();

            TransferStatementParamsDTO params =
                    TransferStatementParamsFixture.validWithDestination();

            Pageable pageable = PageRequest.of(0, 10);

            given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                    .willReturn(Optional.of(sourceAccount));

            given(accountRepository.findByAccountNumber(params.getDestinationAccount()))
                    .willReturn(Optional.empty());


            // when / then
            assertThrows(
                    AccountNumberNotFoundException.class,
                    () -> transferScheduleService.getStatement(params, pageable)
            );

            then(transferScheduleRepository).shouldHaveNoInteractions();
        }
    }

    @Nested
    class Scheduling {
        @Test
        @DisplayName("must schedule a transfer successfully")
        void mustScheduleTransferSuccessfully() {
            // given
            TransferScheduleRequestDTO params =
                    TransferScheduleRequestFixture.validRequest();

            AccountEntity sourceAccount = AccountFixture.account01();
            AccountEntity destinationAccount = AccountFixture.account02();

            TransferFeeRuleEntity feeRule = FeeRuleFixture.feeRule01();

            given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                    .willReturn(Optional.of(sourceAccount));

            given(accountRepository.findByAccountNumber(params.getDestinationAccount()))
                    .willReturn(Optional.of(destinationAccount));

            given(transferFeeRuleRepository.findApplicableRule(anyInt()))
                    .willReturn(Optional.of(feeRule));

            given(transferScheduleRepository.save(any(TransferScheduleEntity.class)))
                    .willAnswer(invocation -> {
                        TransferScheduleEntity entity = invocation.getArgument(0);
                        entity.setId(TransferFixture.ID);
                        return entity;
                    });

            // when
            TransferSchedule result = transferScheduleService.schedule(params);

            // then
            ArgumentCaptor<TransferScheduleEntity> captor =
                    ArgumentCaptor.forClass(TransferScheduleEntity.class);

            then(transferScheduleRepository)
                    .should(times(1))
                    .save(captor.capture());

            TransferScheduleEntity savedEntity = captor.getValue();

            TransferScheduleEntity expected =
                    TransferFixture.transfer01();

            assertAll(
                    () -> assertNotNull(result),
                    () -> assertEquals(expected.getId(), result.getId()),
                    () -> assertEquals(
                            expected.getSourceAccount().getId(),
                            savedEntity.getSourceAccount().getId()),
                    () -> assertEquals(
                            expected.getDestinationAccount().getId(),
                            savedEntity.getDestinationAccount().getId()),
                    () -> assertEquals(
                            expected.getAmount(),
                            savedEntity.getAmount()),
                    () -> assertEquals(
                            expected.getFee(),
                            savedEntity.getFee()),
                    () -> assertEquals(
                            params.getTransferDate(),
                            savedEntity.getTransferDate()),
                    () -> assertEquals(
                            LocalDate.now(),
                            savedEntity.getSchedulingDate())
            );

            then(accountRepository)
                    .should(times(1))
                    .findByAccountNumber(params.getSourceAccount());

            then(accountRepository)
                    .should(times(1))
                    .findByAccountNumber(params.getDestinationAccount());

            then(transferFeeRuleRepository)
                    .should(times(1))
                    .findApplicableRule(anyInt());
        }

        @Test
        @DisplayName("must reject transfer when source account does not exist")
        void mustRejectTransferWhenSourceAccountDoesNotExist() {
            // given
            TransferScheduleRequestDTO params =
                    TransferScheduleRequestFixture.validRequest();

            given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                    .willReturn(Optional.empty());

            // when
            assertThrows(
                    AccountNumberNotFoundException.class,
                    () -> transferScheduleService.schedule(params)
            );

            // then
            then(accountRepository).should(times(1))
                    .findByAccountNumber(params.getSourceAccount());

            then(accountRepository).shouldHaveNoMoreInteractions();
            then(transferFeeRuleRepository).shouldHaveNoInteractions();
            then(transferScheduleRepository).shouldHaveNoInteractions();
        }

        @Test
        @DisplayName("must reject transfer when destination account does not exist")
        void mustRejectTransferWhenDestinationAccountDoesNotExist() {
            // given
            AccountEntity sourceAccount = AccountFixture.account01();

            TransferScheduleRequestDTO params =
                    TransferScheduleRequestFixture.validRequest();

            given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                    .willReturn(Optional.of(sourceAccount));

            given(accountRepository.findByAccountNumber(params.getDestinationAccount()))
                    .willReturn(Optional.empty());

            // when
            assertThrows(
                    AccountNumberNotFoundException.class,
                    () -> transferScheduleService.schedule(params)
            );

            // then
            then(transferFeeRuleRepository).shouldHaveNoInteractions();
            then(transferScheduleRepository).shouldHaveNoInteractions();
        }

        @Test
        @DisplayName("must reject transfer between identical accounts")
        void mustRejectTransferBetweenIdenticalAccounts() {
            // given
            AccountEntity sourceAccount = AccountFixture.account01();
            AccountEntity destinationAccount = AccountFixture.account01();

            TransferScheduleRequestDTO params =
                    TransferScheduleRequestFixture.validRequest();

            given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                    .willReturn(Optional.of(sourceAccount));

            given(accountRepository.findByAccountNumber(params.getDestinationAccount()))
                    .willReturn(Optional.of(destinationAccount));

            // when
            assertThrows(
                    InvalidTransferAccountsException.class,
                    () -> transferScheduleService.schedule(params)
            );

            // then
            then(transferFeeRuleRepository).shouldHaveNoInteractions();
            then(transferScheduleRepository).shouldHaveNoInteractions();
        }

        @Test
        @DisplayName("must reject transfer when no fee rule is applicable")
        void mustRejectTransferWhenNoFeeRuleIsApplicable() {
            // given
            AccountEntity sourceAccount = AccountFixture.account01();
            AccountEntity destinationAccount = AccountFixture.account02();

            TransferScheduleRequestDTO params =
                    TransferScheduleRequestFixture.validRequest();

            given(accountRepository.findByAccountNumber(params.getSourceAccount()))
                    .willReturn(Optional.of(sourceAccount));

            given(accountRepository.findByAccountNumber(params.getDestinationAccount()))
                    .willReturn(Optional.of(destinationAccount));

            given(transferFeeRuleRepository.findApplicableRule(anyInt()))
                    .willReturn(Optional.empty());

            // when
            assertThrows(
                    TransferFeeRuleNotFoundException.class,
                    () -> transferScheduleService.schedule(params)
            );

            // then
            then(transferScheduleRepository).shouldHaveNoInteractions();
        }
    }
}
