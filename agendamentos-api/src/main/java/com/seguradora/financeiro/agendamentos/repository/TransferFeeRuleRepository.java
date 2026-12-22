package com.seguradora.financeiro.agendamentos.repository;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferFeeRuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TransferFeeRuleRepository extends JpaRepository<TransferFeeRuleEntity, Long> {

    @Query("SELECT rule FROM TransferFeeRuleEntity rule " +
            "WHERE :days BETWEEN rule.minDays AND rule.maxDays")
    Optional<TransferFeeRuleEntity> findApplicableRule(
            @Param("days") Integer days);
}
