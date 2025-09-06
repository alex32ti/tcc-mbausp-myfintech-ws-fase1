package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByPersonId(Long personId);
    
    Optional<Staff> findByMatricula(String matricula);
    
    @Query("SELECT s FROM Staff s WHERE s.person.email = :email")
    Optional<Staff> findByEmail(@Param("email") String email);
    
    @Query("SELECT s FROM Staff s WHERE s.person.documentNumber = :documentNumber")
    Optional<Staff> findByDocumentNumber(@Param("documentNumber") String documentNumber);
    
    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Staff s WHERE s.person.email = :email")
    boolean existsByEmail(@Param("email") String email);
    
    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Staff s WHERE s.person.documentNumber = :documentNumber")
    boolean existsByDocumentNumber(@Param("documentNumber") String documentNumber);
    
    @Query("SELECT s FROM Staff s WHERE s.person.name LIKE %:name%")
    List<Staff> findByNameContainingIgnoreCase(@Param("name") String name);
    
    boolean existsByMatricula(String matricula);
}
