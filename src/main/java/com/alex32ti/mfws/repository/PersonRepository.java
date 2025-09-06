package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
    
    Optional<Person> findByDocumentNumber(String documentNumber);
    
    Optional<Person> findByEmail(String email);
    
    boolean existsByDocumentNumber(String documentNumber);
    
    boolean existsByEmail(String email);
}
