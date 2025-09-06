package com.alex32ti.mfws.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "credit_process_comment")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of ="id")
public class CreditProcessComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = true)
    private Assistence assistence;

    @ManyToOne
    @JoinColumn(nullable = true)
    private CreditRequest creditRequest;


    private CreditProcessStagesEnum stage;

    private String comment;
    private String previousStatus;
    private String actualStatus;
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
