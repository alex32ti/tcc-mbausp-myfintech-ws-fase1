package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Business;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BusinessRepository extends JpaRepository<Business, Long> {

    /**
     * Busca o negócio por ID da assistência
     */
    Optional<Business> findByAssistenceId(Long assistenceId);

    /**
     * Busca todos os negócios de um determinado tipo de atividade
     */
    List<Business> findByActivityId(Integer activityId);

    /**
     * Busca todos os negócios de um determinado tipo de estrutura
     */
    List<Business> findByStructureId(Integer structureId);

    /**
     * Busca negócios por porte da empresa
     */
    List<Business> findByFeature(String feature);

    /**
     * Busca negócios por tipo de atividade
     */
    List<Business> findByActivityType(String activityType);

    /**
     * Busca negócios por faixa de faturamento
     */
    List<Business> findByIncome(String income);

    /**
     * Busca negócios que possuem funcionários
     */
    @Query("SELECT b FROM Business b WHERE b.numberEmployees > 0")
    List<Business> findBusinessesWithEmployees();

    /**
     * Busca negócios por experiência mínima
     */
    @Query("SELECT b FROM Business b WHERE b.yearsExperience >= :minYears")
    List<Business> findByMinimumExperience(@Param("minYears") Integer minYears);

    /**
     * Busca negócios por atividade e estrutura
     */
    List<Business> findByActivityIdAndStructureId(Integer activityId, Integer structureId);

    /**
     * Verifica se existe um negócio para uma assistência específica
     */
    boolean existsByAssistenceId(Long assistenceId);

    /**
     * Busca negócios por cliente através da assistência
     */
    @Query("SELECT b FROM Business b WHERE b.assistence.client.id = :clientId")
    List<Business> findByClientId(@Param("clientId") Long clientId);

    /**
     * Busca negócios com plano de negócios preenchido
     */
    @Query("SELECT b FROM Business b WHERE b.businessPlan IS NOT NULL AND b.businessPlan != ''")
    List<Business> findBusinessesWithBusinessPlan();
}
