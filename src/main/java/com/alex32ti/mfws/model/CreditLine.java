package com.alex32ti.mfws.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Table(name = "credit_line")
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of ="id")
public class CreditLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    private LoanType loanType;

    private BigDecimal interestRate;
    private Integer maxMonths;
    private Integer minMonths;
    private BigDecimal maxAmount;
    private BigDecimal minAmount;
    private Integer maxGracePeriod;



}
