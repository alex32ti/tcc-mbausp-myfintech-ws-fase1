package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.ClientApproval;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientApprovalRepository extends JpaRepository<ClientApproval, Long> {

    /**
     * Busca aprovação do cliente por ID do CreditRequest
     */
    Optional<ClientApproval> findByCreditRequestId(Long creditRequestId);

    /**
     * Verifica se existe aprovação do cliente para o CreditRequest
     */
    boolean existsByCreditRequestId(Long creditRequestId);

    /**
     * Busca aprovações do cliente por status
     */
    List<ClientApproval> findByApprovalStatus(ClientApproval.ApprovalStatusEnum status);

    /**
     * Busca aprovações do cliente por status com paginação
     */
    Page<ClientApproval> findByApprovalStatus(ClientApproval.ApprovalStatusEnum status, Pageable pageable);

    /**
     * Busca aprovações do cliente pendentes
     */
    @Query("SELECT ca FROM ClientApproval ca WHERE ca.approvalStatus = 'PENDING'")
    List<ClientApproval> findPendingClientApprovals();

    /**
     * Busca aprovações do cliente pendentes com paginação
     */
    @Query("SELECT ca FROM ClientApproval ca WHERE ca.approvalStatus = 'PENDING'")
    Page<ClientApproval> findPendingClientApprovals(Pageable pageable);

    /**
     * Busca aprovações do cliente aprovadas
     */
    @Query("SELECT ca FROM ClientApproval ca WHERE ca.approvalStatus = 'APPROVED'")
    List<ClientApproval> findApprovedClientApprovals();

    /**
     * Busca aprovações do cliente rejeitadas
     */
    @Query("SELECT ca FROM ClientApproval ca WHERE ca.approvalStatus = 'REJECTED'")
    List<ClientApproval> findRejectedClientApprovals();
}
