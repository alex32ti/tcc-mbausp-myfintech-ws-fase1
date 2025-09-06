package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.BusinessDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.Business;
import com.alex32ti.mfws.repository.AssistenceRepository;
import com.alex32ti.mfws.repository.BusinessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BusinessService {

    @Autowired
    private BusinessRepository businessRepository;

    @Autowired
    private AssistenceRepository assistenceRepository;

    /**
     * Cria um novo negócio
     */
    @Transactional
    public BusinessDto createBusiness(BusinessDto businessDto) {
        // Validar se a assistência existe
        Assistence assistence = assistenceRepository.findById(businessDto.getAssistenceId())
                .orElseThrow(() -> new MFBussinessRuleException("Assistência não encontrada"));

        // Verificar se já existe um negócio para esta assistência
        if (businessRepository.existsByAssistenceId(businessDto.getAssistenceId())) {
            throw new MFBussinessRuleException("Já existe um negócio cadastrado para esta assistência");
        }

        // Criar a entidade Business
        Business business = new Business();
        business.setAssistence(assistence);
        business.setActivityId(businessDto.getActivityId());
        business.setStructureId(businessDto.getStructureId());
        business.setFeature(businessDto.getFeature());
        business.setActingTime(businessDto.getActingTime());
        business.setActivityType(businessDto.getActivityType());
        business.setIncome(businessDto.getIncome());
        business.setLocal(businessDto.getLocal());
        business.setAdministrativeControls(businessDto.getAdministrativeControls());
        business.setBusinessPlan(businessDto.getBusinessPlan());
        business.setNumberEmployees(businessDto.getNumberEmployees());
        business.setYearsExperience(businessDto.getYearsExperience());

        // Validar dados obrigatórios
        if (!business.isValid()) {
            throw new MFBussinessRuleException("Dados do negócio inválidos ou incompletos");
        }

        Business savedBusiness = businessRepository.save(business);
        return new BusinessDto(savedBusiness);
    }

    /**
     * Atualiza um negócio existente
     */
    @Transactional
    public BusinessDto updateBusiness(Long id, BusinessDto businessDto) {
        Business existingBusiness = businessRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Negócio não encontrado"));

        // Atualizar campos
        existingBusiness.setActivityId(businessDto.getActivityId());
        existingBusiness.setStructureId(businessDto.getStructureId());
        existingBusiness.setFeature(businessDto.getFeature());
        existingBusiness.setActingTime(businessDto.getActingTime());
        existingBusiness.setActivityType(businessDto.getActivityType());
        existingBusiness.setIncome(businessDto.getIncome());
        existingBusiness.setLocal(businessDto.getLocal());
        existingBusiness.setAdministrativeControls(businessDto.getAdministrativeControls());
        existingBusiness.setBusinessPlan(businessDto.getBusinessPlan());
        existingBusiness.setNumberEmployees(businessDto.getNumberEmployees());
        existingBusiness.setYearsExperience(businessDto.getYearsExperience());

        // Validar dados obrigatórios
        if (!existingBusiness.isValid()) {
            throw new MFBussinessRuleException("Dados do negócio inválidos ou incompletos");
        }

        Business savedBusiness = businessRepository.save(existingBusiness);
        return new BusinessDto(savedBusiness);
    }

    /**
     * Busca um negócio por ID
     */
    public BusinessDto findById(Long id) {
        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Negócio não encontrado"));
        return new BusinessDto(business);
    }

    /**
     * Busca negócio por ID da assistência
     */
    public Optional<BusinessDto> findByAssistenceId(Long assistenceId) {
        return businessRepository.findByAssistenceId(assistenceId)
                .map(BusinessDto::new);
    }

    /**
     * Lista todos os negócios com paginação
     */
    public Page<BusinessDto> findAll(Pageable pageable) {
        return businessRepository.findAll(pageable)
                .map(BusinessDto::new);
    }

    /**
     * Lista negócios por tipo de atividade
     */
    public List<BusinessDto> findByActivityId(Integer activityId) {
        return businessRepository.findByActivityId(activityId)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios por estrutura
     */
    public List<BusinessDto> findByStructureId(Integer structureId) {
        return businessRepository.findByStructureId(structureId)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios por porte da empresa
     */
    public List<BusinessDto> findByFeature(String feature) {
        return businessRepository.findByFeature(feature)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios por tipo de atividade (categoria)
     */
    public List<BusinessDto> findByActivityType(String activityType) {
        return businessRepository.findByActivityType(activityType)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios por faixa de faturamento
     */
    public List<BusinessDto> findByIncome(String income) {
        return businessRepository.findByIncome(income)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios que possuem funcionários
     */
    public List<BusinessDto> findBusinessesWithEmployees() {
        return businessRepository.findBusinessesWithEmployees()
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios por experiência mínima
     */
    public List<BusinessDto> findByMinimumExperience(Integer minYears) {
        return businessRepository.findByMinimumExperience(minYears)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios por cliente
     */
    public List<BusinessDto> findByClientId(Long clientId) {
        return businessRepository.findByClientId(clientId)
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista negócios com plano de negócios
     */
    public List<BusinessDto> findBusinessesWithBusinessPlan() {
        return businessRepository.findBusinessesWithBusinessPlan()
                .stream()
                .map(BusinessDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Remove um negócio
     */
    @Transactional
    public void deleteBusiness(Long id) {
        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Negócio não encontrado"));
        
        businessRepository.delete(business);
    }

    /**
     * Verifica se existe negócio para uma assistência
     */
    public boolean existsByAssistenceId(Long assistenceId) {
        return businessRepository.existsByAssistenceId(assistenceId);
    }

    /**
     * Obtém estatísticas dos negócios por porte
     */
    public List<Object[]> getBusinessStatisticsByFeature() {
        // Esta seria uma query customizada que retornaria estatísticas
        // Por enquanto, vamos retornar uma lista básica
        return businessRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(Business::getFeature, Collectors.counting()))
                .entrySet()
                .stream()
                .map(entry -> new Object[]{entry.getKey(), entry.getValue()})
                .collect(Collectors.toList());
    }

    /**
     * Obtém estatísticas dos negócios por tipo de atividade
     */
    public List<Object[]> getBusinessStatisticsByActivityType() {
        return businessRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(Business::getActivityType, Collectors.counting()))
                .entrySet()
                .stream()
                .map(entry -> new Object[]{entry.getKey(), entry.getValue()})
                .collect(Collectors.toList());
    }
}
