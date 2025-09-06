package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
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
public class AssistenceDto {

    private Long id;
    private ClientDto client;
    private CreditLineDto creditLine;
    private BigDecimal amount;
    private Integer gracePeriod;
    private Integer months;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private AssistenceStatusEnum status;

    public AssistenceDto(Assistence assistence) {
        this.id = assistence.getId();
        this.amount = assistence.getAmount();
        this.gracePeriod = assistence.getGracePeriod();
        this.months = assistence.getMonths();
        this.createdAt = assistence.getCreatedAt();
        this.updatedAt = assistence.getUpdatedAt();
        this.status = assistence.getStatus();
        
        if (assistence.getClient() != null) {
            this.client = new ClientDto(assistence.getClient());
        }
        
        if (assistence.getCreditLine() != null) {
            this.creditLine = new CreditLineDto(assistence.getCreditLine());
        }
    }

    public AssistenceDto(Long id, ClientDto client, CreditLineDto creditLine, BigDecimal amount, 
                        Integer gracePeriod, Integer months, LocalDateTime createdAt, 
                        LocalDateTime updatedAt, AssistenceStatusEnum status) {
        this.id = id;
        this.client = client;
        this.creditLine = creditLine;
        this.amount = amount;
        this.gracePeriod = gracePeriod;
        this.months = months;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    // Método estático para converter lista de Assistence para AssistenceDto
    public static List<AssistenceDto> fromList(List<Assistence> assistences) {
        return assistences.stream()
                .map(AssistenceDto::new)
                .collect(Collectors.toList());
    }
}
