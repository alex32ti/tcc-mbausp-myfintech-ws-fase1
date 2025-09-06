package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {

    Optional<Client> findByPersonId(Long personId);
    
    @Query("SELECT c FROM Client c WHERE c.person.documentNumber = :documentNumber")
    Optional<Client> findByDocumentNumber(@Param("documentNumber") String documentNumber);
    
    @Query("SELECT c FROM Client c WHERE c.person.email = :email")
    Optional<Client> findByEmail(@Param("email") String email);
}
