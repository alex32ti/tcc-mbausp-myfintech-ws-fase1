package com.alex32ti.mfws.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import com.alex32ti.mfws.model.ClientApproval;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientApprovalDto {
    
    private Long id;
    private Long creditRequestId;
    private String approvalStatus;
    
    // Checklist de concordância do cliente
    private Boolean termsConditions;
    private Boolean interestRates;
    private Boolean paymentSchedule;
    private Boolean penaltiesFees;
    private Boolean rightWithdrawal;
    private Boolean privacyPolicy;
    private Boolean insuranceOptional;
    
    private String comments;
    private String clientApprovedBy;
    private String clientRejectedBy;
    private LocalDateTime clientApprovedAt;
    private LocalDateTime clientRejectedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ClientApprovalDto(ClientApproval clientApproval) {
        this.id = clientApproval.getId();
        this.creditRequestId = clientApproval.getCreditRequest().getId();
        this.approvalStatus = clientApproval.getApprovalStatus().name();
        this.termsConditions = clientApproval.getTermsConditions();
        this.interestRates = clientApproval.getInterestRates();
        this.paymentSchedule = clientApproval.getPaymentSchedule();
        this.penaltiesFees = clientApproval.getPenaltiesFees();
        this.rightWithdrawal = clientApproval.getRightWithdrawal();
        this.privacyPolicy = clientApproval.getPrivacyPolicy();
        this.insuranceOptional = clientApproval.getInsuranceOptional();
        this.comments = clientApproval.getComments();
        this.clientApprovedBy = clientApproval.getClientApprovedBy();
        this.clientRejectedBy = clientApproval.getClientRejectedBy();
        this.clientApprovedAt = clientApproval.getClientApprovedAt();
        this.clientRejectedAt = clientApproval.getClientRejectedAt();
        this.createdAt = clientApproval.getCreatedAt();
        this.updatedAt = clientApproval.getUpdatedAt();
    }
}
