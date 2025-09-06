package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Company;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class CompanyDto {

    private Long id;
    
    @NotNull(message = "ID da assistência é obrigatório")
    private Long assistenceId;

    @NotBlank(message = "CNPJ é obrigatório")
    private String documentNumber;

    @NotBlank(message = "Razão social é obrigatória")
    private String companyName;

    @NotBlank(message = "Nome fantasia é obrigatório")
    private String fantasyName;

    @NotBlank(message = "Data de abertura é obrigatória")
    private String openingAt;

    @NotNull(message = "ID da atividade é obrigatório")
    private Integer activityId;

    @NotNull(message = "ID da estrutura é obrigatório")
    private Integer structureId;

    // Atributos da empresa
    @NotBlank(message = "Telefone principal é obrigatório")
    private String phoneNumber1;

    private String phoneNumber2;

    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail deve ter um formato válido")
    private String email;

    private String description;

    @NotNull(message = "Informação sobre funcionários é obrigatória")
    private Company.HasEmployees hasEmployees;

    @NotBlank(message = "Porte da empresa é obrigatório")
    private String feature;

    @NotBlank(message = "Tempo de atuação é obrigatório")
    private String actingTime;

    @NotBlank(message = "Tipo de atividade é obrigatório")
    private String activityType;

    @NotBlank(message = "Faturamento é obrigatório")
    private String income;

    @NotBlank(message = "Situação do imóvel é obrigatória")
    private String local;

    @NotBlank(message = "Controles administrativos são obrigatórios")
    private String administrativeControls;

    private String businessPlan;
    private Integer numberEmployees;
    private Integer yearsExperience;

    // Endereço comercial
    @NotBlank(message = "CEP comercial é obrigatório")
    private String comercialZipcode;

    @NotBlank(message = "Rua comercial é obrigatória")
    private String comercialStreet;

    @NotBlank(message = "Número comercial é obrigatório")
    private String comercialNumber;

    private String comercialComplement;

    @NotBlank(message = "Bairro comercial é obrigatório")
    private String comercialNeighborhood;

    @NotBlank(message = "Cidade comercial é obrigatória")
    private String comercialCity;

    @NotBlank(message = "Estado comercial é obrigatório")
    private String comercialState;

    private String comercialResidenceTimeCity;
    private String comercialResidenceTimeProperty;
    private String comercialSituation;

    // Endereço secundário (opcional)
    private String secondaryZipcode;
    private String secondaryStreet;
    private String secondaryNumber;
    private String secondaryComplement;
    private String secondaryNeighborhood;
    private String secondaryCity;
    private String secondaryState;
    private String secondaryResidenceTimeCity;
    private String secondaryResidenceTimeProperty;
    private String secondarySituation;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Campos auxiliares para exibição
    private String activityName;
    private String structureName;
    private String featureDescription;
    private String actingTimeDescription;
    private String activityTypeDescription;
    private String incomeDescription;
    private String localDescription;
    private String administrativeControlsDescription;
    private String formattedCNPJ;
    private String formattedCommercialAddress;
    private String formattedSecondaryAddress;

    public CompanyDto(Company company) {
        this.id = company.getId();
        this.assistenceId = company.getAssistence() != null ? company.getAssistence().getId() : null;
        this.documentNumber = company.getDocumentNumber();
        this.companyName = company.getCompanyName();
        this.fantasyName = company.getFantasyName();
        this.openingAt = company.getOpeningAt();
        this.activityId = company.getActivityId();
        this.structureId = company.getStructureId();
        this.phoneNumber1 = company.getPhoneNumber1();
        this.phoneNumber2 = company.getPhoneNumber2();
        this.email = company.getEmail();
        this.description = company.getDescription();
        this.hasEmployees = company.getHasEmployees();
        this.feature = company.getFeature();
        this.actingTime = company.getActingTime();
        this.activityType = company.getActivityType();
        this.income = company.getIncome();
        this.local = company.getLocal();
        this.administrativeControls = company.getAdministrativeControls();
        this.businessPlan = company.getBusinessPlan();
        this.numberEmployees = company.getNumberEmployees();
        this.yearsExperience = company.getYearsExperience();
        this.comercialZipcode = company.getComercialZipcode();
        this.comercialStreet = company.getComercialStreet();
        this.comercialNumber = company.getComercialNumber();
        this.comercialComplement = company.getComercialComplement();
        this.comercialNeighborhood = company.getComercialNeighborhood();
        this.comercialCity = company.getComercialCity();
        this.comercialState = company.getComercialState();
        this.comercialResidenceTimeCity = company.getComercialResidenceTimeCity();
        this.comercialResidenceTimeProperty = company.getComercialResidenceTimeProperty();
        this.comercialSituation = company.getComercialSituation();
        this.secondaryZipcode = company.getSecondaryZipcode();
        this.secondaryStreet = company.getSecondaryStreet();
        this.secondaryNumber = company.getSecondaryNumber();
        this.secondaryComplement = company.getSecondaryComplement();
        this.secondaryNeighborhood = company.getSecondaryNeighborhood();
        this.secondaryCity = company.getSecondaryCity();
        this.secondaryState = company.getSecondaryState();
        this.secondaryResidenceTimeCity = company.getSecondaryResidenceTimeCity();
        this.secondaryResidenceTimeProperty = company.getSecondaryResidenceTimeProperty();
        this.secondarySituation = company.getSecondarySituation();
        this.createdAt = company.getCreatedAt();
        this.updatedAt = company.getUpdatedAt();

        // Preenchendo campos de descrição
        this.featureDescription = company.getFeatureDescription();
        this.actingTimeDescription = company.getActingTimeDescription();
        this.activityTypeDescription = company.getActivityTypeDescription();
        this.incomeDescription = company.getIncomeDescription();
        this.localDescription = company.getLocalDescription();
        this.administrativeControlsDescription = company.getAdministrativeControlsDescription();
        this.formattedCNPJ = company.getFormattedCNPJ();
        this.formattedCommercialAddress = company.getFormattedCommercialAddress();
        this.formattedSecondaryAddress = company.getFormattedSecondaryAddress();
    }

    /**
     * Construtor para criação de DTO sem entidade (para requisições de criação)
     */
    public CompanyDto(Long assistenceId, String documentNumber, String companyName, 
                     String fantasyName, String openingAt, Integer activityId, Integer structureId,
                     String phoneNumber1, String email, Company.HasEmployees hasEmployees, 
                     String feature, String actingTime, String activityType, String income,
                     String local, String administrativeControls, String comercialZipcode,
                     String comercialStreet, String comercialNumber, String comercialNeighborhood,
                     String comercialCity, String comercialState) {
        this.assistenceId = assistenceId;
        this.documentNumber = documentNumber;
        this.companyName = companyName;
        this.fantasyName = fantasyName;
        this.openingAt = openingAt;
        this.activityId = activityId;
        this.structureId = structureId;
        this.phoneNumber1 = phoneNumber1;
        this.email = email;
        this.hasEmployees = hasEmployees;
        this.feature = feature;
        this.actingTime = actingTime;
        this.activityType = activityType;
        this.income = income;
        this.local = local;
        this.administrativeControls = administrativeControls;
        this.comercialZipcode = comercialZipcode;
        this.comercialStreet = comercialStreet;
        this.comercialNumber = comercialNumber;
        this.comercialNeighborhood = comercialNeighborhood;
        this.comercialCity = comercialCity;
        this.comercialState = comercialState;
    }

    /**
     * Retorna se a empresa possui funcionários
     */
    public boolean hasEmployeesNumber() {
        return numberEmployees != null && numberEmployees > 0;
    }

    /**
     * Retorna se tem endereço secundário
     */
    public boolean hasSecondaryAddress() {
        return secondaryStreet != null && !secondaryStreet.isEmpty() &&
               secondaryNumber != null && !secondaryNumber.isEmpty();
    }

    /**
     * Retorna um resumo da empresa
     */
    public String getSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Empresa: ").append(fantasyName != null ? fantasyName : "N/A");
        summary.append(" | CNPJ: ").append(formattedCNPJ != null ? formattedCNPJ : "N/A");
        summary.append(" | Porte: ").append(featureDescription != null ? featureDescription : feature);
        summary.append(" | Atividade: ").append(activityName != null ? activityName : "N/A");
        summary.append(" | Cidade: ").append(comercialCity != null ? comercialCity : "N/A");
        summary.append("/").append(comercialState != null ? comercialState : "N/A");
        
        if (hasEmployeesNumber()) {
            summary.append(" | Funcionários: ").append(numberEmployees);
        }
        
        if (yearsExperience != null && yearsExperience > 0) {
            summary.append(" | Experiência: ").append(yearsExperience).append(" anos");
        }
        
        return summary.toString();
    }
}
