package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.model.CreditRequestStatusEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CreditRequestRepository extends JpaRepository<CreditRequest, Long> {

    /**
     * Busca solicitações de crédito por ID do cliente
     */
    @Query("""
        SELECT cr FROM CreditRequest cr 
        JOIN cr.assistance a 
        JOIN a.client c 
        WHERE c.id = :clientId
        ORDER BY cr.createdAt DESC
        """)
    List<CreditRequest> findByClientId(@Param("clientId") Long clientId);

    /**
     * Busca solicitações de crédito por ID da assistência
     */
    List<CreditRequest> findByAssistanceId(Long assistanceId);

    /**
     * Busca solicitações de crédito por status
     */
    List<CreditRequest> findByStatus(CreditRequestStatusEnum status);

    /**
     * Busca solicitações de crédito por status com paginação
     */
    Page<CreditRequest> findByStatus(CreditRequestStatusEnum status, Pageable pageable);

    /**
     * Busca solicitações de crédito por cliente e status
     */
    @Query("""
        SELECT cr FROM CreditRequest cr 
        JOIN cr.assistance a 
        JOIN a.client c 
        WHERE c.id = :clientId AND cr.status = :status
        ORDER BY cr.createdAt DESC
        """)
    List<CreditRequest> findByClientIdAndStatus(@Param("clientId") Long clientId, 
                                               @Param("status") CreditRequestStatusEnum status);

    /**
     * Busca solicitações de crédito por assistência e status
     */
    List<CreditRequest> findByAssistanceIdAndStatus(Long assistanceId, CreditRequestStatusEnum status);

    /**
     * Conta solicitações de crédito por status
     */
    Long countByStatus(CreditRequestStatusEnum status);

    /**
     * Verifica se existe solicitação de crédito para uma assistência
     */
    boolean existsByAssistanceId(Long assistanceId);
}
