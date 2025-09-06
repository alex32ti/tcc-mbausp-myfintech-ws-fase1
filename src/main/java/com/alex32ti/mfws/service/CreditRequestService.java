package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.CreditRequestCreateDto;
import com.alex32ti.mfws.dto.CreditRequestDto;
import com.alex32ti.mfws.dto.CreditRequestWithAssistenceDto;
import com.alex32ti.mfws.dto.AssistenceDto;
import com.alex32ti.mfws.dto.ComplianceApprovalDto;
import com.alex32ti.mfws.dto.OperationalApprovalDto;
import com.alex32ti.mfws.dto.ClientApprovalDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.CreditLine;
import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.model.CreditRequestStatusEnum;
import com.alex32ti.mfws.repository.AssistenceRepository;
import com.alex32ti.mfws.repository.CreditLineRepository;
import com.alex32ti.mfws.repository.CreditRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CreditRequestService {

    @Autowired
    private CreditRequestRepository creditRequestRepository;

    @Autowired
    private AssistenceRepository assistenceRepository;

    @Autowired
    private CreditLineRepository creditLineRepository;

    @Autowired
    private AssistenceService assistenceService;

    @Autowired
    private ComplianceApprovalService complianceApprovalService;

    @Autowired
    private OperationalApprovalService operationalApprovalService;

    @Autowired
    private ClientApprovalService clientApprovalService;

    @Autowired
    private CreditProcessCommentService creditProcessCommentService;

    /**
     * Cria uma nova solicitação de crédito com IDs simples
     */
    @Transactional
    public CreditRequestDto createCreditRequest(CreditRequestCreateDto createDto) {
        validateCreditRequestCreateData(createDto);

        // Buscar assistência
        Assistence assistance = assistenceRepository.findById(createDto.getAssistanceId())
                .orElseThrow(() -> new MFBussinessRuleException("Assistência não encontrada"));

        // Buscar linha de crédito
        CreditLine creditLine = creditLineRepository.findById(createDto.getCreditLineId())
                .orElseThrow(() -> new MFBussinessRuleException("Linha de crédito não encontrada"));

        // Validar se já existe solicitação para esta assistência
        if (creditRequestRepository.existsByAssistanceId(assistance.getId())) {
            throw new MFBussinessRuleException("Já existe uma solicitação de crédito para esta assistência");
        }

        // Atualizar status da assistência para CONVERTED antes de criar o CreditRequest
        assistenceService.updateStatus(assistance.getId(), "CONVERTED");

        // Criar nova solicitação
        CreditRequest creditRequest = new CreditRequest(assistance, creditLine, createDto.getAmount(), 
                                                       createDto.getGracePeriod(), createDto.getMonths());

        CreditRequest savedCreditRequest = creditRequestRepository.save(creditRequest);
        return new CreditRequestDto(savedCreditRequest);
    }

    /**
     * Cria uma nova solicitação de crédito e retorna também a assistência atualizada
     */
    @Transactional
    public CreditRequestWithAssistenceDto createCreditRequestWithAssistence(CreditRequestCreateDto createDto) {
        validateCreditRequestCreateData(createDto);

        // Buscar assistência
        Assistence assistance = assistenceRepository.findById(createDto.getAssistanceId())
                .orElseThrow(() -> new MFBussinessRuleException("Assistência não encontrada"));

        // Buscar linha de crédito
        CreditLine creditLine = creditLineRepository.findById(createDto.getCreditLineId())
                .orElseThrow(() -> new MFBussinessRuleException("Linha de crédito não encontrada"));

        // Validar se já existe solicitação para esta assistência
        if (creditRequestRepository.existsByAssistanceId(assistance.getId())) {
            throw new MFBussinessRuleException("Já existe uma solicitação de crédito para esta assistência");
        }

        // Atualizar status da assistência para CONVERTED antes de criar o CreditRequest
        AssistenceDto updatedAssistence = assistenceService.updateStatus(assistance.getId(), "CONVERTED");

        // Criar nova solicitação
        CreditRequest creditRequest = new CreditRequest(assistance, creditLine, createDto.getAmount(), 
                                                       createDto.getGracePeriod(), createDto.getMonths());

        CreditRequest savedCreditRequest = creditRequestRepository.save(creditRequest);
        CreditRequestDto creditRequestDto = new CreditRequestDto(savedCreditRequest);
        
        return new CreditRequestWithAssistenceDto(creditRequestDto, updatedAssistence);
    }

    /**
     * Cria uma nova solicitação de crédito
     */
    @Transactional
    public CreditRequestDto createCreditRequest(CreditRequestDto creditRequestDto) {
        validateCreditRequestData(creditRequestDto);

        // Buscar assistência
        Assistence assistance = assistenceRepository.findById(creditRequestDto.getAssistance().getId())
                .orElseThrow(() -> new MFBussinessRuleException("Assistência não encontrada"));

        // Buscar linha de crédito
        CreditLine creditLine = creditLineRepository.findById(creditRequestDto.getCreditLine().getId())
                .orElseThrow(() -> new MFBussinessRuleException("Linha de crédito não encontrada"));

        // Validar se já existe solicitação para esta assistência
        if (creditRequestRepository.existsByAssistanceId(assistance.getId())) {
            throw new MFBussinessRuleException("Já existe uma solicitação de crédito para esta assistência");
        }

        // Atualizar status da assistência para CONVERTED antes de criar o CreditRequest
        assistenceService.updateStatus(assistance.getId(), "CONVERTED");

        // Criar nova solicitação
        CreditRequest creditRequest = new CreditRequest();
        creditRequest.setAssistance(assistance);
        creditRequest.setCreditLine(creditLine);
        creditRequest.setAmount(creditRequestDto.getAmount());
        creditRequest.setGracePeriod(creditRequestDto.getGracePeriod());
        creditRequest.setMonths(creditRequestDto.getMonths());
        creditRequest.setStatus(CreditRequestStatusEnum.CREATED);
        creditRequest.setCreatedAt(LocalDateTime.now());
        creditRequest.setUpdatedAt(LocalDateTime.now());

        CreditRequest savedCreditRequest = creditRequestRepository.save(creditRequest);
        return new CreditRequestDto(savedCreditRequest);
    }

    /**
     * Atualiza uma solicitação de crédito existente
     */
    @Transactional
    public CreditRequestDto updateCreditRequest(Long id, CreditRequestDto creditRequestDto) {
        CreditRequest existingCreditRequest = creditRequestRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Não permitir alteração se o status for final
        if (CreditRequestStatusEnum.getFinalStatuses().contains(existingCreditRequest.getStatus())) {
            throw new MFBussinessRuleException("Não é possível alterar uma solicitação com status final");
        }

        validateCreditRequestData(creditRequestDto);

        // Atualizar campos permitidos
        existingCreditRequest.setAmount(creditRequestDto.getAmount());
        existingCreditRequest.setGracePeriod(creditRequestDto.getGracePeriod());
        existingCreditRequest.setMonths(creditRequestDto.getMonths());
        existingCreditRequest.setUpdatedAt(LocalDateTime.now());

        if (creditRequestDto.getStatus() != null) {
            existingCreditRequest.setStatus(creditRequestDto.getStatus());
        }

        CreditRequest updatedCreditRequest = creditRequestRepository.save(existingCreditRequest);
        return new CreditRequestDto(updatedCreditRequest);
    }

    /**
     * Atualiza apenas o status de uma solicitação de crédito
     * Agora calcula automaticamente o status baseado nos dados dos steps
     */
    @Transactional
    public CreditRequestDto updateStatus(Long id, CreditRequestStatusEnum status) {
        CreditRequest creditRequest = creditRequestRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Calcular o status baseado nos dados dos steps
        CreditRequestStatusEnum calculatedStatus = calculateStatusBasedOnApprovals(id);
        
        // Se foi passado um status específico, usar ele; senão usar o calculado
        CreditRequestStatusEnum finalStatus = (status != null) ? status : calculatedStatus;

        creditProcessCommentService.createAutomaticCommentNovo(id, creditRequest.getStatus(), finalStatus);
        
        creditRequest.setStatus(finalStatus);
        creditRequest.setUpdatedAt(LocalDateTime.now());

        CreditRequest updatedCreditRequest = creditRequestRepository.save(creditRequest);

   // Criar comentário automático quando há mudança de status
        

        return new CreditRequestDto(updatedCreditRequest);
    }

    /**
     * Sobrecarga do método updateStatus para calcular automaticamente o status
     */
    @Transactional
    public CreditRequestDto updateStatus(Long id) {
        return updateStatus(id, null);
    }

    /**
     * Calcula o status do CreditRequest baseado nos dados dos steps de aprovação
     */
    private CreditRequestStatusEnum calculateStatusBasedOnApprovals(Long creditRequestId) {
        try {
            // Buscar dados de aprovação de cada step


            Optional<ComplianceApprovalDto> complianceApprovalOpt = complianceApprovalService.findByCreditRequestId(creditRequestId);
            Optional<OperationalApprovalDto> operationalApprovalOpt = operationalApprovalService.findByCreditRequestId(creditRequestId);
            Optional<ClientApprovalDto> clientApprovalOpt = clientApprovalService.findByCreditRequestId(creditRequestId);

            // Verificar se algum step foi rejeitado
            boolean anyRejected = false;
            if (complianceApprovalOpt.isPresent() && "REJECTED".equals(complianceApprovalOpt.get().getApprovalStatus())) {
                anyRejected = true;
            }
            if (operationalApprovalOpt.isPresent() && "REJECTED".equals(operationalApprovalOpt.get().getApprovalStatus())) {
                anyRejected = true;
            }
            if (clientApprovalOpt.isPresent() && "REJECTED".equals(clientApprovalOpt.get().getApprovalStatus())) {
                anyRejected = true;
            }

            if (anyRejected) {
                return CreditRequestStatusEnum.REJECTED;
            }

            // Verificar se todos os steps foram aprovados
            boolean allApproved = true;
            if (complianceApprovalOpt.isEmpty() || !"APPROVED".equals(complianceApprovalOpt.get().getApprovalStatus())) {
                allApproved = false;
            }
            if (operationalApprovalOpt.isEmpty() || !"APPROVED".equals(operationalApprovalOpt.get().getApprovalStatus())) {
                allApproved = false;
            }
            if (clientApprovalOpt.isEmpty() || !"APPROVED".equals(clientApprovalOpt.get().getApprovalStatus())) {
                allApproved = false;
            }

            if (allApproved) {
                return CreditRequestStatusEnum.APPROVED;
            }


          
            // Se não foi rejeitado nem totalmente aprovado, está em progresso
            return CreditRequestStatusEnum.IN_PROGRESS;

        } catch (Exception e) {
            // Em caso de erro, retornar status padrão
            return CreditRequestStatusEnum.IN_PROGRESS;
        }
    }

    /**
     * Busca uma solicitação de crédito por ID
     */
    public CreditRequestDto findById(Long id) {
        Optional<CreditRequest> creditRequest = creditRequestRepository.findById(id);
        return creditRequest.map(CreditRequestDto::new).orElse(null);
    }

    /**
     * Lista todas as solicitações de crédito
     */
    public List<CreditRequestDto> findAll() {
        List<CreditRequest> creditRequests = creditRequestRepository.findAll();
        return CreditRequestDto.fromList(creditRequests);
    }

    /**
     * Lista todas as solicitações de crédito com paginação
     */
    public Page<CreditRequestDto> findAllPaginated(Pageable pageable) {
        Page<CreditRequest> creditRequests = creditRequestRepository.findAll(pageable);
        return creditRequests.map(CreditRequestDto::new);
    }

    /**
     * Busca solicitações de crédito por ID do cliente
     */
    public List<CreditRequestDto> findByClientId(Long clientId) {
        List<CreditRequest> creditRequests = creditRequestRepository.findByClientId(clientId);
        return CreditRequestDto.fromList(creditRequests);
    }

    /**
     * Busca solicitações de crédito por ID da assistência
     */
    public List<CreditRequestDto> findByAssistanceId(Long assistanceId) {
        List<CreditRequest> creditRequests = creditRequestRepository.findByAssistanceId(assistanceId);
        return CreditRequestDto.fromList(creditRequests);
    }

    /**
     * Busca solicitações de crédito por status
     */
    public List<CreditRequestDto> findByStatus(CreditRequestStatusEnum status) {
        List<CreditRequest> creditRequests = creditRequestRepository.findByStatus(status);
        return CreditRequestDto.fromList(creditRequests);
    }

    /**
     * Busca solicitações de crédito por status com paginação
     */
    public Page<CreditRequestDto> findByStatusPaginated(CreditRequestStatusEnum status, Pageable pageable) {
        Page<CreditRequest> creditRequests = creditRequestRepository.findByStatus(status, pageable);
        return creditRequests.map(CreditRequestDto::new);
    }

    /**
     * Busca solicitações de crédito por cliente e status
     */
    public List<CreditRequestDto> findByClientIdAndStatus(Long clientId, CreditRequestStatusEnum status) {
        List<CreditRequest> creditRequests = creditRequestRepository.findByClientIdAndStatus(clientId, status);
        return CreditRequestDto.fromList(creditRequests);
    }

    /**
     * Busca solicitações de crédito por assistência e status
     */
    public List<CreditRequestDto> findByAssistanceIdAndStatus(Long assistanceId, CreditRequestStatusEnum status) {
        List<CreditRequest> creditRequests = creditRequestRepository.findByAssistanceIdAndStatus(assistanceId, status);
        return CreditRequestDto.fromList(creditRequests);
    }

    /**
     * Conta solicitações de crédito por status
     */
    public Long countByStatus(CreditRequestStatusEnum status) {
        return creditRequestRepository.countByStatus(status);
    }

    /**
     * Verifica se existe solicitação de crédito para uma assistência
     */
    public boolean existsByAssistanceId(Long assistanceId) {
        return creditRequestRepository.existsByAssistanceId(assistanceId);
    }

    /**
     * Remove uma solicitação de crédito
     */
    @Transactional
    public void deleteCreditRequest(Long id) {
        CreditRequest creditRequest = creditRequestRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Não permitir exclusão se o status for final
        if (CreditRequestStatusEnum.getFinalStatuses().contains(creditRequest.getStatus())) {
            throw new MFBussinessRuleException("Não é possível excluir uma solicitação com status final");
        }

        creditRequestRepository.delete(creditRequest);
    }

    /**
     * Valida os dados da solicitação de crédito para criação
     */
    private void validateCreditRequestCreateData(CreditRequestCreateDto createDto) {
        if (createDto.getAmount() == null || createDto.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new MFBussinessRuleException("Valor deve ser maior que zero");
        }

        if (createDto.getMonths() == null || createDto.getMonths() <= 0) {
            throw new MFBussinessRuleException("Número de meses deve ser maior que zero");
        }

        if (createDto.getGracePeriod() != null && createDto.getGracePeriod() < 0) {
            throw new MFBussinessRuleException("Período de carência não pode ser negativo");
        }

        if (createDto.getAssistanceId() == null) {
            throw new MFBussinessRuleException("ID da assistência é obrigatório");
        }

        if (createDto.getCreditLineId() == null) {
            throw new MFBussinessRuleException("ID da linha de crédito é obrigatório");
        }
    }

    /**
     * Valida os dados da solicitação de crédito
     */
    private void validateCreditRequestData(CreditRequestDto creditRequestDto) {
        if (creditRequestDto.getAmount() == null || creditRequestDto.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new MFBussinessRuleException("Valor deve ser maior que zero");
        }

        if (creditRequestDto.getMonths() == null || creditRequestDto.getMonths() <= 0) {
            throw new MFBussinessRuleException("Número de meses deve ser maior que zero");
        }

        if (creditRequestDto.getGracePeriod() != null && creditRequestDto.getGracePeriod() < 0) {
            throw new MFBussinessRuleException("Período de carência não pode ser negativo");
        }

        if (creditRequestDto.getAssistance() == null || creditRequestDto.getAssistance().getId() == null) {
            throw new MFBussinessRuleException("Assistência é obrigatória");
        }

        if (creditRequestDto.getCreditLine() == null || creditRequestDto.getCreditLine().getId() == null) {
            throw new MFBussinessRuleException("Linha de crédito é obrigatória");
        }
    }
}
