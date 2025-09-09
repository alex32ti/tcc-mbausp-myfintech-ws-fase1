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
    @Column(name = "approval_status", nullable = false)
    private ApprovalStatusEnum approvalStatus = ApprovalStatusEnum.PENDING;

    // Dados financeiros calculados
    @Column(name = "loan_amount", precision = 15, scale = 2)
    private BigDecimal loanAmount;
    
    @Column(name = "number_of_installments")
    private Integer numberOfInstallments;
    
    @Column(name = "monthly_installment", precision = 15, scale = 2)
    private BigDecimal monthlyInstallment;
    
    @Column(name = "total_interest", precision = 15, scale = 2)
    private BigDecimal totalInterest;
    
    @Column(name = "total_amount", precision = 15, scale = 2)
    private BigDecimal totalAmount;
    
    @Column(name = "interest_rate", precision = 5, scale = 4)
    private BigDecimal interestRate;

    // Dados operacionais validados
    @Column(name = "cash_flow_analysis", nullable = false)
    private Boolean cashFlowAnalysis = false;
    
    @Column(name = "repayment_capacity", nullable = false)
    private Boolean repaymentCapacity = false;
    
    @Column(name = "collateral_valuation", nullable = false)
    private Boolean collateralValuation = false;
    
    @Column(name = "operational_risk", nullable = false)
    private Boolean operationalRisk = false;
    
    @Column(name = "liquidity_analysis", nullable = false)
    private Boolean liquidityAnalysis = false;

    @Column(columnDefinition = "TEXT")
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
