package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.ComplianceApproval;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
public class ComplianceApprovalDto {

    private Long id;
    private Long creditRequestId;
    private String approvalStatus;

    // Checklist de verificações
    private Boolean documentVerification;
    private Boolean creditHistory;
    private Boolean incomeVerification;
    private Boolean fraudCheck;
    private Boolean regulatoryCompliance;
    private Boolean riskAssessment;

    private String comments;
    private String approvedBy;
    private String rejectedBy;
    private LocalDateTime approvedAt;
    private LocalDateTime rejectedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Construtor para conversão de entidade para DTO
    public ComplianceApprovalDto(ComplianceApproval complianceApproval) {
        this.id = complianceApproval.getId();
        this.creditRequestId = complianceApproval.getCreditRequest().getId();
        this.approvalStatus = complianceApproval.getApprovalStatus().name();
        this.documentVerification = complianceApproval.getDocumentVerification();
        this.creditHistory = complianceApproval.getCreditHistory();
        this.incomeVerification = complianceApproval.getIncomeVerification();
        this.fraudCheck = complianceApproval.getFraudCheck();
        this.regulatoryCompliance = complianceApproval.getRegulatoryCompliance();
        this.riskAssessment = complianceApproval.getRiskAssessment();
        this.comments = complianceApproval.getComments();
        this.approvedBy = complianceApproval.getApprovedBy();
        this.rejectedBy = complianceApproval.getRejectedBy();
        this.approvedAt = complianceApproval.getApprovedAt();
        this.rejectedAt = complianceApproval.getRejectedAt();
        this.createdAt = complianceApproval.getCreatedAt();
        this.updatedAt = complianceApproval.getUpdatedAt();
    }

    // Construtor completo para criação
    public ComplianceApprovalDto(Long creditRequestId, String approvalStatus,
                                Boolean documentVerification, Boolean creditHistory,
                                Boolean incomeVerification, Boolean fraudCheck,
                                Boolean regulatoryCompliance, Boolean riskAssessment,
                                String comments, String approvedBy, String rejectedBy) {
        this.creditRequestId = creditRequestId;
        this.approvalStatus = approvalStatus;
        this.documentVerification = documentVerification;
        this.creditHistory = creditHistory;
        this.incomeVerification = incomeVerification;
        this.fraudCheck = fraudCheck;
        this.regulatoryCompliance = regulatoryCompliance;
        this.riskAssessment = riskAssessment;
        this.comments = comments;
        this.approvedBy = approvedBy;
        this.rejectedBy = rejectedBy;
    }

    /**
     * Converte uma lista de entidades para uma lista de DTOs
     */
    public static List<ComplianceApprovalDto> fromList(List<ComplianceApproval> complianceApprovals) {
        return complianceApprovals.stream()
                .map(ComplianceApprovalDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Verifica se todas as verificações obrigatórias estão aprovadas
     */
    public boolean allRequiredChecksCompleted() {
        return Boolean.TRUE.equals(documentVerification) &&
               Boolean.TRUE.equals(creditHistory) &&
               Boolean.TRUE.equals(incomeVerification) &&
               Boolean.TRUE.equals(fraudCheck) &&
               Boolean.TRUE.equals(regulatoryCompliance) &&
               Boolean.TRUE.equals(riskAssessment);
    }
}
