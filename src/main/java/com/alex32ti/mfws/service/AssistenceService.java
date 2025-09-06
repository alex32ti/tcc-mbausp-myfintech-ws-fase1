package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.AssistenceDto;
import com.alex32ti.mfws.dto.AtendimentoMunicipioDto;
import com.alex32ti.mfws.dto.SimulationRequestDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.CreditLine;
import com.alex32ti.mfws.repository.AssistenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AssistenceService {

    @Autowired
    private ClientService clientService;

    @Autowired
    private CreditLineService creditLineService;

    @Autowired
    private AssistenceFactory assistenceFactory;

    @Autowired
    private AssistenceRepository assistenceRepository;

    @Autowired
    private CreditProcessCommentService assistenceCommentService;

    

    public Long createAssistence(SimulationRequestDto s) {
        if(!s.getIsSimulated()){
            throw  new MFBussinessRuleException("A simulação não foi realizada");
        }
        Client client = clientService.findOrCreateClient(s.getClient());
        CreditLine creditLine= creditLineService.findCreditLine(s.getCreditLine());
        if(creditLine==null){
            throw  new MFBussinessRuleException("Linha de crédito não encontrada");
        }

        Assistence assistenceSaved = assistenceFactory.createAssistence(s, client, creditLine);

        System.out.println("Assistence created");
        return assistenceSaved.getId();
    }

    public List<AssistenceDto> findByClientId(Long clientId) {
        List<Assistence> assistences = assistenceRepository.findByClientId(clientId);
        return AssistenceDto.fromList(assistences);
    }

    public AssistenceDto findById(Long id) {
        Optional<Assistence> assistence = assistenceRepository.findById(id);
        return assistence.map(AssistenceDto::new).orElse(null);
    }

    public List<AssistenceDto> findAll() {
        List<Assistence> assistences = assistenceRepository.findAll();
        return AssistenceDto.fromList(assistences);
    }

    public Page<AssistenceDto> findAllPaginated(Pageable pageable) {
        Page<Assistence> assistences = assistenceRepository.findAll(pageable);
        return assistences.map(AssistenceDto::new);
    }

    public Page<AssistenceDto> findAllPaginatedWithFilters(
            Pageable pageable,
            Long creditLineId,
            String clientName,
            String documentNumber,
            AssistenceStatusEnum status,
            LocalDateTime startDate,
            LocalDateTime endDate,
            BigDecimal minAmount,
            BigDecimal maxAmount) {
        
        Page<Assistence> assistences = assistenceRepository.findAllWithFilters(
                creditLineId, clientName, documentNumber, status,
                startDate, endDate, minAmount, maxAmount, pageable);
        
        return assistences.map(AssistenceDto::new);
    }

    public AssistenceDto updateStatus(Long id, String status) {
        Optional<Assistence> assistenceOpt = assistenceRepository.findById(id);
        if (assistenceOpt.isPresent()) {
            Assistence assistence = assistenceOpt.get();
            try {
                AssistenceStatusEnum previousStatus = assistence.getStatus();
                AssistenceStatusEnum newStatusEnum = AssistenceStatusEnum.valueOf(status.toUpperCase());
                
                assistence.setStatus(newStatusEnum);
                Assistence savedAssistence = assistenceRepository.save(assistence);
                
                // Criar comentário automático quando há mudança de status
                assistenceCommentService.createAutomaticComment(id, previousStatus, newStatusEnum);
                
                return new AssistenceDto(savedAssistence);
            } catch (IllegalArgumentException e) {
                throw new MFBussinessRuleException("Status inválido: " + status);
            }
        }
        return null;
    }

    public AssistenceDto updateStatusWithComment(Long id, String status, String comment) {
        Optional<Assistence> assistenceOpt = assistenceRepository.findById(id);
        if (assistenceOpt.isPresent()) {
            Assistence assistence = assistenceOpt.get();
            try {
                AssistenceStatusEnum previousStatus = assistence.getStatus();
                AssistenceStatusEnum newStatusEnum = AssistenceStatusEnum.valueOf(status.toUpperCase());
                
                assistence.setStatus(newStatusEnum);
                Assistence savedAssistence = assistenceRepository.save(assistence);
                
                // Criar comentário com a mudança de status
                assistenceCommentService.createComment(id, comment, previousStatus, newStatusEnum);
                
                return new AssistenceDto(savedAssistence);
            } catch (IllegalArgumentException e) {
                throw new MFBussinessRuleException("Status inválido: " + status);
            }
        }
        return null;
    }

    public List<AssistenceDto> findByUserId(Long userId) {
        Client client = clientService.findClientByUserId(userId);
        if (client == null) {
            throw new MFBussinessRuleException("Cliente não encontrado para o usuário com ID: " + userId);
        }

        List<Assistence> assistences = assistenceRepository.findByClientId(client.getId());
        return AssistenceDto.fromList(assistences);
    }

    public List<AtendimentoMunicipioDto> getAssistencesByMunicipioInPeriod(LocalDateTime startDate, LocalDateTime endDate) {
        List<Object[]> results = assistenceRepository.countAssistencesByMunicipioInPeriod(startDate, endDate);
        
        return results.stream()
                .map(result -> new AtendimentoMunicipioDto((String) result[0], (Number) result[1]))
                .collect(Collectors.toList());
    }

}
