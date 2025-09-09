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
@Table(name = "assistence", indexes = {
    @Index(name = "idx_assistence_client", columnList = "client_id"),
    @Index(name = "idx_assistence_credit_line", columnList = "credit_line_id"),
    @Index(name = "idx_assistence_status", columnList = "status"),
    @Index(name = "idx_assistence_created", columnList = "created_at")
})
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of ="id")
public class Assistence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "credit_line_id")
    private CreditLine creditLine;

    @Column(name = "amount", precision = 15, scale = 2)
    private BigDecimal amount;
    
    @Column(name = "grace_period")
    private Integer gracePeriod;
    
    @Column(name = "months")
    private Integer months;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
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
