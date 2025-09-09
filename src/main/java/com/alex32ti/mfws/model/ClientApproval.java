package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "client_approval",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_client_approval_credit_request", columnNames = {"credit_request_id"})
       },
       indexes = {
           @Index(name = "idx_client_approval_credit_request_id", columnList = "credit_request_id"),
           @Index(name = "idx_client_approval_status", columnList = "approval_status"),
           @Index(name = "idx_client_approval_created_at", columnList = "created_at")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class ClientApproval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "credit_request_id", nullable = false)
    private CreditRequest creditRequest;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status")
    private ApprovalStatusEnum approvalStatus = ApprovalStatusEnum.PENDING;

    // Checklist de concordância do cliente
    @Column(name = "terms_conditions")
    private Boolean termsConditions = false;
    
    @Column(name = "interest_rates")
    private Boolean interestRates = false;
    
    @Column(name = "payment_schedule")
    private Boolean paymentSchedule = false;
    
    @Column(name = "penalties_fees")
    private Boolean penaltiesFees = false;
    
    @Column(name = "right_withdrawal")
    private Boolean rightWithdrawal = false;
    
    @Column(name = "privacy_policy")
    private Boolean privacyPolicy = false;
    
    @Column(name = "insurance_optional")
    private Boolean insuranceOptional = false;

    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;

    @Column(name = "client_approved_by")
    private String clientApprovedBy;
    
    @Column(name = "client_rejected_by")
    private String clientRejectedBy;

    @Column(name = "client_approved_at")
    private LocalDateTime clientApprovedAt;
    
    @Column(name = "client_rejected_at")
    private LocalDateTime clientRejectedAt;
    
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
