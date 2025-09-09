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

    @Column(name = "name")
    private String name;
    
    @Column(name = "description")
    private String description;

    @ManyToOne
    @JoinColumn(name = "loan_type_id")
    private LoanType loanType;

    @Column(name = "interest_rate", precision = 38, scale = 2)
    private BigDecimal interestRate;
    
    @Column(name = "max_months")
    private Integer maxMonths;
    
    @Column(name = "min_months")
    private Integer minMonths;
    
    @Column(name = "max_amount", precision = 38, scale = 2)
    private BigDecimal maxAmount;
    
    @Column(name = "min_amount", precision = 38, scale = 2)
    private BigDecimal minAmount;
    
    @Column(name = "max_grace_period")
    private Integer maxGracePeriod;



}
