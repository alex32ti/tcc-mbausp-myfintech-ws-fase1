package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Business;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class BusinessDto {

    private Long id;
    
    @NotNull(message = "ID da assistência é obrigatório")
    private Long assistenceId;

    @NotNull(message = "ID da atividade é obrigatório")
    private Integer activityId;

    @NotNull(message = "ID da estrutura é obrigatório")
    private Integer structureId;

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

    public BusinessDto(Business business) {
        this.id = business.getId();
        this.assistenceId = business.getAssistence() != null ? business.getAssistence().getId() : null;
        this.activityId = business.getActivityId();
        this.structureId = business.getStructureId();
        this.feature = business.getFeature();
        this.actingTime = business.getActingTime();
        this.activityType = business.getActivityType();
        this.income = business.getIncome();
        this.local = business.getLocal();
        this.administrativeControls = business.getAdministrativeControls();
        this.businessPlan = business.getBusinessPlan();
        this.numberEmployees = business.getNumberEmployees();
        this.yearsExperience = business.getYearsExperience();
        this.createdAt = business.getCreatedAt();
        this.updatedAt = business.getUpdatedAt();

        // Preenchendo campos de descrição
        this.activityName = business.getActivityName();
        this.structureName = business.getStructureName();
        this.featureDescription = business.getFeatureDescription();
        this.actingTimeDescription = business.getActingTimeDescription();
        this.activityTypeDescription = business.getActivityTypeDescription();
        this.incomeDescription = business.getIncomeDescription();
        this.localDescription = business.getLocalDescription();
        this.administrativeControlsDescription = business.getAdministrativeControlsDescription();
    }

    /**
     * Construtor para criação de DTO sem entidade (para requisições de criação)
     */
    public BusinessDto(Long assistenceId, Integer activityId, Integer structureId, 
                      String feature, String actingTime, String activityType, 
                      String income, String local, String administrativeControls) {
        this.assistenceId = assistenceId;
        this.activityId = activityId;
        this.structureId = structureId;
        this.feature = feature;
        this.actingTime = actingTime;
        this.activityType = activityType;
        this.income = income;
        this.local = local;
        this.administrativeControls = administrativeControls;
    }

    /**
     * Retorna se a empresa possui funcionários
     */
    public boolean hasEmployees() {
        return numberEmployees != null && numberEmployees > 0;
    }

    /**
     * Retorna um resumo do negócio
     */
    public String getSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Atividade: ").append(activityName != null ? activityName : "N/A").append(" | ");
        summary.append("Estrutura: ").append(structureName != null ? structureName : "N/A").append(" | ");
        summary.append("Porte: ").append(featureDescription != null ? featureDescription : feature).append(" | ");
        summary.append("Tempo de Atuação: ").append(actingTimeDescription != null ? actingTimeDescription : actingTime).append(" | ");
        summary.append("Faturamento: ").append(incomeDescription != null ? incomeDescription : income);
        
        if (hasEmployees()) {
            summary.append(" | Funcionários: ").append(numberEmployees);
        }
        
        if (yearsExperience != null && yearsExperience > 0) {
            summary.append(" | Experiência: ").append(yearsExperience).append(" anos");
        }
        
        return summary.toString();
    }
}
