package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    Optional<User> findByLogin(String login);

    boolean existsByLogin(String login);

    Optional<User> findByLoginAndActiveTrue(String login);
    
    // Buscar usuário por Client
    Optional<User> findByClient(Client client);
    
    // Buscar usuário por Staff
    Optional<User> findByStaff(Staff staff);
    
    // Verificar se já existe usuário para um Client
    boolean existsByClient(Client client);
    
    // Verificar se já existe usuário para um Staff
    boolean existsByStaff(Staff staff);
    
    // Buscar usuário por Person (através do relacionamento)
    @Query("SELECT u FROM User u WHERE " +
           "(u.type = 'CLIENT' AND u.client.person.id = :personId) OR " +
           "(u.type = 'STAFF' AND u.staff.person.id = :personId)")
    Optional<User> findByPersonId(@Param("personId") Long personId);
    
    // Verificar se existe usuário para uma Person e Type específicos
    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE " +
           "(u.type = 'CLIENT' AND u.client.person.id = :personId AND u.type = :type) OR " +
           "(u.type = 'STAFF' AND u.staff.person.id = :personId AND u.type = :type)")
    boolean existsByPersonIdAndType(@Param("personId") Long personId, @Param("type") User.UserType type);

    // Busca por login ou nome da pessoa associada
    @Query("SELECT u FROM User u LEFT JOIN u.client c LEFT JOIN c.person cp " +
           "LEFT JOIN u.staff s LEFT JOIN s.person sp WHERE " +
           "LOWER(u.login) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(cp.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(sp.name) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<User> findByLoginContainingIgnoreCaseOrPersonNameContainingIgnoreCase(@Param("query") String query1, @Param("query") String query2);

    @Modifying
    @Query("UPDATE User u SET u.lastLogin = :lastLogin WHERE u.id = :userId")
    void updateLastLogin(@Param("userId") Long userId, @Param("lastLogin") LocalDateTime lastLogin);
}
