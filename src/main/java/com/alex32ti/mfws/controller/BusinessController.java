package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.BusinessDto;
import com.alex32ti.mfws.service.BusinessService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/business")
public class BusinessController {

    @Autowired
    private BusinessService businessService;

    /**
     * Cria um novo negócio
     */
    @PostMapping
    public ResponseEntity<BusinessDto> createBusiness(@Valid @RequestBody BusinessDto businessDto) {
        BusinessDto createdBusiness = businessService.createBusiness(businessDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBusiness);
    }

    /**
     * Atualiza um negócio existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<BusinessDto> updateBusiness(@PathVariable Long id, @Valid @RequestBody BusinessDto businessDto) {
        BusinessDto updatedBusiness = businessService.updateBusiness(id, businessDto);
        return ResponseEntity.ok(updatedBusiness);
    }

    /**
     * Busca um negócio por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<BusinessDto> getBusinessById(@PathVariable Long id) {
        BusinessDto businessDto = businessService.findById(id);
        return ResponseEntity.ok(businessDto);
    }

    /**
     * Busca negócio por ID da assistência
     */
    @GetMapping("/assistence/{assistenceId}")
    public ResponseEntity<BusinessDto> getBusinessByAssistenceId(@PathVariable Long assistenceId) {
        Optional<BusinessDto> businessDto = businessService.findByAssistenceId(assistenceId);
        return businessDto.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Lista todos os negócios com paginação
     */
    @GetMapping
    public ResponseEntity<Page<BusinessDto>> getAllBusinesses(Pageable pageable) {
        Page<BusinessDto> businesses = businessService.findAll(pageable);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por tipo de atividade
     */
    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByActivity(@PathVariable Integer activityId) {
        List<BusinessDto> businesses = businessService.findByActivityId(activityId);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por estrutura
     */
    @GetMapping("/structure/{structureId}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByStructure(@PathVariable Integer structureId) {
        List<BusinessDto> businesses = businessService.findByStructureId(structureId);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por porte da empresa
     */
    @GetMapping("/feature/{feature}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByFeature(@PathVariable String feature) {
        List<BusinessDto> businesses = businessService.findByFeature(feature);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por tipo de atividade (categoria)
     */
    @GetMapping("/activity-type/{activityType}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByActivityType(@PathVariable String activityType) {
        List<BusinessDto> businesses = businessService.findByActivityType(activityType);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por faixa de faturamento
     */
    @GetMapping("/income/{income}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByIncome(@PathVariable String income) {
        List<BusinessDto> businesses = businessService.findByIncome(income);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios que possuem funcionários
     */
    @GetMapping("/with-employees")
    public ResponseEntity<List<BusinessDto>> getBusinessesWithEmployees() {
        List<BusinessDto> businesses = businessService.findBusinessesWithEmployees();
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por experiência mínima
     */
    @GetMapping("/experience/{minYears}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByMinimumExperience(@PathVariable Integer minYears) {
        List<BusinessDto> businesses = businessService.findByMinimumExperience(minYears);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios por cliente
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<BusinessDto>> getBusinessesByClient(@PathVariable Long clientId) {
        List<BusinessDto> businesses = businessService.findByClientId(clientId);
        return ResponseEntity.ok(businesses);
    }

    /**
     * Lista negócios com plano de negócios
     */
    @GetMapping("/with-business-plan")
    public ResponseEntity<List<BusinessDto>> getBusinessesWithBusinessPlan() {
        List<BusinessDto> businesses = businessService.findBusinessesWithBusinessPlan();
        return ResponseEntity.ok(businesses);
    }

    /**
     * Remove um negócio
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBusiness(@PathVariable Long id) {
        businessService.deleteBusiness(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Verifica se existe negócio para uma assistência
     */
    @GetMapping("/exists/assistence/{assistenceId}")
    public ResponseEntity<Boolean> existsByAssistenceId(@PathVariable Long assistenceId) {
        boolean exists = businessService.existsByAssistenceId(assistenceId);
        return ResponseEntity.ok(exists);
    }

    /**
     * Obtém estatísticas dos negócios por porte
     */
    @GetMapping("/statistics/feature")
    public ResponseEntity<List<Object[]>> getBusinessStatisticsByFeature() {
        List<Object[]> statistics = businessService.getBusinessStatisticsByFeature();
        return ResponseEntity.ok(statistics);
    }

    /**
     * Obtém estatísticas dos negócios por tipo de atividade
     */
    @GetMapping("/statistics/activity-type")
    public ResponseEntity<List<Object[]>> getBusinessStatisticsByActivityType() {
        List<Object[]> statistics = businessService.getBusinessStatisticsByActivityType();
        return ResponseEntity.ok(statistics);
    }
}
