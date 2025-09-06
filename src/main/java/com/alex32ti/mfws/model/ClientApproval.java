package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "client_approval")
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
    private ApprovalStatusEnum approvalStatus = ApprovalStatusEnum.PENDING;

    // Checklist de concordância do cliente
    private Boolean termsConditions = false;
    private Boolean interestRates = false;
    private Boolean paymentSchedule = false;
    private Boolean penaltiesFees = false;
    private Boolean rightWithdrawal = false;
    private Boolean privacyPolicy = false;
    private Boolean insuranceOptional = false;

    @Column(columnDefinition = "TEXT")
    private String comments;

    private String clientApprovedBy;
    private String clientRejectedBy;

    private LocalDateTime clientApprovedAt;
    private LocalDateTime clientRejectedAt;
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
