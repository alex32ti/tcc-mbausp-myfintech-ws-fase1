package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.CompanyDto;
import com.alex32ti.mfws.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    /**
     * Cria uma nova empresa
     */
    @PostMapping
    public ResponseEntity<CompanyDto> createCompany(@Valid @RequestBody CompanyDto companyDto) {
        CompanyDto createdCompany = companyService.createCompany(companyDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCompany);
    }

    /**
     * Atualiza uma empresa existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto> updateCompany(@PathVariable Long id, @Valid @RequestBody CompanyDto companyDto) {
        CompanyDto updatedCompany = companyService.updateCompany(id, companyDto);
        return ResponseEntity.ok(updatedCompany);
    }

    /**
     * Busca uma empresa por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CompanyDto> getCompanyById(@PathVariable Long id) {
        CompanyDto companyDto = companyService.findById(id);
        return ResponseEntity.ok(companyDto);
    }

    /**
     * Busca empresa por ID da assistência
     */
    @GetMapping("/assistence/{assistenceId}")
    public ResponseEntity<CompanyDto> getCompanyByAssistenceId(@PathVariable Long assistenceId) {
Optional<CompanyDto> companyDto = companyService.findByAssistenceId(assistenceId);
        return companyDto.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Busca empresa por CNPJ
     */
    @GetMapping("/cnpj/{cnpj}")
    public ResponseEntity<CompanyDto> getCompanyByCNPJ(@PathVariable String cnpj) {
        Optional<CompanyDto> companyDto = companyService.findByDocumentNumber(cnpj);
        return companyDto.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Lista todas as empresas com paginação
     */
    @GetMapping
    public ResponseEntity<Page<CompanyDto>> getAllCompanies(Pageable pageable) {
        Page<CompanyDto> companies = companyService.findAll(pageable);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por tipo de atividade
     */
    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByActivity(@PathVariable Integer activityId) {
        List<CompanyDto> companies = companyService.findByActivityId(activityId);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por estrutura
     */
    @GetMapping("/structure/{structureId}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByStructure(@PathVariable Integer structureId) {
        List<CompanyDto> companies = companyService.findByStructureId(structureId);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por porte da empresa
     */
    @GetMapping("/feature/{feature}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByFeature(@PathVariable String feature) {
        List<CompanyDto> companies = companyService.findByFeature(feature);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por tipo de atividade (categoria)
     */
    @GetMapping("/activity-type/{activityType}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByActivityType(@PathVariable String activityType) {
        List<CompanyDto> companies = companyService.findByActivityType(activityType);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por faixa de faturamento
     */
    @GetMapping("/income/{income}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByIncome(@PathVariable String income) {
        List<CompanyDto> companies = companyService.findByIncome(income);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por cidade
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByCity(@PathVariable String city) {
        List<CompanyDto> companies = companyService.findByCity(city);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por estado
     */
    @GetMapping("/state/{state}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByState(@PathVariable String state) {
        List<CompanyDto> companies = companyService.findByState(state);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas que possuem funcionários
     */
    @GetMapping("/with-employees")
    public ResponseEntity<List<CompanyDto>> getCompaniesWithEmployees() {
        List<CompanyDto> companies = companyService.findCompaniesWithEmployees();
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por experiência mínima
     */
    @GetMapping("/experience/{minYears}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByMinimumExperience(@PathVariable Integer minYears) {
        List<CompanyDto> companies = companyService.findByMinimumExperience(minYears);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas por cliente
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByClient(@PathVariable Long clientId) {
        List<CompanyDto> companies = companyService.findByClientId(clientId);
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas com plano de negócios
     */
    @GetMapping("/with-business-plan")
    public ResponseEntity<List<CompanyDto>> getCompaniesWithBusinessPlan() {
        List<CompanyDto> companies = companyService.findCompaniesWithBusinessPlan();
        return ResponseEntity.ok(companies);
    }

    /**
     * Busca empresas por nome fantasia
     */
    @GetMapping("/fantasy-name/{fantasyName}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByFantasyName(@PathVariable String fantasyName) {
        List<CompanyDto> companies = companyService.findByFantasyName(fantasyName);
        return ResponseEntity.ok(companies);
    }

    /**
     * Busca empresas por razão social
     */
    @GetMapping("/company-name/{companyName}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByCompanyName(@PathVariable String companyName) {
        List<CompanyDto> companies = companyService.findByCompanyName(companyName);
        return ResponseEntity.ok(companies);
    }

    /**
     * Remove uma empresa
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Verifica se existe empresa para uma assistência
     */
    @GetMapping("/exists/assistence/{assistenceId}")
    public ResponseEntity<Boolean> existsByAssistenceId(@PathVariable Long assistenceId) {
        boolean exists = companyService.existsByAssistenceId(assistenceId);
        return ResponseEntity.ok(exists);
    }

    /**
     * Verifica se existe empresa com o CNPJ
     */
    @GetMapping("/exists/cnpj/{cnpj}")
    public ResponseEntity<Boolean> existsByDocumentNumber(@PathVariable String cnpj) {
        boolean exists = companyService.existsByDocumentNumber(cnpj);
        return ResponseEntity.ok(exists);
    }

    /**
     * Obtém estatísticas das empresas por porte
     */
    @GetMapping("/statistics/feature")
    public ResponseEntity<List<Object[]>> getCompanyStatisticsByFeature() {
        List<Object[]> statistics = companyService.getCompanyStatisticsByFeature();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Obtém estatísticas das empresas por tipo de atividade
     */
    @GetMapping("/statistics/activity-type")
    public ResponseEntity<List<Object[]>> getCompanyStatisticsByActivityType() {
        List<Object[]> statistics = companyService.getCompanyStatisticsByActivityType();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Obtém estatísticas das empresas por estado
     */
    @GetMapping("/statistics/state")
    public ResponseEntity<List<Object[]>> getCompanyStatisticsByState() {
        List<Object[]> statistics = companyService.getCompanyStatisticsByState();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Obtém estatísticas das empresas por cidade
     */
    @GetMapping("/statistics/city")
    public ResponseEntity<List<Object[]>> getCompanyStatisticsByCity() {
        List<Object[]> statistics = companyService.getCompanyStatisticsByCity();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Lista empresas mais recentes
     */
    @GetMapping("/recent")
    public ResponseEntity<List<CompanyDto>> getMostRecentCompanies() {
        List<CompanyDto> companies = companyService.findMostRecent();
        return ResponseEntity.ok(companies);
    }

    /**
     * Lista empresas criadas em um período
     */
    @GetMapping("/period")
    public ResponseEntity<List<CompanyDto>> getCompaniesByPeriod(
            @RequestParam("start") String startDate,
            @RequestParam("end") String endDate) {
        LocalDateTime start = LocalDateTime.parse(startDate);
        LocalDateTime end = LocalDateTime.parse(endDate);
        List<CompanyDto> companies = companyService.findByPeriod(start, end);
        return ResponseEntity.ok(companies);
    }
}
