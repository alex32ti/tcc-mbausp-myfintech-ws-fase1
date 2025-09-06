package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.CreditLine;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CreditLineDto {

    private Long id;
    private String name;
    private String description;
    private LoanTypeDto loanType;
    private BigDecimal interestRate;
    private Integer maxMonths;
    private Integer minMonths;
    private BigDecimal maxAmount;
    private BigDecimal minAmount;
    private Integer maxGracePeriod;

    public CreditLineDto(CreditLine c) {
        this.id = c.getId();
        this.name = c.getName();
        this.description = c.getDescription();
        this.loanType = new LoanTypeDto(c.getLoanType());
        this.interestRate = c.getInterestRate();
        this.maxMonths = c.getMaxMonths();
        this.minMonths = c.getMinMonths();
        this.maxAmount = c.getMaxAmount();
        this.minAmount = c.getMinAmount();
        this.maxGracePeriod = c.getMaxGracePeriod();
    }

    public CreditLineDto(Long id, String name, String description, LoanTypeDto loanType, BigDecimal interestRate, Integer maxMonths, Integer minMonths, BigDecimal maxAmount, BigDecimal minAmount, Integer maxGracePeriod) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.loanType = loanType;
        this.interestRate = interestRate;
        this.maxMonths = maxMonths;
        this.minMonths = minMonths;
        this.maxAmount = maxAmount;
        this.minAmount = minAmount;
        this.maxGracePeriod = maxGracePeriod;


    }

    public static List<CreditLineDto> convert(List<CreditLine> list) {
        return list.stream().map(CreditLineDto::new).toList();
    }

}
