package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface AssistenceRepository extends JpaRepository<Assistence, Long> {

    List<Assistence> findByCreditLineIdAndClientId(Long creditLineId, Long clientId);
    
    List<Assistence> findByClientId(Long clientId);
    
    @Query("""
        SELECT c.cidade as municipio, COUNT(a.id) as quantidade
        FROM Assistence a
        JOIN a.client c
        WHERE a.createdAt BETWEEN :startDate AND :endDate
        GROUP BY c.cidade
        ORDER BY COUNT(a.id) DESC
        """)
    List<Object[]> countAssistencesByMunicipioInPeriod(
        @Param("startDate") LocalDateTime startDate, 
        @Param("endDate") LocalDateTime endDate
    );

    @Query("""
        SELECT a FROM Assistence a 
        JOIN a.client c 
        JOIN c.person p
        JOIN a.creditLine cl
        WHERE (:creditLineId IS NULL OR a.creditLine.id = :creditLineId)
        AND (:clientName IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :clientName, '%')))
        AND (:documentNumber IS NULL OR p.documentNumber LIKE CONCAT('%', :documentNumber, '%'))
        AND (:status IS NULL OR a.status = :status)
        AND (:startDate IS NULL OR a.createdAt >= :startDate)
        AND (:endDate IS NULL OR a.createdAt <= :endDate)
        AND (:minAmount IS NULL OR a.amount >= :minAmount)
        AND (:maxAmount IS NULL OR a.amount <= :maxAmount)
        ORDER BY a.id DESC
        """)
    Page<Assistence> findAllWithFilters(
        @Param("creditLineId") Long creditLineId,
        @Param("clientName") String clientName,
        @Param("documentNumber") String documentNumber,
        @Param("status") AssistenceStatusEnum status,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate,
        @Param("minAmount") BigDecimal minAmount,
        @Param("maxAmount") BigDecimal maxAmount,
        Pageable pageable
    );
}
