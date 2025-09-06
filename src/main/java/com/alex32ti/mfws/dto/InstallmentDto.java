package com.alex32ti.mfws.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class InstallmentDto {


    private Long id;
    private Integer number;
    private Integer order;
    private LocalDate dueDate;
    private BigDecimal amount;
    public BigDecimal principal;               // Portion of the installment that reduces the outstanding balance
    public BigDecimal interest;                // Portion of the installment that is interest
    public BigDecimal outstandingBalance;      // Remaining balance after the installment is applied

    public InstallmentDto( Integer number, Integer order, LocalDate dueDate, BigDecimal amount, BigDecimal principal, BigDecimal interest, BigDecimal outstandingBalance) {

        this.order = order;
        this.number = number;
        this.dueDate = dueDate;
        this.amount = amount;
        this.principal = principal;
        this.interest = interest;
        this.outstandingBalance = outstandingBalance;
    }

        public InstallmentDto(Long id, Integer number, LocalDate dueDate, BigDecimal amount) {

        this.id = id;
        this.number = number;
        this.dueDate = dueDate;
        this.amount = amount;
        
    }

      

}
