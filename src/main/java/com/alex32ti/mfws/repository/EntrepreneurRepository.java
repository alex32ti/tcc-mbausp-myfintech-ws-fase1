package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Entrepreneur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EntrepreneurRepository extends JpaRepository<Entrepreneur, Long> {

    /**
     * Busca o empresário por ID da assistência
     */
    Optional<Entrepreneur> findByAssistenceId(Long assistenceId);

    /**
     * Busca empresário por CPF
     */
    Optional<Entrepreneur> findByDocumentNumber(String documentNumber);

    /**
     * Busca todos os empresários de uma determinada profissão
     */
    List<Entrepreneur> findByOccupationId(Integer occupationId);

    /**
     * Busca todos os empresários de um determinado gênero
     */
    List<Entrepreneur> findByGenderId(Integer genderId);

    /**
     * Busca empresários por estado civil
     */
    List<Entrepreneur> findByMaterialStatusId(Integer materialStatusId);

    /**
     * Busca empresários por cidade
     */
    List<Entrepreneur> findByAddressCity(String city);

    /**
     * Busca empresários por estado
     */
    List<Entrepreneur> findByAddressState(String state);

    /**
     * Busca empresários casados ou em união estável
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.materialStatusId IN (2, 6)")
    List<Entrepreneur> findMarriedEntrepreneurs();

    /**
     * Busca empresários por profissão e gênero
     */
    List<Entrepreneur> findByOccupationIdAndGenderId(Integer occupationId, Integer genderId);

    /**
     * Verifica se existe um empresário para uma assistência específica
     */
    boolean existsByAssistenceId(Long assistenceId);

    /**
     * Verifica se já existe um empresário com o CPF informado
     */
    boolean existsByDocumentNumber(String documentNumber);

    /**
     * Busca empresários por cliente através da assistência
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.assistence.client.id = :clientId")
    List<Entrepreneur> findByClientId(@Param("clientId") Long clientId);

    /**
     * Busca empresários com cônjuge cadastrado
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.spouseName IS NOT NULL AND e.spouseName != ''")
    List<Entrepreneur> findEntrepreneursWithSpouse();

    /**
     * Busca empresários por nome (busca parcial, case insensitive)
     */
    @Query("SELECT e FROM Entrepreneur e WHERE UPPER(e.name) LIKE UPPER(CONCAT('%', :name, '%'))")
    List<Entrepreneur> findByNameContainingIgnoreCase(@Param("name") String name);

    /**
     * Busca empresários por email
     */
    Optional<Entrepreneur> findByEmail(String email);

    /**
     * Busca empresários por CEP
     */
    List<Entrepreneur> findByAddressZipcode(String zipcode);

    /**
     * Busca empresários por bairro
     */
    List<Entrepreneur> findByAddressNeighborhood(String neighborhood);

    /**
     * Busca empresários que têm endereço de correspondência diferente
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.sameHomeAddress = false")
    List<Entrepreneur> findEntrepreneursWithDifferentMailingAddress();

    /**
     * Busca empresários por nacionalidade
     */
    List<Entrepreneur> findByNationality(String nationality);

    /**
     * Busca empresários por tipo de documento
     */
    List<Entrepreneur> findByTypeDocument(String typeDocument);

    /**
     * Busca empresários por experiência em operações de crédito
     */
    List<Entrepreneur> findByExperienceCreditOperations(String experience);

    /**
     * Busca empresários por número mínimo de dependentes
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.numberOfDependents >= :minDependents")
    List<Entrepreneur> findByMinimumDependents(@Param("minDependents") Integer minDependents);

    /**
     * Busca empresários por número máximo de dependentes
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.numberOfDependents <= :maxDependents")
    List<Entrepreneur> findByMaximumDependents(@Param("maxDependents") Integer maxDependents);

    /**
     * Busca empresários por faixa etária
     */
    // @Query("SELECT e FROM Entrepreneur e WHERE " +
    //        "YEAR(CURRENT_DATE) - YEAR(STR_TO_DATE(e.birthday, '%Y-%m-%d')) BETWEEN :minAge AND :maxAge")
    // List<Entrepreneur> findByAgeRange(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);

    /**
     * Busca empresários por regime de casamento
     */
    List<Entrepreneur> findByMarriageRegime(String marriageRegime);

    /**
     * Busca empresários criados em um período específico
     */
    @Query("SELECT e FROM Entrepreneur e WHERE e.createdAt BETWEEN :startDate AND :endDate")
    List<Entrepreneur> findByCreatedAtBetween(@Param("startDate") java.time.LocalDateTime startDate, 
                                             @Param("endDate") java.time.LocalDateTime endDate);

    /**
     * Busca empresários mais recentes (últimos 30 registros)
     */
    @Query("SELECT e FROM Entrepreneur e ORDER BY e.createdAt DESC LIMIT 30")
    List<Entrepreneur> findMostRecent();

    /**
     * Obtém estatísticas por profissão
     */
    @Query("SELECT e.occupationId, COUNT(e) FROM Entrepreneur e GROUP BY e.occupationId")
    List<Object[]> getStatisticsByOccupation();

    /**
     * Obtém estatísticas por gênero
     */
    @Query("SELECT e.genderId, COUNT(e) FROM Entrepreneur e GROUP BY e.genderId")
    List<Object[]> getStatisticsByGender();

    /**
     * Obtém estatísticas por estado civil
     */
    @Query("SELECT e.materialStatusId, COUNT(e) FROM Entrepreneur e GROUP BY e.materialStatusId")
    List<Object[]> getStatisticsByMaterialStatus();

    /**
     * Obtém estatísticas por estado
     */
    @Query("SELECT e.addressState, COUNT(e) FROM Entrepreneur e GROUP BY e.addressState")
    List<Object[]> getStatisticsByState();

    /**
     * Obtém estatísticas por cidade
     */
    @Query("SELECT e.addressCity, COUNT(e) FROM Entrepreneur e GROUP BY e.addressCity")
    List<Object[]> getStatisticsByCity();
}
