package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.ComplianceApprovalDto;
import com.alex32ti.mfws.service.ComplianceApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/compliance-approval")
public class ComplianceApprovalController {

    @Autowired
    private ComplianceApprovalService complianceApprovalService;

    /**
     * Cria uma nova aprovação de compliance
     */
    @PostMapping
    public ResponseEntity<ComplianceApprovalDto> createComplianceApproval(@RequestBody ComplianceApprovalDto complianceApprovalDto) {
        ComplianceApprovalDto createdComplianceApproval = complianceApprovalService.createComplianceApproval(complianceApprovalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdComplianceApproval);
    }

    /**
     * Atualiza uma aprovação de compliance existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<ComplianceApprovalDto> updateComplianceApproval(@PathVariable Long id, @RequestBody ComplianceApprovalDto complianceApprovalDto) {
        ComplianceApprovalDto updatedComplianceApproval = complianceApprovalService.updateComplianceApproval(id, complianceApprovalDto);
        return ResponseEntity.ok(updatedComplianceApproval);
    }

    /**
     * Busca uma aprovação de compliance por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ComplianceApprovalDto> getComplianceApprovalById(@PathVariable Long id) {
        ComplianceApprovalDto complianceApprovalDto = complianceApprovalService.findById(id);
        return ResponseEntity.ok(complianceApprovalDto);
    }

    /**
     * Busca aprovação de compliance pelo ID do CreditRequest
     */
    @GetMapping("/credit-request/{creditRequestId}")
    public ResponseEntity<ComplianceApprovalDto> getComplianceApprovalByCreditRequestId(@PathVariable Long creditRequestId) {
        Optional<ComplianceApprovalDto> complianceApprovalDto = complianceApprovalService.findByCreditRequestId(creditRequestId);
        return complianceApprovalDto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Lista todas as aprovações de compliance
     */
    @GetMapping
    public ResponseEntity<List<ComplianceApprovalDto>> getAllComplianceApprovals() {
        List<ComplianceApprovalDto> complianceApprovals = complianceApprovalService.findAll();
        return ResponseEntity.ok(complianceApprovals);
    }

    /**
     * Lista todas as aprovações de compliance paginadas
     */
    @GetMapping("/paginated")
    public ResponseEntity<Page<ComplianceApprovalDto>> getAllComplianceApprovalsPaginated(Pageable pageable) {
        Page<ComplianceApprovalDto> complianceApprovals = complianceApprovalService.findAllPaginated(pageable);
        return ResponseEntity.ok(complianceApprovals);
    }

    /**
     * Busca aprovações por status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ComplianceApprovalDto>> getComplianceApprovalsByStatus(@PathVariable String status) {
        List<ComplianceApprovalDto> complianceApprovals = complianceApprovalService.findByStatus(status);
        return ResponseEntity.ok(complianceApprovals);
    }

    /**
     * Busca aprovações pendentes
     */
    @GetMapping("/pending")
    public ResponseEntity<List<ComplianceApprovalDto>> getPendingComplianceApprovals() {
        List<ComplianceApprovalDto> complianceApprovals = complianceApprovalService.findPendingApprovals();
        return ResponseEntity.ok(complianceApprovals);
    }

    /**
     * Verifica se existe aprovação de compliance para um CreditRequest
     */
    @GetMapping("/exists/credit-request/{creditRequestId}")
    public ResponseEntity<Boolean> existsByCreditRequestId(@PathVariable Long creditRequestId) {
        boolean exists = complianceApprovalService.existsByCreditRequestId(creditRequestId);
        return ResponseEntity.ok(exists);
    }

    /**
     * Obtém estatísticas das aprovações por status
     */
    @GetMapping("/statistics/status")
    public ResponseEntity<List<Object[]>> getComplianceApprovalStatisticsByStatus() {
        List<Object[]> statistics = complianceApprovalService.getComplianceApprovalStatisticsByStatus();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Deleta uma aprovação de compliance
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComplianceApproval(@PathVariable Long id) {
        complianceApprovalService.deleteComplianceApproval(id);
        return ResponseEntity.noContent().build();
    }
}
