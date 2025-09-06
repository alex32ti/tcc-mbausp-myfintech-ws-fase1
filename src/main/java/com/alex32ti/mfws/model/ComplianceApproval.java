package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_approval")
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
    private ApprovalStatusEnum approvalStatus = ApprovalStatusEnum.PENDING;

    // Checklist de verificações
    private Boolean documentVerification = false;
    private Boolean creditHistory = false;
    private Boolean incomeVerification = false;
    private Boolean fraudCheck = false;
    private Boolean regulatoryCompliance = false;
    private Boolean riskAssessment = false;

    @Column(columnDefinition = "TEXT")
    private String comments;

    private String approvedBy;
    private String rejectedBy;

    private LocalDateTime approvedAt;
    private LocalDateTime rejectedAt;
    private LocalDateTime createdAt = LocalDateTime.now();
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
