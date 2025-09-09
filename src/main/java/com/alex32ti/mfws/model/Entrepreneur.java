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
@Table(name = "entrepreneur",
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_entrepreneur_assistence", columnNames = {"assistence_id"}),
           @UniqueConstraint(name = "uk_entrepreneur_document", columnNames = {"document_number"})
       },
       indexes = {
           @Index(name = "idx_entrepreneur_assistence", columnList = "assistence_id"),
           @Index(name = "idx_entrepreneur_document", columnList = "document_number"),
           @Index(name = "idx_entrepreneur_name", columnList = "name"),
           @Index(name = "idx_entrepreneur_email", columnList = "email"),
           @Index(name = "idx_entrepreneur_gender", columnList = "gender_id"),
           @Index(name = "idx_entrepreneur_occupation", columnList = "occupation_id"),
           @Index(name = "idx_entrepreneur_material_status", columnList = "material_status_id"),
           @Index(name = "idx_entrepreneur_city", columnList = "address_city"),
           @Index(name = "idx_entrepreneur_state", columnList = "address_state"),
           @Index(name = "idx_entrepreneur_created", columnList = "created_at")
       })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Entrepreneur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assistence_id", nullable = false)
    @NotNull(message = "Assistence é obrigatória")
    private Assistence assistence;

    @Column(name = "document_number", nullable = false, length = 14, unique = true)
    @NotBlank(message = "CPF é obrigatório")
    private String documentNumber;

    @Column(name = "name", nullable = false)
    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @Column(name = "email", nullable = false)
    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail deve ter um formato válido")
    private String email;

    @Column(name = "phone_number", nullable = false, length = 20)
    @NotBlank(message = "Telefone é obrigatório")
    private String phoneNumber;

    @Column(name = "phone_number_whatsapp", nullable = false, length = 20)
    @NotBlank(message = "WhatsApp é obrigatório")
    private String phoneNumberWhatsapp;

    @Column(name = "birthday", nullable = false, length = 10)
    @NotBlank(message = "Data de nascimento é obrigatória")
    private String birthday;

    @Column(name = "gender_id", nullable = false)
    @NotNull(message = "Gênero é obrigatório")
    private Integer genderId;

    @Column(name = "occupation_id", nullable = false)
    @NotNull(message = "Profissão é obrigatória")
    private Integer occupationId;

    @Column(name = "material_status_id", nullable = false)
    @NotNull(message = "Estado civil é obrigatório")
    private Integer materialStatusId;

    // Atributos do empresário
    @Column(name = "birthplace", nullable = false)
    @NotBlank(message = "Local de nascimento é obrigatório")
    private String birthplace;

    @Column(name = "nationality", nullable = false, length = 50)
    @NotBlank(message = "Nacionalidade é obrigatória")
    private String nationality;

    @Column(name = "father_name", nullable = false)
    @NotBlank(message = "Nome do pai é obrigatório")
    private String fatherName;

    @Column(name = "mother_name", nullable = false)
    @NotBlank(message = "Nome da mãe é obrigatório")
    private String motherName;

    @Column(name = "type_document", nullable = false, length = 50)
    @NotBlank(message = "Tipo de documento é obrigatório")
    private String typeDocument;

    @Column(name = "rg", nullable = false, length = 20)
    @NotBlank(message = "RG é obrigatório")
    private String rg;

    @Column(name = "issuing_agency_rg", nullable = false, length = 20)
    @NotBlank(message = "Órgão emissor do RG é obrigatório")
    private String issuingAgencyRg;

    @Column(name = "shipping_date", nullable = false, length = 10)
    @NotBlank(message = "Data de expedição é obrigatória")
    private String shippingDate;

    @Column(name = "experience_credit_operations", nullable = false, length = 50)
    @NotBlank(message = "Experiência em operações de crédito é obrigatória")
    private String experienceCreditOperations;

    @Column(name = "number_of_dependents", nullable = false)
    @NotNull(message = "Número de dependentes é obrigatório")
    private Integer numberOfDependents;

    // Campos condicionais para casados/união estável
    @Column(name = "marriage_regime", length = 50)
    private String marriageRegime;

    @Column(name = "spouse_name")
    private String spouseName;

    @Column(name = "spouse_document_number", length = 14)
    private String spouseDocumentNumber;

    @Column(name = "spouse_phone_number", length = 20)
    private String spousePhoneNumber;

    @Column(name = "spouse_phone_number_whatsapp", length = 20)
    private String spousePhoneNumberWhatsapp;

    @Column(name = "spouse_gender_id")
    private Integer spouseGenderId;

    @Column(name = "spouse_rg", length = 20)
    private String spouseRg;

    @Column(name = "spouse_issuing_agency_rg", length = 20)
    private String spouseIssuingAgencyRg;

    @Column(name = "spouse_shipping_date", length = 10)
    private String spouseShippingDate;

    // Endereço residencial
    @Column(name = "address_zipcode", nullable = false, length = 10)
    @NotBlank(message = "CEP residencial é obrigatório")
    private String addressZipcode;

    @Column(name = "address_street", nullable = false)
    @NotBlank(message = "Rua residencial é obrigatória")
    private String addressStreet;

    @Column(name = "address_number", nullable = false, length = 20)
    @NotBlank(message = "Número residencial é obrigatório")
    private String addressNumber;

    @Column(name = "address_complement")
    private String addressComplement;

    @Column(name = "address_neighborhood", nullable = false)
    @NotBlank(message = "Bairro residencial é obrigatório")
    private String addressNeighborhood;

    @Column(name = "address_city", nullable = false)
    @NotBlank(message = "Cidade residencial é obrigatória")
    private String addressCity;

    @Column(name = "address_state", nullable = false, length = 2)
    @NotBlank(message = "Estado residencial é obrigatório")
    private String addressState;

    @Column(name = "address_residence_time_city", length = 50)
    private String addressResidenceTimeCity;

    @Column(name = "address_residence_time_property", length = 50)
    private String addressResidenceTimeProperty;

    @Column(name = "address_situation", length = 50)
    private String addressSituation;

    // Endereço de correspondência (opcional)
    @Column(name = "mailing_zipcode", length = 10)
    private String mailingZipcode;

    @Column(name = "mailing_street")
    private String mailingStreet;

    @Column(name = "mailing_number", length = 20)
    private String mailingNumber;

    @Column(name = "mailing_complement")
    private String mailingComplement;

    @Column(name = "mailing_neighborhood")
    private String mailingNeighborhood;

    @Column(name = "mailing_city")
    private String mailingCity;

    @Column(name = "mailing_state", length = 2)
    private String mailingState;

    @Column(name = "same_home_address", nullable = false)
    private Boolean sameHomeAddress = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Verifica se é casado ou em união estável
     */
    public boolean isMarried() {
        return materialStatusId != null && (materialStatusId == 2 || materialStatusId == 6);
    }

    /**
     * Verifica se tem cônjuge cadastrado
     */
    public boolean hasSpouse() {
        return spouseName != null && !spouseName.trim().isEmpty();
    }

    /**
     * Retorna endereço residencial formatado
     */
    public String getFormattedAddress() {
        StringBuilder address = new StringBuilder();
        
        if (addressStreet != null) address.append(addressStreet);
        if (addressNumber != null) address.append(", ").append(addressNumber);
        if (addressComplement != null && !addressComplement.trim().isEmpty()) {
            address.append(", ").append(addressComplement);
        }
        if (addressNeighborhood != null) address.append(" - ").append(addressNeighborhood);
        if (addressCity != null) address.append(", ").append(addressCity);
        if (addressState != null) address.append(" - ").append(addressState);
        if (addressZipcode != null) address.append(" - CEP: ").append(addressZipcode);
        
        return address.toString();
    }

    /**
     * Retorna endereço de correspondência formatado
     */
    public String getFormattedMailingAddress() {
        if (sameHomeAddress) {
            return getFormattedAddress();
        }
        
        StringBuilder address = new StringBuilder();
        
        if (mailingStreet != null) address.append(mailingStreet);
        if (mailingNumber != null) address.append(", ").append(mailingNumber);
        if (mailingComplement != null && !mailingComplement.trim().isEmpty()) {
            address.append(", ").append(mailingComplement);
        }
        if (mailingNeighborhood != null) address.append(" - ").append(mailingNeighborhood);
        if (mailingCity != null) address.append(", ").append(mailingCity);
        if (mailingState != null) address.append(" - ").append(mailingState);
        if (mailingZipcode != null) address.append(" - CEP: ").append(mailingZipcode);
        
        return address.toString();
    }

    /**
     * Formata o CPF para exibição
     */
    public String getFormattedCPF() {
        if (documentNumber == null || documentNumber.length() != 11) {
            return documentNumber;
        }
        
        return documentNumber.substring(0, 3) + "." +
               documentNumber.substring(3, 6) + "." +
               documentNumber.substring(6, 9) + "-" +
               documentNumber.substring(9, 11);
    }
}
