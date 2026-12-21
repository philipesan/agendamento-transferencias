package com.seguradora.financeiro.agendamentos.repository;

import com.seguradora.financeiro.agendamentos.repository.entity.TransferScheduleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface TransferScheduleRepository extends JpaRepository<TransferScheduleEntity, Long> {

    @Query(
            value =
                    "SELECT t FROM TransferScheduleEntity t " +
                            "JOIN FETCH t.sourceAccount " +
                            "JOIN FETCH t.destinationAccount " +
                            "WHERE t.sourceAccount.id = :sourceAccount " +
                            "AND (:destinationAccount IS NULL OR " +
                            "t.destinationAccount.id = :destinationAccount) " +
                            "AND (:startDate IS NULL OR t.schedulingDate >= :startDate) " +
                            "AND (:endDate IS NULL OR t.schedulingDate <= :endDate)",
            countQuery =
                    "SELECT COUNT(t) FROM TransferScheduleEntity t " +
                            "WHERE t.sourceAccount.id = :sourceAccount " +
                            "AND (:destinationAccount IS NULL OR " +
                            "t.destinationAccount.id = :destinationAccount) " +
                            "AND (:startDate IS NULL OR t.schedulingDate >= :startDate) " +
                            "AND (:endDate IS NULL OR t.schedulingDate <= :endDate)"
    )
    Page<TransferScheduleEntity> findStatement(
            @Param("sourceAccount") Long sourceAccount,
            @Param("destinationAccount") Long destinationAccount,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable
    );
}
