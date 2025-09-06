package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.CompanyDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.Company;
import com.alex32ti.mfws.repository.AssistenceRepository;
import com.alex32ti.mfws.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private AssistenceRepository assistenceRepository;

    /**
     * Cria uma nova empresa
     */
    @Transactional
    public CompanyDto createCompany(CompanyDto companyDto) {
        // Validar se a assistência existe
        Assistence assistence = assistenceRepository.findById(companyDto.getAssistenceId())
                .orElseThrow(() -> new MFBussinessRuleException("Assistência não encontrada"));

        // Verificar se já existe uma empresa para esta assistência
        if (companyRepository.existsByAssistenceId(companyDto.getAssistenceId())) {
            throw new MFBussinessRuleException("Já existe uma empresa para esta assistência");
        }

        // Verificar se já existe uma empresa com este CNPJ
        if (companyRepository.existsByDocumentNumber(companyDto.getDocumentNumber())) {
            throw new MFBussinessRuleException("Já existe uma empresa com este CNPJ");
        }

        // Criar a entidade Company
        Company company = new Company();
        company.setAssistence(assistence);
        company.setDocumentNumber(companyDto.getDocumentNumber());
        company.setCompanyName(companyDto.getCompanyName());
        company.setFantasyName(companyDto.getFantasyName());
        company.setOpeningAt(companyDto.getOpeningAt());
        company.setActivityId(companyDto.getActivityId());
        company.setStructureId(companyDto.getStructureId());
        company.setPhoneNumber1(companyDto.getPhoneNumber1());
        company.setPhoneNumber2(companyDto.getPhoneNumber2());
        company.setEmail(companyDto.getEmail());
        company.setDescription(companyDto.getDescription());
        company.setHasEmployees(companyDto.getHasEmployees());
        company.setFeature(companyDto.getFeature());
        company.setActingTime(companyDto.getActingTime());
        company.setActivityType(companyDto.getActivityType());
        company.setIncome(companyDto.getIncome());
        company.setLocal(companyDto.getLocal());
        company.setAdministrativeControls(companyDto.getAdministrativeControls());
        company.setBusinessPlan(companyDto.getBusinessPlan());
        company.setNumberEmployees(companyDto.getNumberEmployees());
        company.setYearsExperience(companyDto.getYearsExperience());
        
        // Endereço comercial
        company.setComercialZipcode(companyDto.getComercialZipcode());
        company.setComercialStreet(companyDto.getComercialStreet());
        company.setComercialNumber(companyDto.getComercialNumber());
        company.setComercialComplement(companyDto.getComercialComplement());
        company.setComercialNeighborhood(companyDto.getComercialNeighborhood());
        company.setComercialCity(companyDto.getComercialCity());
        company.setComercialState(companyDto.getComercialState());
        company.setComercialResidenceTimeCity(companyDto.getComercialResidenceTimeCity());
        company.setComercialResidenceTimeProperty(companyDto.getComercialResidenceTimeProperty());
        company.setComercialSituation(companyDto.getComercialSituation());
        
        // Endereço secundário (se informado)
        company.setSecondaryZipcode(companyDto.getSecondaryZipcode());
        company.setSecondaryStreet(companyDto.getSecondaryStreet());
        company.setSecondaryNumber(companyDto.getSecondaryNumber());
        company.setSecondaryComplement(companyDto.getSecondaryComplement());
        company.setSecondaryNeighborhood(companyDto.getSecondaryNeighborhood());
        company.setSecondaryCity(companyDto.getSecondaryCity());
        company.setSecondaryState(companyDto.getSecondaryState());
        company.setSecondaryResidenceTimeCity(companyDto.getSecondaryResidenceTimeCity());
        company.setSecondaryResidenceTimeProperty(companyDto.getSecondaryResidenceTimeProperty());
        company.setSecondarySituation(companyDto.getSecondarySituation());

        // Validar dados obrigatórios
        if (!company.isValid()) {
            throw new MFBussinessRuleException("Dados obrigatórios não preenchidos");
        }

        Company savedCompany = companyRepository.save(company);
        return new CompanyDto(savedCompany);
    }

    /**
     * Atualiza uma empresa existente
     */
    @Transactional
    public CompanyDto updateCompany(Long id, CompanyDto companyDto) {
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Empresa não encontrada"));

        // Verificar se o CNPJ não está sendo usado por outra empresa
        Optional<Company> companyWithSameCNPJ = companyRepository.findByDocumentNumber(companyDto.getDocumentNumber());
        if (companyWithSameCNPJ.isPresent() && !companyWithSameCNPJ.get().getId().equals(id)) {
            throw new MFBussinessRuleException("Já existe outra empresa com este CNPJ");
        }

        // Atualizar campos
        existingCompany.setDocumentNumber(companyDto.getDocumentNumber());
        existingCompany.setCompanyName(companyDto.getCompanyName());
        existingCompany.setFantasyName(companyDto.getFantasyName());
        existingCompany.setOpeningAt(companyDto.getOpeningAt());
        existingCompany.setActivityId(companyDto.getActivityId());
        existingCompany.setStructureId(companyDto.getStructureId());
        existingCompany.setPhoneNumber1(companyDto.getPhoneNumber1());
        existingCompany.setPhoneNumber2(companyDto.getPhoneNumber2());
        existingCompany.setEmail(companyDto.getEmail());
        existingCompany.setDescription(companyDto.getDescription());
        existingCompany.setHasEmployees(companyDto.getHasEmployees());
        existingCompany.setFeature(companyDto.getFeature());
        existingCompany.setActingTime(companyDto.getActingTime());
        existingCompany.setActivityType(companyDto.getActivityType());
        existingCompany.setIncome(companyDto.getIncome());
        existingCompany.setLocal(companyDto.getLocal());
        existingCompany.setAdministrativeControls(companyDto.getAdministrativeControls());
        existingCompany.setBusinessPlan(companyDto.getBusinessPlan());
        existingCompany.setNumberEmployees(companyDto.getNumberEmployees());
        existingCompany.setYearsExperience(companyDto.getYearsExperience());
        
        // Endereço comercial
        existingCompany.setComercialZipcode(companyDto.getComercialZipcode());
        existingCompany.setComercialStreet(companyDto.getComercialStreet());
        existingCompany.setComercialNumber(companyDto.getComercialNumber());
        existingCompany.setComercialComplement(companyDto.getComercialComplement());
        existingCompany.setComercialNeighborhood(companyDto.getComercialNeighborhood());
        existingCompany.setComercialCity(companyDto.getComercialCity());
        existingCompany.setComercialState(companyDto.getComercialState());
        existingCompany.setComercialResidenceTimeCity(companyDto.getComercialResidenceTimeCity());
        existingCompany.setComercialResidenceTimeProperty(companyDto.getComercialResidenceTimeProperty());
        existingCompany.setComercialSituation(companyDto.getComercialSituation());
        
        // Endereço secundário
        existingCompany.setSecondaryZipcode(companyDto.getSecondaryZipcode());
        existingCompany.setSecondaryStreet(companyDto.getSecondaryStreet());
        existingCompany.setSecondaryNumber(companyDto.getSecondaryNumber());
        existingCompany.setSecondaryComplement(companyDto.getSecondaryComplement());
        existingCompany.setSecondaryNeighborhood(companyDto.getSecondaryNeighborhood());
        existingCompany.setSecondaryCity(companyDto.getSecondaryCity());
        existingCompany.setSecondaryState(companyDto.getSecondaryState());
        existingCompany.setSecondaryResidenceTimeCity(companyDto.getSecondaryResidenceTimeCity());
        existingCompany.setSecondaryResidenceTimeProperty(companyDto.getSecondaryResidenceTimeProperty());
        existingCompany.setSecondarySituation(companyDto.getSecondarySituation());

        // Validar dados obrigatórios
        if (!existingCompany.isValid()) {
            throw new MFBussinessRuleException("Dados obrigatórios não preenchidos");
        }

        Company savedCompany = companyRepository.save(existingCompany);
        return new CompanyDto(savedCompany);
    }

    /**
     * Busca uma empresa por ID
     */
    public CompanyDto findById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Empresa não encontrada"));
        return new CompanyDto(company);
    }

    /**
     * Busca empresa por ID da assistência
     */
    public Optional<CompanyDto> findByAssistenceId(Long assistenceId) {
        Optional<Company> company = companyRepository.findByAssistenceId(assistenceId);
        return company.map(CompanyDto::new);
    }

    /**
     * Busca empresa por CNPJ
     */
    public Optional<CompanyDto> findByDocumentNumber(String documentNumber) {
        Optional<Company> company = companyRepository.findByDocumentNumber(documentNumber);
        return company.map(CompanyDto::new);
    }

    /**
     * Lista todas as empresas com paginação
     */
    public Page<CompanyDto> findAll(Pageable pageable) {
        Page<Company> companies = companyRepository.findAll(pageable);
        return companies.map(CompanyDto::new);
    }

    /**
     * Lista empresas por tipo de atividade
     */
    public List<CompanyDto> findByActivityId(Integer activityId) {
        List<Company> companies = companyRepository.findByActivityId(activityId);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por estrutura
     */
    public List<CompanyDto> findByStructureId(Integer structureId) {
        List<Company> companies = companyRepository.findByStructureId(structureId);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por porte da empresa
     */
    public List<CompanyDto> findByFeature(String feature) {
        List<Company> companies = companyRepository.findByFeature(feature);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por tipo de atividade (categoria)
     */
    public List<CompanyDto> findByActivityType(String activityType) {
        List<Company> companies = companyRepository.findByActivityType(activityType);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por faixa de faturamento
     */
    public List<CompanyDto> findByIncome(String income) {
        List<Company> companies = companyRepository.findByIncome(income);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por cidade
     */
    public List<CompanyDto> findByCity(String city) {
        List<Company> companies = companyRepository.findByComercialCity(city);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por estado
     */
    public List<CompanyDto> findByState(String state) {
        List<Company> companies = companyRepository.findByComercialState(state);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas que possuem funcionários
     */
    public List<CompanyDto> findCompaniesWithEmployees() {
        List<Company> companies = companyRepository.findCompaniesWithEmployees();
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por experiência mínima
     */
    public List<CompanyDto> findByMinimumExperience(Integer minYears) {
        List<Company> companies = companyRepository.findByMinimumExperience(minYears);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas por cliente
     */
    public List<CompanyDto> findByClientId(Long clientId) {
        List<Company> companies = companyRepository.findByClientId(clientId);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas com plano de negócios
     */
    public List<CompanyDto> findCompaniesWithBusinessPlan() {
        List<Company> companies = companyRepository.findCompaniesWithBusinessPlan();
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Busca empresas por nome fantasia
     */
    public List<CompanyDto> findByFantasyName(String fantasyName) {
        List<Company> companies = companyRepository.findByFantasyNameContainingIgnoreCase(fantasyName);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Busca empresas por razão social
     */
    public List<CompanyDto> findByCompanyName(String companyName) {
        List<Company> companies = companyRepository.findByCompanyNameContainingIgnoreCase(companyName);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Remove uma empresa
     */
    @Transactional
    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Empresa não encontrada"));
        companyRepository.delete(company);
    }

    /**
     * Verifica se existe empresa para uma assistência
     */
    public boolean existsByAssistenceId(Long assistenceId) {
        return companyRepository.existsByAssistenceId(assistenceId);
    }

    /**
     * Verifica se existe empresa com o CNPJ
     */
    public boolean existsByDocumentNumber(String documentNumber) {
        return companyRepository.existsByDocumentNumber(documentNumber);
    }

    /**
     * Obtém estatísticas das empresas por porte
     */
    public List<Object[]> getCompanyStatisticsByFeature() {
        return companyRepository.countByFeature();
    }

    /**
     * Obtém estatísticas das empresas por tipo de atividade
     */
    public List<Object[]> getCompanyStatisticsByActivityType() {
        return companyRepository.countByActivityType();
    }

    /**
     * Obtém estatísticas das empresas por estado
     */
    public List<Object[]> getCompanyStatisticsByState() {
        return companyRepository.countByState();
    }

    /**
     * Obtém estatísticas das empresas por cidade
     */
    public List<Object[]> getCompanyStatisticsByCity() {
        return companyRepository.countByCity();
    }

    /**
     * Lista empresas mais recentes
     */
    public List<CompanyDto> findMostRecent() {
        List<Company> companies = companyRepository.findMostRecent();
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }

    /**
     * Lista empresas criadas em um período
     */
    public List<CompanyDto> findByPeriod(LocalDateTime startDate, LocalDateTime endDate) {
        List<Company> companies = companyRepository.findByCreatedAtBetween(startDate, endDate);
        return companies.stream().map(CompanyDto::new).collect(Collectors.toList());
    }
}
