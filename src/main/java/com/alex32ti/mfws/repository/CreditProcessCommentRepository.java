package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.CreditProcessComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CreditProcessCommentRepository extends JpaRepository<CreditProcessComment, Long> {

    List<CreditProcessComment> findByAssistenceIdOrderByCreatedAtDesc(Long assistenceId);
    
    @Query("SELECT ac FROM CreditProcessComment ac WHERE ac.assistence.id = :assistenceId ORDER BY ac.createdAt ASC")
    List<CreditProcessComment> findByAssistenceIdOrderByCreatedAtAsc(@Param("assistenceId") Long assistenceId);
    
    long countByAssistenceId(Long assistenceId);

    // Métodos para CreditRequest
    List<CreditProcessComment> findByCreditRequestIdOrderByCreatedAtDesc(Long creditRequestId);
    
    @Query("SELECT cc FROM CreditProcessComment cc WHERE cc.creditRequest.id = :creditRequestId ORDER BY cc.createdAt ASC")
    List<CreditProcessComment> findByCreditRequestIdOrderByCreatedAtAsc(@Param("creditRequestId") Long creditRequestId);
    
    long countByCreditRequestId(Long creditRequestId);
}
