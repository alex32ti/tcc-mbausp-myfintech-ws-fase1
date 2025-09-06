package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.CreditLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CreditLineRepository extends JpaRepository<CreditLine, Long> {


    List<CreditLine> findByLoanType_Id(Long loanTypeId);
    
    
    
}
