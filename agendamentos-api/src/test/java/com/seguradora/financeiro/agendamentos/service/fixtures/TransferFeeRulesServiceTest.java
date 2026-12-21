package com.seguradora.financeiro.agendamentos.service.fixtures;

import com.seguradora.financeiro.agendamentos.repository.TransferFeeRuleRepository;
import com.seguradora.financeiro.agendamentos.repository.entity.TransferFeeRuleEntity;
import com.seguradora.financeiro.agendamentos.service.TransferFeeRulesServiceImpl;
import com.seguradora.financeiro.agendamentos.service.mapper.TransferFeeRuleMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
@DisplayName("TransferFeeRulesServiceTest")
public class TransferFeeRulesServiceTest {
    @Mock
    TransferFeeRuleRepository transferFeeRuleRepository;

    @Spy
    TransferFeeRuleMapper transferFeeRuleMapper =
            Mappers.getMapper(TransferFeeRuleMapper.class);

    @InjectMocks
    TransferFeeRulesServiceImpl transferFeeRulesService;

    @Test
    @DisplayName("must fetch the fee rules")
    void mustFetchFeeRules() {
        //given
        TransferFeeRuleEntity transferFeeRuleEntity = FeeRuleFixture.feeRule01();

        given(transferFeeRuleRepository.findAll()).willReturn(List.of(transferFeeRuleEntity));

        //when
        var result = transferFeeRulesService.fetchTransferFeeRules();

        // then
        assertEquals(1, result.size());

        then(transferFeeRuleRepository).should(times(1)).findAll();

        //Asserts compare both with decimal precision
        assertEquals(transferFeeRuleEntity.getMinDays(), result.get(0).getMinDays());
        assertEquals(transferFeeRuleEntity.getMaxDays(), result.get(0).getMaxDays());
        assertEquals(transferFeeRuleEntity.getFixedFee(), result.get(0).getFixedFee());
        assertEquals(transferFeeRuleEntity.getPercentage(), result.get(0).getPercentage());
    }
}
