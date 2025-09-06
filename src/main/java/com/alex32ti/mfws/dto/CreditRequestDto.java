package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.model.CreditRequestStatusEnum;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
public class CreditRequestDto {

    private Long id;
    
    @NotNull(message = "Assistência é obrigatória")
    private AssistenceDto assistance;
    
    @NotNull(message = "Linha de crédito é obrigatória")
    private CreditLineDto creditLine;
    
    private CreditRequestStatusEnum status;
    
    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal amount;
    
    private Integer gracePeriod;
    
    @NotNull(message = "Número de meses é obrigatório")
    @Positive(message = "Número de meses deve ser positivo")
    private Integer months;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CreditRequestDto(CreditRequest creditRequest) {
        this.id = creditRequest.getId();
        this.status = creditRequest.getStatus();
        this.amount = creditRequest.getAmount();
        this.gracePeriod = creditRequest.getGracePeriod();
        this.months = creditRequest.getMonths();
        this.createdAt = creditRequest.getCreatedAt();
        this.updatedAt = creditRequest.getUpdatedAt();
        
        if (creditRequest.getAssistance() != null) {
            this.assistance = new AssistenceDto(creditRequest.getAssistance());
        }
        
        if (creditRequest.getCreditLine() != null) {
            this.creditLine = new CreditLineDto(creditRequest.getCreditLine());
        }
    }

    public CreditRequestDto(Long id, AssistenceDto assistance, CreditLineDto creditLine, 
                           CreditRequestStatusEnum status, BigDecimal amount, Integer gracePeriod, 
                           Integer months, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.assistance = assistance;
        this.creditLine = creditLine;
        this.status = status;
        this.amount = amount;
        this.gracePeriod = gracePeriod;
        this.months = months;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    /**
     * Converte uma lista de entidades CreditRequest para uma lista de DTOs
     */
    public static List<CreditRequestDto> fromList(List<CreditRequest> creditRequests) {
        return creditRequests.stream()
                .map(CreditRequestDto::new)
                .collect(Collectors.toList());
    }
}
