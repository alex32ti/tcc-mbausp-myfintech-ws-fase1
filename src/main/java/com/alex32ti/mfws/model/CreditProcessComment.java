package com.alex32ti.mfws.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "credit_process_comment", indexes = {
    @Index(name = "idx_credit_process_comment_assistence_id", columnList = "assistence_id"),
    @Index(name = "idx_credit_process_comment_credit_request_id", columnList = "credit_request_id"),
    @Index(name = "idx_credit_process_comment_created_at", columnList = "created_at"),
    @Index(name = "idx_credit_process_comment_stage", columnList = "stage")
})
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of ="id")
public class CreditProcessComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assistence_id", nullable = true)
    private Assistence assistence;

    @ManyToOne
    @JoinColumn(name = "credit_request_id", nullable = true)
    private CreditRequest creditRequest;

    @Enumerated(EnumType.STRING)
    @Column(name = "stage")
    private CreditProcessStagesEnum stage;

    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;
    
    @Column(name = "previous_status", length = 50)
    private String previousStatus;
    
    @Column(name = "actual_status", length = 50)
    private String actualStatus;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public CreditProcessComment(Long id, Assistence assistence, String comment, String previousStatus, String actualStatus, LocalDateTime createdAt) {
        this.id = id;
        this.assistence = assistence;
        this.stage= CreditProcessStagesEnum.ASSISTENCE;
        this.creditRequest = null;
        this.comment = comment;
        this.previousStatus = previousStatus;
        this.actualStatus = actualStatus;
        this.createdAt = createdAt;
    }
    public CreditProcessComment(Long id, CreditRequest creditRequest, String comment, String previousStatus, String actualStatus, LocalDateTime createdAt) {
        this.id = id;
        this.assistence = creditRequest.getAssistance();
        this.stage= CreditProcessStagesEnum.ASSESSMENT;
        this.creditRequest = creditRequest;
        this.comment = comment;
        this.previousStatus = previousStatus;
        this.actualStatus = actualStatus;
        this.createdAt = createdAt;
    }

}
