package com.seguradora.financeiro.agendamentos.service;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferScheduleRequestDTO;
import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransferScheduleService {
    Page<TransferSchedule> getStatement(TransferStatementParamsDTO params, Pageable pageable);
    TransferSchedule schedule(TransferScheduleRequestDTO params);
}
