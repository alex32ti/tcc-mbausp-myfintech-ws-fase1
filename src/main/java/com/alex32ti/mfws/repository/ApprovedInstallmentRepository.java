package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.ApprovedInstallment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApprovedInstallmentRepository extends JpaRepository<ApprovedInstallment, Long> {

    /**
     * Busca todas as parcelas aprovadas de um CreditRequest
     */
    List<ApprovedInstallment> findByCreditRequestIdOrderByInstallmentNumber(Long creditRequestId);

    /**
     * Busca todas as parcelas aprovadas de um CreditRequest ordenadas por número
     */
    List<ApprovedInstallment> findByCreditRequestId(Long creditRequestId);

    /**
     * Verifica se existem parcelas aprovadas para um CreditRequest
     */
    boolean existsByCreditRequestId(Long creditRequestId);

    /**
     * Remove todas as parcelas aprovadas de um CreditRequest
     */
    @Modifying
    @Query("DELETE FROM ApprovedInstallment ai WHERE ai.creditRequest.id = :creditRequestId")
    void deleteByCreditRequestId(@Param("creditRequestId") Long creditRequestId);

    /**
     * Conta o número de parcelas de um CreditRequest
     */
    @Query("SELECT COUNT(ai) FROM ApprovedInstallment ai WHERE ai.creditRequest.id = :creditRequestId")
    Long countByCreditRequestId(@Param("creditRequestId") Long creditRequestId);
}
