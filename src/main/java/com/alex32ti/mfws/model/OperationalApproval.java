package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "operational_approval")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class OperationalApproval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "credit_request_id", nullable = false)
    private CreditRequest creditRequest;

    @Enumerated(EnumType.STRING)
    private ApprovalStatusEnum approvalStatus = ApprovalStatusEnum.PENDING;

    // Dados financeiros calculados
    private BigDecimal loanAmount;
    private Integer numberOfInstallments;
    private BigDecimal monthlyInstallment;
    private BigDecimal totalInterest;
    private BigDecimal totalAmount;
    private BigDecimal interestRate;

    // Dados operacionais validados
    private Boolean cashFlowAnalysis = false;
    private Boolean repaymentCapacity = false;
    private Boolean collateralValuation = false;
    private Boolean operationalRisk = false;
    private Boolean liquidityAnalysis = false;

    @Column(columnDefinition = "TEXT")
    private String comments;

    private String approvedBy;
    private String rejectedBy;

    private LocalDateTime approvedAt;
    private LocalDateTime rejectedAt;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum ApprovalStatusEnum {
        PENDING("PENDING"),
        APPROVED("APPROVED"),
        REJECTED("REJECTED");

        private String value;

        ApprovalStatusEnum(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        this.updatedAt = LocalDateTime.now();
    }
}
