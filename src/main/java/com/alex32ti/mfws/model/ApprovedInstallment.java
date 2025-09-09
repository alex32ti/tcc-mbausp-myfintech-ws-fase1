package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "approved_installments",
       indexes = {
           @Index(name = "idx_approved_installments_credit_request", columnList = "credit_request_id"),
           @Index(name = "idx_approved_installments_number", columnList = "credit_request_id, installment_number"),
           @Index(name = "idx_approved_installments_due_date", columnList = "due_date")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class ApprovedInstallment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "credit_request_id", nullable = false)
    private CreditRequest creditRequest;

    @Column(name = "installment_number", nullable = false)
    private Integer installmentNumber;        // Número da parcela (1, 2, 3...)

    @Column(name = "installment_order", nullable = false)
    private Integer installmentOrder;         // Ordem da parcela incluindo carência

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;               // Data de vencimento

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;               // Valor total da parcela

    @Column(name = "principal", nullable = false, precision = 15, scale = 2)
    private BigDecimal principal;            // Parte da parcela que amortiza o principal

    @Column(name = "interest", nullable = false, precision = 15, scale = 2)
    private BigDecimal interest;             // Parte da parcela que é juros

    @Column(name = "outstanding_balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal outstandingBalance;   // Saldo devedor após pagamento desta parcela

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        this.updatedAt = LocalDateTime.now();
    }

    public ApprovedInstallment(CreditRequest creditRequest, Integer installmentNumber, Integer installmentOrder,
                              LocalDate dueDate, BigDecimal amount, BigDecimal principal, BigDecimal interest,
                              BigDecimal outstandingBalance) {
        this.creditRequest = creditRequest;
        this.installmentNumber = installmentNumber;
        this.installmentOrder = installmentOrder;
        this.dueDate = dueDate;
        this.amount = amount;
        this.principal = principal;
        this.interest = interest;
        this.outstandingBalance = outstandingBalance;
    }
}
