package com.alex32ti.mfws.repository;

import com.alex32ti.mfws.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    /**
     * Busca a empresa por ID da assistência
     */
    Optional<Company> findByAssistenceId(Long assistenceId);

    /**
     * Busca empresa por CNPJ
     */
    Optional<Company> findByDocumentNumber(String documentNumber);

    /**
     * Busca todas as empresas de um determinado tipo de atividade
     */
    List<Company> findByActivityId(Integer activityId);

    /**
     * Busca todas as empresas de um determinado tipo de estrutura
     */
    List<Company> findByStructureId(Integer structureId);

    /**
     * Busca empresas por porte da empresa
     */
    List<Company> findByFeature(String feature);

    /**
     * Busca empresas por tipo de atividade
     */
    List<Company> findByActivityType(String activityType);

    /**
     * Busca empresas por faixa de faturamento
     */
    List<Company> findByIncome(String income);

    /**
     * Busca empresas por cidade
     */
    List<Company> findByComercialCity(String city);

    /**
     * Busca empresas por estado
     */
    List<Company> findByComercialState(String state);

    /**
     * Busca empresas que possuem funcionários
     */
    @Query("SELECT c FROM Company c WHERE c.numberEmployees > 0")
    List<Company> findCompaniesWithEmployees();

    /**
     * Busca empresas por experiência mínima
     */
    @Query("SELECT c FROM Company c WHERE c.yearsExperience >= :minYears")
    List<Company> findByMinimumExperience(@Param("minYears") Integer minYears);

    /**
     * Busca empresas por atividade e estrutura
     */
    List<Company> findByActivityIdAndStructureId(Integer activityId, Integer structureId);

    /**
     * Verifica se existe uma empresa para uma assistência específica
     */
    boolean existsByAssistenceId(Long assistenceId);

    /**
     * Verifica se já existe uma empresa com o CNPJ informado
     */
    boolean existsByDocumentNumber(String documentNumber);

    /**
     * Busca empresas por cliente através da assistência
     */
    @Query("SELECT c FROM Company c WHERE c.assistence.client.id = :clientId")
    List<Company> findByClientId(@Param("clientId") Long clientId);

    /**
     * Busca empresas com plano de negócios preenchido
     */
    @Query("SELECT c FROM Company c WHERE c.businessPlan IS NOT NULL AND c.businessPlan != ''")
    List<Company> findCompaniesWithBusinessPlan();

    /**
     * Busca empresas por nome fantasia (busca parcial, case insensitive)
     */
    @Query("SELECT c FROM Company c WHERE UPPER(c.fantasyName) LIKE UPPER(CONCAT('%', :fantasyName, '%'))")
    List<Company> findByFantasyNameContainingIgnoreCase(@Param("fantasyName") String fantasyName);

    /**
     * Busca empresas por razão social (busca parcial, case insensitive)
     */
    @Query("SELECT c FROM Company c WHERE UPPER(c.companyName) LIKE UPPER(CONCAT('%', :companyName, '%'))")
    List<Company> findByCompanyNameContainingIgnoreCase(@Param("companyName") String companyName);

    /**
     * Busca empresas por CEP
     */
    List<Company> findByComercialZipcode(String zipcode);

    /**
     * Busca empresas por bairro
     */
    List<Company> findByComercialNeighborhood(String neighborhood);

    /**
     * Busca empresas que têm endereço secundário
     */
    @Query("SELECT c FROM Company c WHERE c.secondaryStreet IS NOT NULL AND c.secondaryStreet != ''")
    List<Company> findCompaniesWithSecondaryAddress();

    /**
     * Busca empresas por tipo de situação do imóvel comercial
     */
    List<Company> findByLocal(String local);

    /**
     * Busca empresas por tipo de controle administrativo
     */
    List<Company> findByAdministrativeControls(String administrativeControls);

    /**
     * Busca empresas por tempo de atuação
     */
    List<Company> findByActingTime(String actingTime);

    /**
     * Busca empresas que possuem ou não funcionários
     */
    List<Company> findByHasEmployees(Company.HasEmployees hasEmployees);

    /**
     * Busca empresas criadas em um período específico
     */
    @Query("SELECT c FROM Company c WHERE c.createdAt >= :startDate AND c.createdAt <= :endDate")
    List<Company> findByCreatedAtBetween(@Param("startDate") java.time.LocalDateTime startDate, 
                                        @Param("endDate") java.time.LocalDateTime endDate);

    /**
     * Conta empresas por porte
     */
    @Query("SELECT c.feature, COUNT(c) FROM Company c GROUP BY c.feature")
    List<Object[]> countByFeature();

    /**
     * Conta empresas por tipo de atividade
     */
    @Query("SELECT c.activityType, COUNT(c) FROM Company c GROUP BY c.activityType")
    List<Object[]> countByActivityType();

    /**
     * Conta empresas por estado
     */
    @Query("SELECT c.comercialState, COUNT(c) FROM Company c GROUP BY c.comercialState")
    List<Object[]> countByState();

    /**
     * Conta empresas por cidade
     */
    @Query("SELECT c.comercialCity, COUNT(c) FROM Company c GROUP BY c.comercialCity ORDER BY COUNT(c) DESC")
    List<Object[]> countByCity();

    /**
     * Busca empresas mais recentes
     */
    @Query("SELECT c FROM Company c ORDER BY c.createdAt DESC")
    List<Company> findMostRecent();
}
