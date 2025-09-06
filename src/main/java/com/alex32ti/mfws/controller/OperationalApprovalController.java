package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.OperationalApprovalDto;
import com.alex32ti.mfws.dto.InstallmentDto;
import com.alex32ti.mfws.service.OperationalApprovalService;
import com.alex32ti.mfws.service.ApprovedInstallmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/operational-approval")
public class OperationalApprovalController {

    @Autowired
    private OperationalApprovalService operationalApprovalService;

    @Autowired
    private ApprovedInstallmentService approvedInstallmentService;

    /**
     * Cria uma nova aprovação operacional
     */
    @PostMapping
    public ResponseEntity<OperationalApprovalDto> createOperationalApproval(@RequestBody OperationalApprovalDto operationalApprovalDto) {
        OperationalApprovalDto createdOperationalApproval = operationalApprovalService.createOperationalApproval(operationalApprovalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOperationalApproval);
    }

    /**
     * Atualiza uma aprovação operacional existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<OperationalApprovalDto> updateOperationalApproval(@PathVariable Long id, @RequestBody OperationalApprovalDto operationalApprovalDto) {
        OperationalApprovalDto updatedOperationalApproval = operationalApprovalService.updateOperationalApproval(id, operationalApprovalDto);
        return ResponseEntity.ok(updatedOperationalApproval);
    }

    /**
     * Busca aprovação operacional por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<OperationalApprovalDto> getOperationalApprovalById(@PathVariable Long id) {
        OperationalApprovalDto operationalApproval = operationalApprovalService.findById(id);
        return ResponseEntity.ok(operationalApproval);
    }

    /**
     * Busca aprovação operacional por ID do CreditRequest
     */
    @GetMapping("/credit-request/{creditRequestId}")
    public ResponseEntity<OperationalApprovalDto> getOperationalApprovalByCreditRequestId(@PathVariable Long creditRequestId) {
        try {
            Optional<OperationalApprovalDto> operationalApproval = operationalApprovalService.findByCreditRequestId(creditRequestId);
            return operationalApproval.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Verifica se existe aprovação operacional para o CreditRequest
     */
    @GetMapping("/exists/credit-request/{creditRequestId}")
    public ResponseEntity<Boolean> existsByCreditRequestId(@PathVariable Long creditRequestId) {
        boolean exists = operationalApprovalService.existsByCreditRequestId(creditRequestId);
        return ResponseEntity.ok(exists);
    }

    /**
     * Remove aprovação operacional por ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOperationalApproval(@PathVariable Long id) {
        operationalApprovalService.deleteOperationalApproval(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Lista todas as aprovações operacionais com paginação
     */
    @GetMapping
    public ResponseEntity<Page<OperationalApprovalDto>> getAllOperationalApprovals(Pageable pageable) {
        Page<OperationalApprovalDto> operationalApprovals = operationalApprovalService.getAllOperationalApprovalsPaginated(pageable);
        return ResponseEntity.ok(operationalApprovals);
    }

    /**
     * Busca aprovações operacionais por status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OperationalApprovalDto>> getOperationalApprovalsByStatus(@PathVariable String status) {
        List<OperationalApprovalDto> operationalApprovals = operationalApprovalService.getOperationalApprovalsByStatus(status);
        return ResponseEntity.ok(operationalApprovals);
    }

    /**
     * Busca aprovações operacionais pendentes
     */
    @GetMapping("/pending")
    public ResponseEntity<List<OperationalApprovalDto>> getPendingOperationalApprovals() {
        List<OperationalApprovalDto> pendingOperationalApprovals = operationalApprovalService.getPendingOperationalApprovals();
        return ResponseEntity.ok(pendingOperationalApprovals);
    }

    /**
     * Busca as parcelas aprovadas de um CreditRequest
     */
    @GetMapping("/approved-installments/credit-request/{creditRequestId}")
    public ResponseEntity<List<InstallmentDto>> getApprovedInstallmentsByCreditRequestId(@PathVariable Long creditRequestId) {
        try {
            List<InstallmentDto> approvedInstallments = approvedInstallmentService.convertToDtoList(
                approvedInstallmentService.getApprovedInstallmentsByCreditRequestId(creditRequestId)
            );
            return ResponseEntity.ok(approvedInstallments);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Verifica se existem parcelas aprovadas para um CreditRequest
     */
    @GetMapping("/approved-installments/exists/credit-request/{creditRequestId}")
    public ResponseEntity<Boolean> hasApprovedInstallments(@PathVariable Long creditRequestId) {
        boolean hasInstallments = approvedInstallmentService.hasApprovedInstallments(creditRequestId);
        return ResponseEntity.ok(hasInstallments);
    }

    /**
     * Busca parcelas aprovadas existentes para um CreditRequest quando OperationalApproval já existe
     */
    @GetMapping("/existing-approved-installments/credit-request/{creditRequestId}")
    public ResponseEntity<List<InstallmentDto>> getExistingApprovedInstallments(@PathVariable Long creditRequestId) {
        try {
            // Verifica se existe aprovação operacional para este CreditRequest
            if (!operationalApprovalService.existsByCreditRequestId(creditRequestId)) {
                return ResponseEntity.notFound().build();
            }
            
            // Busca as parcelas aprovadas existentes
            List<InstallmentDto> existingInstallments = approvedInstallmentService.convertToDtoList(
                approvedInstallmentService.getApprovedInstallmentsByCreditRequestId(creditRequestId)
            );
            
            return ResponseEntity.ok(existingInstallments);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
