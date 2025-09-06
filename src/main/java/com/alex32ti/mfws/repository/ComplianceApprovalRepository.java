package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.ComplianceApproval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ComplianceApprovalRepository extends JpaRepository<ComplianceApproval, Long> {

    /**
     * Busca ComplianceApproval pelo ID do CreditRequest
     */
    Optional<ComplianceApproval> findByCreditRequestId(Long creditRequestId);

    /**
     * Verifica se existe ComplianceApproval para um CreditRequest
     */
    boolean existsByCreditRequestId(Long creditRequestId);

    /**
     * Busca todas as aprovações de compliance por status
     */
    List<ComplianceApproval> findByApprovalStatus(ComplianceApproval.ApprovalStatusEnum status);

    /**
     * Busca aprovações de compliance de um usuário específico (aprovador)
     */
    List<ComplianceApproval> findByApprovedBy(String approvedBy);

    /**
     * Conta aprovações por status
     */
    @Query("SELECT ca.approvalStatus, COUNT(ca) FROM ComplianceApproval ca GROUP BY ca.approvalStatus")
    List<Object[]> countByApprovalStatus();

    /**
     * Busca aprovações pendentes
     */
    @Query("SELECT ca FROM ComplianceApproval ca WHERE ca.approvalStatus = 'PENDING'")
    List<ComplianceApproval> findPendingApprovals();

    /**
     * Busca aprovações por período
     */
    @Query("SELECT ca FROM ComplianceApproval ca WHERE ca.createdAt BETWEEN :startDate AND :endDate")
    List<ComplianceApproval> findByDateRange(@Param("startDate") java.time.LocalDateTime startDate, 
                                           @Param("endDate") java.time.LocalDateTime endDate);
}
