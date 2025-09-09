package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "company", 
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_company_assistence", columnNames = {"assistence_id"}),
           @UniqueConstraint(name = "uk_company_document", columnNames = {"document_number"})
       },
       indexes = {
           @Index(name = "idx_company_assistence", columnList = "assistence_id"),
           @Index(name = "idx_company_document", columnList = "document_number"),
           @Index(name = "idx_company_activity", columnList = "activity_id"),
           @Index(name = "idx_company_structure", columnList = "structure_id"),
           @Index(name = "idx_company_feature", columnList = "feature"),
           @Index(name = "idx_company_activity_type", columnList = "activity_type"),
           @Index(name = "idx_company_income", columnList = "income"),
           @Index(name = "idx_company_city", columnList = "comercial_city"),
           @Index(name = "idx_company_state", columnList = "comercial_state"),
           @Index(name = "idx_company_created", columnList = "created_at")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Company {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assistence_id", nullable = false)
    @NotNull(message = "Assistence é obrigatória")
    private Assistence assistence;

    @Column(name = "document_number", nullable = false, length = 18, unique = true)
    @NotBlank(message = "CNPJ é obrigatório")
    private String documentNumber;

    @Column(name = "company_name", nullable = false)
    @NotBlank(message = "Razão social é obrigatória")
    private String companyName;

    @Column(name = "fantasy_name", nullable = false)
    @NotBlank(message = "Nome fantasia é obrigatório")
    private String fantasyName;

    @Column(name = "opening_at", nullable = false, length = 10)
    @NotBlank(message = "Data de abertura é obrigatória")
    private String openingAt;

    @Column(name = "activity_id", nullable = false)
    @NotNull(message = "ID da atividade é obrigatório")
    private Integer activityId;

    @Column(name = "structure_id", nullable = false)
    @NotNull(message = "ID da estrutura é obrigatório")
    private Integer structureId;

    // Atributos da empresa
    @Column(name = "phone_number1", nullable = false, length = 20)
    @NotBlank(message = "Telefone principal é obrigatório")
    private String phoneNumber1;

    @Column(name = "phone_number2", length = 20)
    private String phoneNumber2;

    @Column(name = "email", nullable = false)
    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail deve ter um formato válido")
    private String email;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "has_employes", nullable = false)
    @NotNull(message = "Informação sobre funcionários é obrigatória")
    private HasEmployees hasEmployees;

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

    @Column(name = "business_plan", columnDefinition = "TEXT")
    private String businessPlan;

    @Column(name = "number_employees")
    private Integer numberEmployees;

    @Column(name = "years_experience")
    private Integer yearsExperience;

    // Endereço comercial
    @Column(name = "comercial_zipcode", nullable = false, length = 10)
    @NotBlank(message = "CEP comercial é obrigatório")
    private String comercialZipcode;

    @Column(name = "comercial_street", nullable = false)
    @NotBlank(message = "Rua comercial é obrigatória")
    private String comercialStreet;

    @Column(name = "comercial_number", nullable = false, length = 20)
    @NotBlank(message = "Número comercial é obrigatório")
    private String comercialNumber;

    @Column(name = "comercial_complement")
    private String comercialComplement;

    @Column(name = "comercial_neighborhood", nullable = false)
    @NotBlank(message = "Bairro comercial é obrigatório")
    private String comercialNeighborhood;

    @Column(name = "comercial_city", nullable = false)
    @NotBlank(message = "Cidade comercial é obrigatória")
    private String comercialCity;

    @Column(name = "comercial_state", nullable = false, length = 2)
    @NotBlank(message = "Estado comercial é obrigatório")
    private String comercialState;

    @Column(name = "comercial_residence_time_city", length = 50)
    private String comercialResidenceTimeCity;

    @Column(name = "comercial_residence_time_property", length = 50)
    private String comercialResidenceTimeProperty;

    @Column(name = "comercial_situation", length = 50)
    private String comercialSituation;

    // Endereço secundário (opcional)
    @Column(name = "secondary_zipcode", length = 10)
    private String secondaryZipcode;

    @Column(name = "secondary_street")
    private String secondaryStreet;

    @Column(name = "secondary_number", length = 20)
    private String secondaryNumber;

    @Column(name = "secondary_complement")
    private String secondaryComplement;

    @Column(name = "secondary_neighborhood")
    private String secondaryNeighborhood;

    @Column(name = "secondary_city")
    private String secondaryCity;

    @Column(name = "secondary_state", length = 2)
    private String secondaryState;

    @Column(name = "secondary_residence_time_city", length = 50)
    private String secondaryResidenceTimeCity;

    @Column(name = "secondary_residence_time_property", length = 50)
    private String secondaryResidenceTimeProperty;

    @Column(name = "secondary_situation", length = 50)
    private String secondarySituation;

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

    // Enum para has_employees
    public enum HasEmployees {
        YES, NO
    }

    // Construtores de conveniência
    public Company(Assistence assistence, String documentNumber, String companyName, 
                  String fantasyName, String openingAt, Integer activityId, Integer structureId,
                  String phoneNumber1, String email, HasEmployees hasEmployees, String feature,
                  String actingTime, String activityType, String income, String local,
                  String administrativeControls, String comercialZipcode, String comercialStreet,
                  String comercialNumber, String comercialNeighborhood, String comercialCity,
                  String comercialState) {
        this.assistence = assistence;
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

    // Métodos utilitários

    /**
     * Formata o CNPJ para exibição
     */
    public String getFormattedCNPJ() {
        if (documentNumber == null || documentNumber.isEmpty()) {
            return "";
        }
        
        String cleanCNPJ = documentNumber.replaceAll("\\D", "");
        if (cleanCNPJ.length() != 14) {
            return documentNumber;
        }
        
        return cleanCNPJ.replaceAll("(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})", "$1.$2.$3/$4-$5");
    }

    /**
     * Remove a formatação do CNPJ
     */
    public String getCleanCNPJ() {
        return documentNumber != null ? documentNumber.replaceAll("\\D", "") : "";
    }

    /**
     * Retorna se a empresa possui funcionários baseado no número informado
     */
    public boolean hasEmployeesNumber() {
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
            case "ate_81000" -> "Até R$ 81.000";
            case "81000_360000" -> "R$ 81.000 a R$ 360.000";
            case "360000_4800000" -> "R$ 360.000 a R$ 4.800.000";
            case "acima_4800000" -> "Acima de R$ 4.800.000";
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
            case "manual" -> "Manual";
            case "planilhas" -> "Planilhas Eletrônicas";
            case "software_simples" -> "Software Simples";
            case "erp" -> "Sistema ERP";
            case "nenhum" -> "Nenhum";
            default -> administrativeControls;
        };
    }

    /**
     * Retorna o endereço comercial formatado
     */
    public String getFormattedCommercialAddress() {
        if (comercialStreet == null || comercialNumber == null) {
            return "";
        }
        
        StringBuilder formatted = new StringBuilder();
        formatted.append(comercialStreet).append(", ").append(comercialNumber);
        
        if (comercialComplement != null && !comercialComplement.isEmpty()) {
            formatted.append(", ").append(comercialComplement);
        }
        
        formatted.append(" - ").append(comercialNeighborhood);
        formatted.append(" - ").append(comercialCity).append("/").append(comercialState);
        formatted.append(" - CEP: ").append(comercialZipcode);
        
        return formatted.toString();
    }

    /**
     * Verifica se tem endereço secundário
     */
    public boolean hasSecondaryAddress() {
        return secondaryStreet != null && !secondaryStreet.isEmpty() &&
               secondaryNumber != null && !secondaryNumber.isEmpty();
    }

    /**
     * Retorna o endereço secundário formatado
     */
    public String getFormattedSecondaryAddress() {
        if (!hasSecondaryAddress()) {
            return "";
        }
        
        StringBuilder formatted = new StringBuilder();
        formatted.append(secondaryStreet).append(", ").append(secondaryNumber);
        
        if (secondaryComplement != null && !secondaryComplement.isEmpty()) {
            formatted.append(", ").append(secondaryComplement);
        }
        
        formatted.append(" - ").append(secondaryNeighborhood);
        formatted.append(" - ").append(secondaryCity).append("/").append(secondaryState);
        formatted.append(" - CEP: ").append(secondaryZipcode);
        
        return formatted.toString();
    }

    /**
     * Valida se todos os campos obrigatórios estão preenchidos
     */
    public boolean isValid() {
        return documentNumber != null && !documentNumber.isEmpty() &&
               companyName != null && !companyName.isEmpty() &&
               fantasyName != null && !fantasyName.isEmpty() &&
               openingAt != null && !openingAt.isEmpty() &&
               activityId != null && activityId > 0 &&
               structureId != null && structureId > 0 &&
               phoneNumber1 != null && !phoneNumber1.isEmpty() &&
               email != null && !email.isEmpty() &&
               hasEmployees != null &&
               feature != null && !feature.isEmpty() &&
               actingTime != null && !actingTime.isEmpty() &&
               activityType != null && !activityType.isEmpty() &&
               income != null && !income.isEmpty() &&
               local != null && !local.isEmpty() &&
               administrativeControls != null && !administrativeControls.isEmpty() &&
               comercialZipcode != null && !comercialZipcode.isEmpty() &&
               comercialStreet != null && !comercialStreet.isEmpty() &&
               comercialNumber != null && !comercialNumber.isEmpty() &&
               comercialNeighborhood != null && !comercialNeighborhood.isEmpty() &&
               comercialCity != null && !comercialCity.isEmpty() &&
               comercialState != null && !comercialState.isEmpty();
    }

    /**
     * Retorna um resumo textual da empresa
     */
    public String getSummary() {
        return String.format("%s (%s) - %s - %s/%s", 
                fantasyName, getFormattedCNPJ(), getFeatureDescription(), 
                comercialCity, comercialState);
    }
}
