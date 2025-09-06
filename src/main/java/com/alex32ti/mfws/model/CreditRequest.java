package com.alex32ti.mfws.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "credit_request")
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
    private Assistence assistance;

    @ManyToOne
    private CreditLine creditLine;

    @Enumerated(EnumType.STRING)
    private CreditRequestStatusEnum status = CreditRequestStatusEnum.CREATED;

    private BigDecimal amount;
    private Integer gracePeriod;
    private Integer months;

    private LocalDateTime createdAt = LocalDateTime.now();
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
