package com.seguradora.financeiro.agendamentos.controller;

import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferScheduleRequestDTO;
import com.seguradora.financeiro.agendamentos.controller.dto.requests.TransferStatementParamsDTO;
import com.seguradora.financeiro.agendamentos.controller.dto.response.PageResponseDTO;
import com.seguradora.financeiro.agendamentos.controller.dto.response.TransferResponseDTO;
import com.seguradora.financeiro.agendamentos.controller.mapper.TransferWebMapper;
import com.seguradora.financeiro.agendamentos.service.TransferScheduleServiceImpl;
import javax.validation.Valid;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/transfers")
@RequiredArgsConstructor
public class TransferScheduleController {

  private final TransferScheduleServiceImpl transferScheduleService;
  private final TransferWebMapper transferWebMapper;

  @GetMapping
  public ResponseEntity<PageResponseDTO<TransferResponseDTO>> getStatement(
      @Valid @ModelAttribute TransferStatementParamsDTO params,
      @PageableDefault(size = 10, sort = "schedulingDate", direction = Sort.Direction.DESC)
          Pageable pageable) {

    Page<TransferResponseDTO> response =
        transferScheduleService
            .getStatement(params, withStableSort(pageable))
            .map(transferWebMapper::toTransferResponseDTO);

    return ResponseEntity.ok(PageResponseDTO.fromPage(response));
  }

  @PostMapping
  public ResponseEntity<TransferResponseDTO> schedule(
      @Valid @RequestBody TransferScheduleRequestDTO requestDTO) {

    return ResponseEntity.status(HttpStatus.CREATED)
        .body(
            transferWebMapper.toTransferResponseDTO(transferScheduleService.schedule(requestDTO)));
  }

  private Pageable withStableSort(Pageable pageable) {
    if (Objects.nonNull(pageable.getSort().getOrderFor("id"))) {
      return pageable;
    }

    return PageRequest.of(
        pageable.getPageNumber(),
        pageable.getPageSize(),
        pageable.getSort().and(Sort.by(Sort.Direction.ASC, "id")));
  }
}
