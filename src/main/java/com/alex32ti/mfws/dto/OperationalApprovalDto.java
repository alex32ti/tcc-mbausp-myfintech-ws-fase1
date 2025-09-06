package com.alex32ti.mfws.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.alex32ti.mfws.model.OperationalApproval;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OperationalApprovalDto {
    
    private Long id;
    private Long creditRequestId;
    private String approvalStatus;
    
    // Dados financeiros calculados
    private BigDecimal loanAmount;
    private Integer numberOfInstallments;
    private BigDecimal monthlyInstallment;
    private BigDecimal totalInterest;
    private BigDecimal totalAmount;
    private BigDecimal interestRate;
    
    // Dados operacionais validados
    private Boolean cashFlowAnalysis;
    private Boolean repaymentCapacity;
    private Boolean collateralValuation;
    private Boolean operationalRisk;
    private Boolean liquidityAnalysis;
    
    private String comments;
    private String approvedBy;
    private String rejectedBy;
    private LocalDateTime approvedAt;
    private LocalDateTime rejectedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public OperationalApprovalDto(OperationalApproval operationalApproval) {
        this.id = operationalApproval.getId();
        this.creditRequestId = operationalApproval.getCreditRequest().getId();
        this.approvalStatus = operationalApproval.getApprovalStatus().name();
        this.loanAmount = operationalApproval.getLoanAmount();
        this.numberOfInstallments = operationalApproval.getNumberOfInstallments();
        this.monthlyInstallment = operationalApproval.getMonthlyInstallment();
        this.totalInterest = operationalApproval.getTotalInterest();
        this.totalAmount = operationalApproval.getTotalAmount();
        this.interestRate = operationalApproval.getInterestRate();
        this.cashFlowAnalysis = operationalApproval.getCashFlowAnalysis();
        this.repaymentCapacity = operationalApproval.getRepaymentCapacity();
        this.collateralValuation = operationalApproval.getCollateralValuation();
        this.operationalRisk = operationalApproval.getOperationalRisk();
        this.liquidityAnalysis = operationalApproval.getLiquidityAnalysis();
        this.comments = operationalApproval.getComments();
        this.approvedBy = operationalApproval.getApprovedBy();
        this.rejectedBy = operationalApproval.getRejectedBy();
        this.approvedAt = operationalApproval.getApprovedAt();
        this.rejectedAt = operationalApproval.getRejectedAt();
        this.createdAt = operationalApproval.getCreatedAt();
        this.updatedAt = operationalApproval.getUpdatedAt();
    }
}
