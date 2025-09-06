package com.alex32ti.mfws.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class CreditRequestCreateDto {

    @NotNull(message = "ID da assistência é obrigatório")
    private Long assistanceId;
    
    @NotNull(message = "ID da linha de crédito é obrigatório")
    private Long creditLineId;
    
    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal amount;
    
    private Integer gracePeriod;
    
    @NotNull(message = "Número de meses é obrigatório")
    @Positive(message = "Número de meses deve ser positivo")
    private Integer months;

    public CreditRequestCreateDto(Long assistanceId, Long creditLineId, BigDecimal amount, 
                                 Integer gracePeriod, Integer months) {
        this.assistanceId = assistanceId;
        this.creditLineId = creditLineId;
        this.amount = amount;
        this.gracePeriod = gracePeriod;
        this.months = months;
    }
}
