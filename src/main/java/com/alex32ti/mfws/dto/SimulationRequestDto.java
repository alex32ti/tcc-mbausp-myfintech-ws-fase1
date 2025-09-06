package com.alex32ti.mfws.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class  SimulationRequestDto {

    private Long id;
    private CreditLineDto creditLine;
    private BigDecimal amount;
    private Integer gracePeriod;
    private Integer months;
    private List<InstallmentDto> installments;
    private ClientDto client;

    private Boolean isSimulated;


    public SimulationRequestDto(Long id, CreditLineDto creditLine,
                                BigDecimal amount, Integer gracePeriod, Integer months, List<InstallmentDto> installments) {
        this.id = id;
        this.creditLine = creditLine;
        this.amount = amount;
        this.gracePeriod = gracePeriod;
        this.months = months;
        this.installments = installments;
        this.isSimulated = false;





    }


}
