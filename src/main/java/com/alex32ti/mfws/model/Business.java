package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "business")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Business {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assistence_id", nullable = false)
    @NotNull(message = "Assistence é obrigatória")
    private Assistence assistence;

    @Column(name = "activity_id", nullable = false)
    @NotNull(message = "ID da atividade é obrigatório")
    private Integer activityId;

    @Column(name = "structure_id", nullable = false)
    @NotNull(message = "ID da estrutura é obrigatório")
    private Integer structureId;

    // Atributos do negócio (BusinessAttributes do frontend)
    @Column(name = "feature", nullable = false, length = 50)
    @NotBlank(message = "Porte da empresa é obrigatório")
    private String feature;

    @Column(name = "acting_time", nullable = false, length = 50)
    @NotBlank(message = "Tempo de atuação é obrigatório")
    private String actingTime;

    @Column(name = "activity_type", nullable = false, length = 50)
    @NotBlank(message = "Tipo de atividade é obrigatório")
    private String activityType;

    @Column(name = "income", nullable = false, length = 50)
    @NotBlank(message = "Faturamento é obrigatório")
    private String income;

    @Column(name = "local", nullable = false, length = 50)
    @NotBlank(message = "Situação do imóvel é obrigatória")
    private String local;

    @Column(name = "administrative_controls", nullable = false, length = 100)
    @NotBlank(message = "Controles administrativos são obrigatórios")
    private String administrativeControls;

    @Column(name = "business_plan", length = 500)
    private String businessPlan;

    @Column(name = "number_employees")
    private Integer numberEmployees;

    @Column(name = "years_experience")
    private Integer yearsExperience;

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Construtores de conveniência
    public Business(Assistence assistence, Integer activityId, Integer structureId, 
                   String feature, String actingTime, String activityType, 
                   String income, String local, String administrativeControls) {
        this.assistence = assistence;
        this.activityId = activityId;
        this.structureId = structureId;
        this.feature = feature;
        this.actingTime = actingTime;
        this.activityType = activityType;
        this.income = income;
        this.local = local;
        this.administrativeControls = administrativeControls;
    }

    // Métodos utilitários

    /**
     * Retorna se a empresa possui funcionários baseado no número informado
     */
    public boolean hasEmployees() {
        return numberEmployees != null && numberEmployees > 0;
    }

    /**
     * Retorna a descrição do porte da empresa
     */
    public String getFeatureDescription() {
        return switch (feature) {
            case "micro" -> "Microempresa";
            case "pequena" -> "Pequena Empresa";
            case "media" -> "Média Empresa";
            case "grande" -> "Grande Empresa";
            default -> feature;
        };
    }

    /**
     * Retorna a descrição do tempo de atuação
     */
    public String getActingTimeDescription() {
        return switch (actingTime) {
            case "menos_1_ano" -> "Menos de 1 ano";
            case "1_2_anos" -> "1 a 2 anos";
            case "2_5_anos" -> "2 a 5 anos";
            case "5_10_anos" -> "5 a 10 anos";
            case "mais_10_anos" -> "Mais de 10 anos";
            default -> actingTime;
        };
    }

    /**
     * Retorna a descrição do tipo de atividade
     */
    public String getActivityTypeDescription() {
        return switch (activityType) {
            case "comercio" -> "Comércio";
            case "servico" -> "Serviço";
            case "industria" -> "Indústria";
            case "agricultura" -> "Agricultura";
            case "misto" -> "Misto";
            default -> activityType;
        };
    }

    /**
     * Retorna a descrição do faturamento
     */
    public String getIncomeDescription() {
        return switch (income) {
            case "ate_5000" -> "Até R$ 5.000";
            case "5000_10000" -> "R$ 5.000 a R$ 10.000";
            case "10000_20000" -> "R$ 10.000 a R$ 20.000";
            case "20000_50000" -> "R$ 20.000 a R$ 50.000";
            case "acima_50000" -> "Acima de R$ 50.000";
            default -> income;
        };
    }

    /**
     * Retorna a descrição da situação do imóvel
     */
    public String getLocalDescription() {
        return switch (local) {
            case "proprio" -> "Próprio";
            case "alugado" -> "Alugado";
            case "cedido" -> "Cedido";
            case "financiado" -> "Financiado";
            default -> local;
        };
    }

    /**
     * Retorna a descrição dos controles administrativos
     */
    public String getAdministrativeControlsDescription() {
        return switch (administrativeControls) {
            case "controle_estoque" -> "Controle de Estoque";
            case "controle_financeiro" -> "Controle Financeiro";
            case "controle_vendas" -> "Controle de Vendas";
            case "controle_clientes" -> "Controle de Clientes";
            case "nenhum" -> "Nenhum controle específico";
            default -> administrativeControls;
        };
    }

    /**
     * Retorna o nome da atividade baseado no ID
     */
    public String getActivityName() {
        return switch (activityId) {
            case 1 -> "Comércio Varejista";
            case 2 -> "Prestação de Serviços";
            case 3 -> "Indústria";
            case 4 -> "Agricultura";
            case 5 -> "Construção Civil";
            case 6 -> "Transporte";
            case 7 -> "Alimentação";
            case 8 -> "Beleza e Estética";
            case 9 -> "Tecnologia";
            case 10 -> "Consultoria";
            default -> "Atividade " + activityId;
        };
    }

    /**
     * Retorna o nome da estrutura baseado no ID
     */
    public String getStructureName() {
        return switch (structureId) {
            case 1 -> "Loja Física";
            case 2 -> "Loja Virtual";
            case 3 -> "Loja Física + Virtual";
            case 4 -> "Domicílio";
            case 5 -> "Itinerante";
            case 6 -> "Escritório";
            case 7 -> "Galpão/Depósito";
            default -> "Estrutura " + structureId;
        };
    }

    /**
     * Valida se todos os campos obrigatórios estão preenchidos
     */
    public boolean isValid() {
        return assistence != null &&
               activityId != null && activityId > 0 &&
               structureId != null && structureId > 0 &&
               feature != null && !feature.trim().isEmpty() &&
               actingTime != null && !actingTime.trim().isEmpty() &&
               activityType != null && !activityType.trim().isEmpty() &&
               income != null && !income.trim().isEmpty() &&
               local != null && !local.trim().isEmpty() &&
               administrativeControls != null && !administrativeControls.trim().isEmpty();
    }

    /**
     * Retorna um resumo textual do negócio
     */
    public String getSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Atividade: ").append(getActivityName()).append(" | ");
        summary.append("Estrutura: ").append(getStructureName()).append(" | ");
        summary.append("Porte: ").append(getFeatureDescription()).append(" | ");
        summary.append("Tempo de Atuação: ").append(getActingTimeDescription()).append(" | ");
        summary.append("Faturamento: ").append(getIncomeDescription());
        
        if (hasEmployees()) {
            summary.append(" | Funcionários: ").append(numberEmployees);
        }
        
        if (yearsExperience != null && yearsExperience > 0) {
            summary.append(" | Experiência: ").append(yearsExperience).append(" anos");
        }
        
        return summary.toString();
    }
}
