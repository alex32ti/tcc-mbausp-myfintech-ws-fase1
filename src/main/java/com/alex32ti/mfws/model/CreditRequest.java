package com.alex32ti.mfws.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "credit_request", indexes = {
    @Index(name = "idx_credit_request_assistance_id", columnList = "assistance_id"),
    @Index(name = "idx_credit_request_status", columnList = "status"),
    @Index(name = "idx_credit_request_created_at", columnList = "created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of ="id")
public class CreditRequest {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assistance_id")
    private Assistence assistance;

    @ManyToOne
    @JoinColumn(name = "credit_line_id")
    private CreditLine creditLine;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private CreditRequestStatusEnum status = CreditRequestStatusEnum.CREATED;

    @Column(name = "amount", precision = 15, scale = 2)
    private BigDecimal amount;
    
    @Column(name = "grace_period")
    private Integer gracePeriod;
    
    @Column(name = "months")
    private Integer months;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    public CreditRequest(Assistence assistance, CreditLine creditLine, BigDecimal amount, Integer gracePeriod, Integer months) {
        this.assistance = assistance;
        this.creditLine = creditLine;
        this.amount = amount;
        this.gracePeriod = gracePeriod;
        this.months = months;
        this.status = CreditRequestStatusEnum.CREATED;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }



}
