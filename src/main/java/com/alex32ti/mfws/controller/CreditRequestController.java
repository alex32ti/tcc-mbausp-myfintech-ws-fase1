package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.CreditRequestCreateDto;
import com.alex32ti.mfws.dto.CreditRequestDto;
import com.alex32ti.mfws.dto.CreditRequestWithAssistenceDto;
import com.alex32ti.mfws.model.CreditRequestStatusEnum;
import com.alex32ti.mfws.service.CreditRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/credit-request")
public class CreditRequestController {

    @Autowired
    private CreditRequestService creditRequestService;

    /**
     * Cria uma nova solicitação de crédito
     */
    @PostMapping
    public ResponseEntity<CreditRequestDto> createCreditRequest(@Valid @RequestBody CreditRequestCreateDto createDto) {
        try {
            CreditRequestDto createdRequest = creditRequestService.createCreditRequest(createDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Cria uma nova solicitação de crédito e retorna também a assistência atualizada
     */
    @PostMapping("/with-assistance")
    public ResponseEntity<CreditRequestWithAssistenceDto> createCreditRequestWithAssistence(@Valid @RequestBody CreditRequestCreateDto createDto) {
        try {
            CreditRequestWithAssistenceDto result = creditRequestService.createCreditRequestWithAssistence(createDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Atualiza uma solicitação de crédito existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<CreditRequestDto> updateCreditRequest(@PathVariable Long id, 
                                                               @Valid @RequestBody CreditRequestDto creditRequestDto) {
        try {
            CreditRequestDto updatedRequest = creditRequestService.updateCreditRequest(id, creditRequestDto);
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Atualiza apenas o status de uma solicitação de crédito baseado nos dados dos steps
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<CreditRequestDto> updateCreditRequestStatus(@PathVariable Long id) {
        try {
            CreditRequestDto updatedRequest = creditRequestService.updateStatus(id);
            return ResponseEntity.ok(updatedRequest);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualiza o status de uma solicitação de crédito com status específico (para compatibilidade)
     */
    @PutMapping("/{id}/status/manual")
    public ResponseEntity<CreditRequestDto> updateCreditRequestStatusManual(@PathVariable Long id, 
                                                                            @RequestParam String status) {
        try {
            CreditRequestStatusEnum statusEnum = CreditRequestStatusEnum.valueOf(status.toUpperCase());
            CreditRequestDto updatedRequest = creditRequestService.updateStatus(id, statusEnum);
            return ResponseEntity.ok(updatedRequest);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Busca uma solicitação de crédito por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CreditRequestDto> getCreditRequestById(@PathVariable Long id) {
        CreditRequestDto creditRequest = creditRequestService.findById(id);
        if (creditRequest != null) {
            return ResponseEntity.ok(creditRequest);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Lista todas as solicitações de crédito
     */
    @GetMapping
    public ResponseEntity<List<CreditRequestDto>> getAllCreditRequests() {
        List<CreditRequestDto> creditRequests = creditRequestService.findAll();
        return ResponseEntity.ok(creditRequests);
    }

    /**
     * Lista todas as solicitações de crédito com paginação
     */
    @GetMapping("/paginated")
    public ResponseEntity<Page<CreditRequestDto>> getAllCreditRequestsPaginated(
            @PageableDefault(size = 10, sort = {"createdAt"}) Pageable pageable) {
        Page<CreditRequestDto> creditRequests = creditRequestService.findAllPaginated(pageable);
        return ResponseEntity.ok(creditRequests);
    }

    /**
     * Busca solicitações de crédito por ID do cliente
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<CreditRequestDto>> getCreditRequestsByClient(@PathVariable Long clientId) {
        List<CreditRequestDto> creditRequests = creditRequestService.findByClientId(clientId);
        return ResponseEntity.ok(creditRequests);
    }

    /**
     * Busca solicitações de crédito por ID da assistência
     */
    @GetMapping("/assistance/{assistanceId}")
    public ResponseEntity<List<CreditRequestDto>> getCreditRequestsByAssistance(@PathVariable Long assistanceId) {
        List<CreditRequestDto> creditRequests = creditRequestService.findByAssistanceId(assistanceId);
        return ResponseEntity.ok(creditRequests);
    }

    /**
     * Busca solicitações de crédito por status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<CreditRequestDto>> getCreditRequestsByStatus(@PathVariable String status) {
        try {
            CreditRequestStatusEnum statusEnum = CreditRequestStatusEnum.valueOf(status.toUpperCase());
            List<CreditRequestDto> creditRequests = creditRequestService.findByStatus(statusEnum);
            return ResponseEntity.ok(creditRequests);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Busca solicitações de crédito por status com paginação
     */
    @GetMapping("/status/{status}/paginated")
    public ResponseEntity<Page<CreditRequestDto>> getCreditRequestsByStatusPaginated(
            @PathVariable String status,
            @PageableDefault(size = 10, sort = {"createdAt"}) Pageable pageable) {
        try {
            CreditRequestStatusEnum statusEnum = CreditRequestStatusEnum.valueOf(status.toUpperCase());
            Page<CreditRequestDto> creditRequests = creditRequestService.findByStatusPaginated(statusEnum, pageable);
            return ResponseEntity.ok(creditRequests);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Busca solicitações de crédito por cliente e status
     */
    @GetMapping("/client/{clientId}/status/{status}")
    public ResponseEntity<List<CreditRequestDto>> getCreditRequestsByClientAndStatus(
            @PathVariable Long clientId, @PathVariable String status) {
        try {
            CreditRequestStatusEnum statusEnum = CreditRequestStatusEnum.valueOf(status.toUpperCase());
            List<CreditRequestDto> creditRequests = creditRequestService.findByClientIdAndStatus(clientId, statusEnum);
            return ResponseEntity.ok(creditRequests);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Busca solicitações de crédito por assistência e status
     */
    @GetMapping("/assistance/{assistanceId}/status/{status}")
    public ResponseEntity<List<CreditRequestDto>> getCreditRequestsByAssistanceAndStatus(
            @PathVariable Long assistanceId, @PathVariable String status) {
        try {
            CreditRequestStatusEnum statusEnum = CreditRequestStatusEnum.valueOf(status.toUpperCase());
            List<CreditRequestDto> creditRequests = creditRequestService.findByAssistanceIdAndStatus(assistanceId, statusEnum);
            return ResponseEntity.ok(creditRequests);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Conta solicitações de crédito por status
     */
    @GetMapping("/count/status/{status}")
    public ResponseEntity<Long> countCreditRequestsByStatus(@PathVariable String status) {
        try {
            CreditRequestStatusEnum statusEnum = CreditRequestStatusEnum.valueOf(status.toUpperCase());
            Long count = creditRequestService.countByStatus(statusEnum);
            return ResponseEntity.ok(count);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Verifica se existe solicitação de crédito para uma assistência
     */
    @GetMapping("/exists/assistance/{assistanceId}")
    public ResponseEntity<Boolean> existsByAssistanceId(@PathVariable Long assistanceId) {
        boolean exists = creditRequestService.existsByAssistanceId(assistanceId);
        return ResponseEntity.ok(exists);
    }

    /**
     * Remove uma solicitação de crédito
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCreditRequest(@PathVariable Long id) {
        try {
            creditRequestService.deleteCreditRequest(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Lista todos os status disponíveis
     */
    @GetMapping("/statuses")
    public ResponseEntity<CreditRequestStatusEnum[]> getAllStatuses() {
        return ResponseEntity.ok(CreditRequestStatusEnum.values());
    }

    /**
     * Lista status finais
     */
    @GetMapping("/statuses/final")
    public ResponseEntity<List<CreditRequestStatusEnum>> getFinalStatuses() {
        return ResponseEntity.ok(CreditRequestStatusEnum.getFinalStatuses());
    }

    /**
     * Lista status em progresso
     */
    @GetMapping("/statuses/in-progress")
    public ResponseEntity<List<CreditRequestStatusEnum>> getInProgressStatuses() {
        return ResponseEntity.ok(CreditRequestStatusEnum.getInProgressStatuses());
    }
}
