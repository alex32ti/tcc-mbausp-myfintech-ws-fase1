package com.alex32ti.mfws.model;

import com.alex32ti.mfws.dto.SimulationRequestDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "assistence")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of ="id")
public class Assistence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Client client;

    @ManyToOne
    private CreditLine creditLine;

    private BigDecimal amount;
    private Integer gracePeriod;
    private Integer months;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    private AssistenceStatusEnum status = AssistenceStatusEnum.CREATED;

    // Setter para permitir atualização de status
    public void setStatus(AssistenceStatusEnum status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }



    public Assistence(SimulationRequestDto s, Client client, CreditLine creditLine) {
        this.client = client;
        this.creditLine = creditLine;
        this.amount = s.getAmount();
        this.gracePeriod = s.getGracePeriod();
        this.months = s.getMonths();
    }
}
