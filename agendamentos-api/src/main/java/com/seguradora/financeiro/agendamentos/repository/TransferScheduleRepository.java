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
                            "WHERE (:sourceAccount IS NULL OR " +
                            "t.sourceAccount.id = :sourceAccount) " +
                            "AND (:destinationAccount IS NULL OR " +
                            "t.destinationAccount.id = :destinationAccount) " +
                            "AND (:startSchedulingDate IS NULL OR " +
                            "t.schedulingDate >= :startSchedulingDate) " +
                            "AND (:endSchedulingDate IS NULL OR " +
                            "t.schedulingDate <= :endSchedulingDate) " +
                            "AND (:startTransferDate IS NULL OR " +
                            "t.transferDate >= :startTransferDate) " +
                            "AND (:endTransferDate IS NULL OR " +
                            "t.transferDate <= :endTransferDate)",
            countQuery =
                    "SELECT COUNT(t) FROM TransferScheduleEntity t " +
                            "WHERE (:sourceAccount IS NULL OR " +
                            "t.sourceAccount.id = :sourceAccount) " +
                            "AND (:destinationAccount IS NULL OR " +
                            "t.destinationAccount.id = :destinationAccount) " +
                            "AND (:startSchedulingDate IS NULL OR " +
                            "t.schedulingDate >= :startSchedulingDate) " +
                            "AND (:endSchedulingDate IS NULL OR " +
                            "t.schedulingDate <= :endSchedulingDate) " +
                            "AND (:startTransferDate IS NULL OR " +
                            "t.transferDate >= :startTransferDate) " +
                            "AND (:endTransferDate IS NULL OR " +
                            "t.transferDate <= :endTransferDate)"
    )
    Page<TransferScheduleEntity> findStatement(
            @Param("sourceAccount") Long sourceAccount,
            @Param("destinationAccount") Long destinationAccount,
            @Param("startSchedulingDate") LocalDate startSchedulingDate,
            @Param("endSchedulingDate") LocalDate endSchedulingDate,
            @Param("startTransferDate") LocalDate startTransferDate,
            @Param("endTransferDate") LocalDate endTransferDate,
            Pageable pageable
    );
}
