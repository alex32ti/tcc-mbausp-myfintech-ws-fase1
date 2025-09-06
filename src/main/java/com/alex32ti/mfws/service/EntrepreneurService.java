package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.EntrepreneurDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.Entrepreneur;
import com.alex32ti.mfws.repository.AssistenceRepository;
import com.alex32ti.mfws.repository.EntrepreneurRepository;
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
public class EntrepreneurService {

    @Autowired
    private EntrepreneurRepository entrepreneurRepository;

    @Autowired
    private AssistenceRepository assistenceRepository;

    /**
     * Cria um novo empresário
     */
    @Transactional
    public EntrepreneurDto createEntrepreneur(EntrepreneurDto entrepreneurDto) {
        // Verifica se a assistência existe
        Assistence assistence = assistenceRepository.findById(entrepreneurDto.getAssistenceId())
                .orElseThrow(() -> new MFBussinessRuleException("Assistência não encontrada com ID: " + entrepreneurDto.getAssistenceId()));

        // Verifica se já existe empresário para esta assistência
        if (entrepreneurRepository.existsByAssistenceId(entrepreneurDto.getAssistenceId())) {
            throw new MFBussinessRuleException("Já existe um empresário cadastrado para esta assistência");
        }

        // Verifica se já existe empresário com este CPF
        if (entrepreneurRepository.existsByDocumentNumber(entrepreneurDto.getDocumentNumber())) {
            throw new MFBussinessRuleException("Já existe um empresário cadastrado com este CPF: " + entrepreneurDto.getDocumentNumber());
        }

        // Converte DTO para entidade
        Entrepreneur entrepreneur = convertDtoToEntity(entrepreneurDto);
        entrepreneur.setAssistence(assistence);

        // Salva no banco
        entrepreneur = entrepreneurRepository.save(entrepreneur);

        return new EntrepreneurDto(entrepreneur);
    }

    /**
     * Atualiza um empresário existente
     */
    @Transactional
    public EntrepreneurDto updateEntrepreneur(Long id, EntrepreneurDto entrepreneurDto) {
        // Busca o empresário existente
        Entrepreneur existingEntrepreneur = entrepreneurRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Empresário não encontrado com ID: " + id));

        // Verifica se o CPF foi alterado e se já existe outro empresário com o novo CPF
        if (!existingEntrepreneur.getDocumentNumber().equals(entrepreneurDto.getDocumentNumber())) {
            if (entrepreneurRepository.existsByDocumentNumber(entrepreneurDto.getDocumentNumber())) {
                throw new MFBussinessRuleException("Já existe um empresário cadastrado com este CPF: " + entrepreneurDto.getDocumentNumber());
            }
        }

        // Atualiza os campos
        updateEntityFromDto(existingEntrepreneur, entrepreneurDto);

        // Salva as alterações
        existingEntrepreneur = entrepreneurRepository.save(existingEntrepreneur);

        return new EntrepreneurDto(existingEntrepreneur);
    }

    /**
     * Busca um empresário por ID
     */
    public EntrepreneurDto findById(Long id) {
        Entrepreneur entrepreneur = entrepreneurRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Empresário não encontrado com ID: " + id));

        return new EntrepreneurDto(entrepreneur);
    }

    /**
     * Busca empresário por ID da assistência
     */
    public Optional<EntrepreneurDto> findByAssistenceId(Long assistenceId) {
        return entrepreneurRepository.findByAssistenceId(assistenceId)
                .map(EntrepreneurDto::new);
    }

    /**
     * Busca empresário por CPF
     */
    public Optional<EntrepreneurDto> findByDocumentNumber(String documentNumber) {
        return entrepreneurRepository.findByDocumentNumber(documentNumber)
                .map(EntrepreneurDto::new);
    }

    /**
     * Lista todos os empresários com paginação
     */
    public Page<EntrepreneurDto> findAll(Pageable pageable) {
        return entrepreneurRepository.findAll(pageable)
                .map(EntrepreneurDto::new);
    }

    /**
     * Lista empresários por profissão
     */
    public List<EntrepreneurDto> findByOccupationId(Integer occupationId) {
        return entrepreneurRepository.findByOccupationId(occupationId)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários por gênero
     */
    public List<EntrepreneurDto> findByGenderId(Integer genderId) {
        return entrepreneurRepository.findByGenderId(genderId)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários por estado civil
     */
    public List<EntrepreneurDto> findByMaterialStatusId(Integer materialStatusId) {
        return entrepreneurRepository.findByMaterialStatusId(materialStatusId)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários por cidade
     */
    public List<EntrepreneurDto> findByCity(String city) {
        return entrepreneurRepository.findByAddressCity(city)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários por estado
     */
    public List<EntrepreneurDto> findByState(String state) {
        return entrepreneurRepository.findByAddressState(state)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários casados ou em união estável
     */
    public List<EntrepreneurDto> findMarriedEntrepreneurs() {
        return entrepreneurRepository.findMarriedEntrepreneurs()
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários por cliente
     */
    public List<EntrepreneurDto> findByClientId(Long clientId) {
        return entrepreneurRepository.findByClientId(clientId)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários com cônjuge cadastrado
     */
    public List<EntrepreneurDto> findEntrepreneursWithSpouse() {
        return entrepreneurRepository.findEntrepreneursWithSpouse()
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Busca empresários por nome
     */
    public List<EntrepreneurDto> findByName(String name) {
        return entrepreneurRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Busca empresário por email
     */
    public Optional<EntrepreneurDto> findByEmail(String email) {
        return entrepreneurRepository.findByEmail(email)
                .map(EntrepreneurDto::new);
    }

    /**
     * Remove um empresário
     */
    @Transactional
    public void deleteEntrepreneur(Long id) {
        if (!entrepreneurRepository.existsById(id)) {
            throw new MFBussinessRuleException("Empresário não encontrado com ID: " + id);
        }

        entrepreneurRepository.deleteById(id);
    }

    /**
     * Verifica se existe empresário para uma assistência
     */
    public boolean existsByAssistenceId(Long assistenceId) {
        return entrepreneurRepository.existsByAssistenceId(assistenceId);
    }

    /**
     * Verifica se existe empresário com o CPF
     */
    public boolean existsByDocumentNumber(String documentNumber) {
        return entrepreneurRepository.existsByDocumentNumber(documentNumber);
    }

    /**
     * Obtém estatísticas dos empresários por profissão
     */
    public List<Object[]> getEntrepreneurStatisticsByOccupation() {
        return entrepreneurRepository.getStatisticsByOccupation();
    }

    /**
     * Obtém estatísticas dos empresários por gênero
     */
    public List<Object[]> getEntrepreneurStatisticsByGender() {
        return entrepreneurRepository.getStatisticsByGender();
    }

    /**
     * Obtém estatísticas dos empresários por estado civil
     */
    public List<Object[]> getEntrepreneurStatisticsByMaterialStatus() {
        return entrepreneurRepository.getStatisticsByMaterialStatus();
    }

    /**
     * Obtém estatísticas dos empresários por estado
     */
    public List<Object[]> getEntrepreneurStatisticsByState() {
        return entrepreneurRepository.getStatisticsByState();
    }

    /**
     * Obtém estatísticas dos empresários por cidade
     */
    public List<Object[]> getEntrepreneurStatisticsByCity() {
        return entrepreneurRepository.getStatisticsByCity();
    }

    /**
     * Lista empresários mais recentes
     */
    public List<EntrepreneurDto> findMostRecent() {
        return entrepreneurRepository.findMostRecent()
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários criados em um período
     */
    public List<EntrepreneurDto> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return entrepreneurRepository.findByCreatedAtBetween(startDate, endDate)
                .stream()
                .map(EntrepreneurDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Lista empresários por faixa etária
     */
    // public List<EntrepreneurDto> findByAgeRange(Integer minAge, Integer maxAge) {
    //     return entrepreneurRepository.findByAgeRange(minAge, maxAge)
    //             .stream()
    //             .map(EntrepreneurDto::new)
    //             .collect(Collectors.toList());
    // }

    /**
     * Converte DTO para entidade
     */
    private Entrepreneur convertDtoToEntity(EntrepreneurDto dto) {
        Entrepreneur entrepreneur = new Entrepreneur();

        entrepreneur.setDocumentNumber(dto.getDocumentNumber());
        entrepreneur.setName(dto.getName());
        entrepreneur.setEmail(dto.getEmail());
        entrepreneur.setPhoneNumber(dto.getPhoneNumber());
        entrepreneur.setPhoneNumberWhatsapp(dto.getPhoneNumberWhatsapp());
        entrepreneur.setBirthday(dto.getBirthday());
        entrepreneur.setGenderId(dto.getGenderId());
        entrepreneur.setOccupationId(dto.getOccupationId());
        entrepreneur.setMaterialStatusId(dto.getMaterialStatusId());

        // Atributos
        entrepreneur.setBirthplace(dto.getBirthplace());
        entrepreneur.setNationality(dto.getNationality());
        entrepreneur.setFatherName(dto.getFatherName());
        entrepreneur.setMotherName(dto.getMotherName());
        entrepreneur.setTypeDocument(dto.getTypeDocument());
        entrepreneur.setRg(dto.getRg());
        entrepreneur.setIssuingAgencyRg(dto.getIssuingAgencyRg());
        entrepreneur.setShippingDate(dto.getShippingDate());
        entrepreneur.setExperienceCreditOperations(dto.getExperienceCreditOperations());
        entrepreneur.setNumberOfDependents(dto.getNumberOfDependents());

        // Campos do cônjuge
        entrepreneur.setMarriageRegime(dto.getMarriageRegime());
        entrepreneur.setSpouseName(dto.getSpouseName());
        entrepreneur.setSpouseDocumentNumber(dto.getSpouseDocumentNumber());
        entrepreneur.setSpousePhoneNumber(dto.getSpousePhoneNumber());
        entrepreneur.setSpousePhoneNumberWhatsapp(dto.getSpousePhoneNumberWhatsapp());
        entrepreneur.setSpouseGenderId(dto.getSpouseGenderId());
        entrepreneur.setSpouseRg(dto.getSpouseRg());
        entrepreneur.setSpouseIssuingAgencyRg(dto.getSpouseIssuingAgencyRg());
        entrepreneur.setSpouseShippingDate(dto.getSpouseShippingDate());

        // Endereço residencial
        entrepreneur.setAddressZipcode(dto.getAddressZipcode());
        entrepreneur.setAddressStreet(dto.getAddressStreet());
        entrepreneur.setAddressNumber(dto.getAddressNumber());
        entrepreneur.setAddressComplement(dto.getAddressComplement());
        entrepreneur.setAddressNeighborhood(dto.getAddressNeighborhood());
        entrepreneur.setAddressCity(dto.getAddressCity());
        entrepreneur.setAddressState(dto.getAddressState());
        entrepreneur.setAddressResidenceTimeCity(dto.getAddressResidenceTimeCity());
        entrepreneur.setAddressResidenceTimeProperty(dto.getAddressResidenceTimeProperty());
        entrepreneur.setAddressSituation(dto.getAddressSituation());

        // Endereço de correspondência
        entrepreneur.setMailingZipcode(dto.getMailingZipcode());
        entrepreneur.setMailingStreet(dto.getMailingStreet());
        entrepreneur.setMailingNumber(dto.getMailingNumber());
        entrepreneur.setMailingComplement(dto.getMailingComplement());
        entrepreneur.setMailingNeighborhood(dto.getMailingNeighborhood());
        entrepreneur.setMailingCity(dto.getMailingCity());
        entrepreneur.setMailingState(dto.getMailingState());
        entrepreneur.setSameHomeAddress(dto.getSameHomeAddress() != null ? dto.getSameHomeAddress() : true);

        return entrepreneur;
    }

    /**
     * Atualiza entidade com dados do DTO
     */
    private void updateEntityFromDto(Entrepreneur entrepreneur, EntrepreneurDto dto) {
        entrepreneur.setDocumentNumber(dto.getDocumentNumber());
        entrepreneur.setName(dto.getName());
        entrepreneur.setEmail(dto.getEmail());
        entrepreneur.setPhoneNumber(dto.getPhoneNumber());
        entrepreneur.setPhoneNumberWhatsapp(dto.getPhoneNumberWhatsapp());
        entrepreneur.setBirthday(dto.getBirthday());
        entrepreneur.setGenderId(dto.getGenderId());
        entrepreneur.setOccupationId(dto.getOccupationId());
        entrepreneur.setMaterialStatusId(dto.getMaterialStatusId());

        // Atributos
        entrepreneur.setBirthplace(dto.getBirthplace());
        entrepreneur.setNationality(dto.getNationality());
        entrepreneur.setFatherName(dto.getFatherName());
        entrepreneur.setMotherName(dto.getMotherName());
        entrepreneur.setTypeDocument(dto.getTypeDocument());
        entrepreneur.setRg(dto.getRg());
        entrepreneur.setIssuingAgencyRg(dto.getIssuingAgencyRg());
        entrepreneur.setShippingDate(dto.getShippingDate());
        entrepreneur.setExperienceCreditOperations(dto.getExperienceCreditOperations());
        entrepreneur.setNumberOfDependents(dto.getNumberOfDependents());

        // Campos do cônjuge
        entrepreneur.setMarriageRegime(dto.getMarriageRegime());
        entrepreneur.setSpouseName(dto.getSpouseName());
        entrepreneur.setSpouseDocumentNumber(dto.getSpouseDocumentNumber());
        entrepreneur.setSpousePhoneNumber(dto.getSpousePhoneNumber());
        entrepreneur.setSpousePhoneNumberWhatsapp(dto.getSpousePhoneNumberWhatsapp());
        entrepreneur.setSpouseGenderId(dto.getSpouseGenderId());
        entrepreneur.setSpouseRg(dto.getSpouseRg());
        entrepreneur.setSpouseIssuingAgencyRg(dto.getSpouseIssuingAgencyRg());
        entrepreneur.setSpouseShippingDate(dto.getSpouseShippingDate());

        // Endereço residencial
        entrepreneur.setAddressZipcode(dto.getAddressZipcode());
        entrepreneur.setAddressStreet(dto.getAddressStreet());
        entrepreneur.setAddressNumber(dto.getAddressNumber());
        entrepreneur.setAddressComplement(dto.getAddressComplement());
        entrepreneur.setAddressNeighborhood(dto.getAddressNeighborhood());
        entrepreneur.setAddressCity(dto.getAddressCity());
        entrepreneur.setAddressState(dto.getAddressState());
        entrepreneur.setAddressResidenceTimeCity(dto.getAddressResidenceTimeCity());
        entrepreneur.setAddressResidenceTimeProperty(dto.getAddressResidenceTimeProperty());
        entrepreneur.setAddressSituation(dto.getAddressSituation());

        // Endereço de correspondência
        entrepreneur.setMailingZipcode(dto.getMailingZipcode());
        entrepreneur.setMailingStreet(dto.getMailingStreet());
        entrepreneur.setMailingNumber(dto.getMailingNumber());
        entrepreneur.setMailingComplement(dto.getMailingComplement());
        entrepreneur.setMailingNeighborhood(dto.getMailingNeighborhood());
        entrepreneur.setMailingCity(dto.getMailingCity());
        entrepreneur.setMailingState(dto.getMailingState());
        entrepreneur.setSameHomeAddress(dto.getSameHomeAddress() != null ? dto.getSameHomeAddress() : true);
    }
}
