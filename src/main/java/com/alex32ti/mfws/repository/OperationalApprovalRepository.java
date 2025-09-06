package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.OperationalApproval;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OperationalApprovalRepository extends JpaRepository<OperationalApproval, Long> {

    /**
     * Busca aprovação operacional por ID do CreditRequest
     */
    Optional<OperationalApproval> findByCreditRequestId(Long creditRequestId);

    /**
     * Verifica se existe aprovação operacional para o CreditRequest
     */
    boolean existsByCreditRequestId(Long creditRequestId);

    /**
     * Busca aprovações operacionais por status
     */
    List<OperationalApproval> findByApprovalStatus(OperationalApproval.ApprovalStatusEnum status);

    /**
     * Busca aprovações operacionais por status com paginação
     */
    Page<OperationalApproval> findByApprovalStatus(OperationalApproval.ApprovalStatusEnum status, Pageable pageable);

    /**
     * Busca aprovações operacionais pendentes
     */
    @Query("SELECT oa FROM OperationalApproval oa WHERE oa.approvalStatus = 'PENDING'")
    List<OperationalApproval> findPendingOperationalApprovals();

    /**
     * Busca aprovações operacionais pendentes com paginação
     */
    @Query("SELECT oa FROM OperationalApproval oa WHERE oa.approvalStatus = 'PENDING'")
    Page<OperationalApproval> findPendingOperationalApprovals(Pageable pageable);

    /**
     * Busca aprovações operacionais por range de valores
     */
    @Query("SELECT oa FROM OperationalApproval oa WHERE oa.loanAmount BETWEEN :minAmount AND :maxAmount")
    List<OperationalApproval> findByLoanAmountRange(@Param("minAmount") java.math.BigDecimal minAmount, 
                                                   @Param("maxAmount") java.math.BigDecimal maxAmount);
}
