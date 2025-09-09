package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_approval",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_compliance_approval_credit_request", columnNames = {"credit_request_id"})
       },
       indexes = {
           @Index(name = "idx_compliance_approval_credit_request_id", columnList = "credit_request_id"),
           @Index(name = "idx_compliance_approval_status", columnList = "approval_status"),
           @Index(name = "idx_compliance_approval_created_at", columnList = "created_at")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class ComplianceApproval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "credit_request_id", nullable = false)
    private CreditRequest creditRequest;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status")
    private ApprovalStatusEnum approvalStatus = ApprovalStatusEnum.PENDING;

    // Checklist de verificações
    @Column(name = "document_verification")
    private Boolean documentVerification = false;
    
    @Column(name = "credit_history")
    private Boolean creditHistory = false;
    
    @Column(name = "income_verification")
    private Boolean incomeVerification = false;
    
    @Column(name = "fraud_check")
    private Boolean fraudCheck = false;
    
    @Column(name = "regulatory_compliance")
    private Boolean regulatoryCompliance = false;
    
    @Column(name = "risk_assessment")
    private Boolean riskAssessment = false;

    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;

    @Column(name = "approved_by")
    private String approvedBy;
    
    @Column(name = "rejected_by")
    private String rejectedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;
    
    @Column(name = "rejected_at")
    private LocalDateTime rejectedAt;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum ApprovalStatusEnum {
        PENDING, APPROVED, REJECTED
    }

    public ComplianceApproval(CreditRequest creditRequest) {
        this.creditRequest = creditRequest;
        this.approvalStatus = ApprovalStatusEnum.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Valida se todos os itens obrigatórios estão preenchidos
     */
    public boolean isValid() {
        return creditRequest != null &&
               documentVerification != null &&
               creditHistory != null &&
               incomeVerification != null &&
               fraudCheck != null &&
               regulatoryCompliance != null &&
               riskAssessment != null;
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

    public void setUpdatedAt() {
        this.updatedAt = LocalDateTime.now();
    }
}
