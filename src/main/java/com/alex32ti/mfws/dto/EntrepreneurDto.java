package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Entrepreneur;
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
public class EntrepreneurDto {

    private Long id;
    
    @NotNull(message = "ID da assistência é obrigatório")
    private Long assistenceId;

    @NotBlank(message = "CPF é obrigatório")
    private String documentNumber;

    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail deve ter um formato válido")
    private String email;

    @NotBlank(message = "Telefone é obrigatório")
    private String phoneNumber;

    @NotBlank(message = "WhatsApp é obrigatório")
    private String phoneNumberWhatsapp;

    @NotBlank(message = "Data de nascimento é obrigatória")
    private String birthday;

    @NotNull(message = "Gênero é obrigatório")
    private Integer genderId;

    @NotNull(message = "Profissão é obrigatória")
    private Integer occupationId;

    @NotNull(message = "Estado civil é obrigatório")
    private Integer materialStatusId;

    // Atributos do empresário
    @NotBlank(message = "Local de nascimento é obrigatório")
    private String birthplace;

    @NotBlank(message = "Nacionalidade é obrigatória")
    private String nationality;

    @NotBlank(message = "Nome do pai é obrigatório")
    private String fatherName;

    @NotBlank(message = "Nome da mãe é obrigatório")
    private String motherName;

    @NotBlank(message = "Tipo de documento é obrigatório")
    private String typeDocument;

    @NotBlank(message = "RG é obrigatório")
    private String rg;

    @NotBlank(message = "Órgão emissor do RG é obrigatório")
    private String issuingAgencyRg;

    @NotBlank(message = "Data de expedição é obrigatória")
    private String shippingDate;

    @NotBlank(message = "Experiência em operações de crédito é obrigatória")
    private String experienceCreditOperations;

    @NotNull(message = "Número de dependentes é obrigatório")
    private Integer numberOfDependents;

    // Campos condicionais para casados/união estável
    private String marriageRegime;
    private String spouseName;
    private String spouseDocumentNumber;
    private String spousePhoneNumber;
    private String spousePhoneNumberWhatsapp;
    private Integer spouseGenderId;
    private String spouseRg;
    private String spouseIssuingAgencyRg;
    private String spouseShippingDate;

    // Endereço residencial
    @NotBlank(message = "CEP residencial é obrigatório")
    private String addressZipcode;

    @NotBlank(message = "Rua residencial é obrigatória")
    private String addressStreet;

    @NotBlank(message = "Número residencial é obrigatório")
    private String addressNumber;

    private String addressComplement;

    @NotBlank(message = "Bairro residencial é obrigatório")
    private String addressNeighborhood;

    @NotBlank(message = "Cidade residencial é obrigatória")
    private String addressCity;

    @NotBlank(message = "Estado residencial é obrigatório")
    private String addressState;

    private String addressResidenceTimeCity;
    private String addressResidenceTimeProperty;
    private String addressSituation;

    // Endereço de correspondência (opcional)
    private String mailingZipcode;
    private String mailingStreet;
    private String mailingNumber;
    private String mailingComplement;
    private String mailingNeighborhood;
    private String mailingCity;
    private String mailingState;

    private Boolean sameHomeAddress;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Campos auxiliares para exibição
    private String genderName;
    private String occupationName;
    private String materialStatusName;
    private String formattedCPF;
    private String formattedAddress;
    private String formattedMailingAddress;
    private Boolean isMarried;
    private Boolean hasSpouse;

    public EntrepreneurDto(Entrepreneur entrepreneur) {
        this.id = entrepreneur.getId();
        this.assistenceId = entrepreneur.getAssistence().getId();
        this.documentNumber = entrepreneur.getDocumentNumber();
        this.name = entrepreneur.getName();
        this.email = entrepreneur.getEmail();
        this.phoneNumber = entrepreneur.getPhoneNumber();
        this.phoneNumberWhatsapp = entrepreneur.getPhoneNumberWhatsapp();
        this.birthday = entrepreneur.getBirthday();
        this.genderId = entrepreneur.getGenderId();
        this.occupationId = entrepreneur.getOccupationId();
        this.materialStatusId = entrepreneur.getMaterialStatusId();

        // Atributos
        this.birthplace = entrepreneur.getBirthplace();
        this.nationality = entrepreneur.getNationality();
        this.fatherName = entrepreneur.getFatherName();
        this.motherName = entrepreneur.getMotherName();
        this.typeDocument = entrepreneur.getTypeDocument();
        this.rg = entrepreneur.getRg();
        this.issuingAgencyRg = entrepreneur.getIssuingAgencyRg();
        this.shippingDate = entrepreneur.getShippingDate();
        this.experienceCreditOperations = entrepreneur.getExperienceCreditOperations();
        this.numberOfDependents = entrepreneur.getNumberOfDependents();

        // Campos do cônjuge
        this.marriageRegime = entrepreneur.getMarriageRegime();
        this.spouseName = entrepreneur.getSpouseName();
        this.spouseDocumentNumber = entrepreneur.getSpouseDocumentNumber();
        this.spousePhoneNumber = entrepreneur.getSpousePhoneNumber();
        this.spousePhoneNumberWhatsapp = entrepreneur.getSpousePhoneNumberWhatsapp();
        this.spouseGenderId = entrepreneur.getSpouseGenderId();
        this.spouseRg = entrepreneur.getSpouseRg();
        this.spouseIssuingAgencyRg = entrepreneur.getSpouseIssuingAgencyRg();
        this.spouseShippingDate = entrepreneur.getSpouseShippingDate();

        // Endereço residencial
        this.addressZipcode = entrepreneur.getAddressZipcode();
        this.addressStreet = entrepreneur.getAddressStreet();
        this.addressNumber = entrepreneur.getAddressNumber();
        this.addressComplement = entrepreneur.getAddressComplement();
        this.addressNeighborhood = entrepreneur.getAddressNeighborhood();
        this.addressCity = entrepreneur.getAddressCity();
        this.addressState = entrepreneur.getAddressState();
        this.addressResidenceTimeCity = entrepreneur.getAddressResidenceTimeCity();
        this.addressResidenceTimeProperty = entrepreneur.getAddressResidenceTimeProperty();
        this.addressSituation = entrepreneur.getAddressSituation();

        // Endereço de correspondência
        this.mailingZipcode = entrepreneur.getMailingZipcode();
        this.mailingStreet = entrepreneur.getMailingStreet();
        this.mailingNumber = entrepreneur.getMailingNumber();
        this.mailingComplement = entrepreneur.getMailingComplement();
        this.mailingNeighborhood = entrepreneur.getMailingNeighborhood();
        this.mailingCity = entrepreneur.getMailingCity();
        this.mailingState = entrepreneur.getMailingState();
        this.sameHomeAddress = entrepreneur.getSameHomeAddress();

        this.createdAt = entrepreneur.getCreatedAt();
        this.updatedAt = entrepreneur.getUpdatedAt();

        // Campos auxiliares
        this.formattedCPF = entrepreneur.getFormattedCPF();
        this.formattedAddress = entrepreneur.getFormattedAddress();
        this.formattedMailingAddress = entrepreneur.getFormattedMailingAddress();
        this.isMarried = entrepreneur.isMarried();
        this.hasSpouse = entrepreneur.hasSpouse();
    }

    /**
     * Construtor para criação de DTO sem entidade (para requisições de criação)
     */
}
