package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.ClientApprovalDto;
import com.alex32ti.mfws.dto.OperationalApprovalDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.ClientApproval;
import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.repository.ClientApprovalRepository;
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
public class ClientApprovalService {

    @Autowired
    private ClientApprovalRepository clientApprovalRepository;

    @Autowired
    private CreditRequestRepository creditRequestRepository;

    /**
     * Cria uma nova aprovação do cliente
     */
    @Transactional
    public ClientApprovalDto createClientApproval(ClientApprovalDto clientApprovalDto) {
        // Validar se o CreditRequest existe
        CreditRequest creditRequest = creditRequestRepository.findById(clientApprovalDto.getCreditRequestId())
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Verificar se já existe uma aprovação do cliente para este CreditRequest
        if (clientApprovalRepository.existsByCreditRequestId(clientApprovalDto.getCreditRequestId())) {
            throw new MFBussinessRuleException("Já existe uma aprovação do cliente para esta solicitação de crédito");
        }

        // Criar a entidade ClientApproval
        ClientApproval clientApproval = new ClientApproval();
        clientApproval.setCreditRequest(creditRequest);
        clientApproval.setApprovalStatus(
            ClientApproval.ApprovalStatusEnum.valueOf(clientApprovalDto.getApprovalStatus().toUpperCase())
        );
        
        // Checklist de concordância do cliente
        clientApproval.setTermsConditions(clientApprovalDto.getTermsConditions());
        clientApproval.setInterestRates(clientApprovalDto.getInterestRates());
        clientApproval.setPaymentSchedule(clientApprovalDto.getPaymentSchedule());
        clientApproval.setPenaltiesFees(clientApprovalDto.getPenaltiesFees());
        clientApproval.setRightWithdrawal(clientApprovalDto.getRightWithdrawal());
        clientApproval.setPrivacyPolicy(clientApprovalDto.getPrivacyPolicy());
        clientApproval.setInsuranceOptional(clientApprovalDto.getInsuranceOptional());
        
        clientApproval.setComments(clientApprovalDto.getComments());

        // Definir timestamps baseados no status
        if (clientApprovalDto.getApprovalStatus().equalsIgnoreCase("APPROVED")) {
            clientApproval.setClientApprovedAt(LocalDateTime.now());
            clientApproval.setClientApprovedBy(clientApprovalDto.getClientApprovedBy());
        } else if (clientApprovalDto.getApprovalStatus().equalsIgnoreCase("REJECTED")) {
            clientApproval.setClientRejectedAt(LocalDateTime.now());
            clientApproval.setClientRejectedBy(clientApprovalDto.getClientRejectedBy());
        }

        // Salvar no banco
        ClientApproval savedClientApproval = clientApprovalRepository.save(clientApproval);

        // Converter para DTO e retornar
        return convertToDto(savedClientApproval);
    }

    /**
     * Atualiza uma aprovação do cliente existente
     */
    @Transactional
    public ClientApprovalDto updateClientApproval(Long id, ClientApprovalDto clientApprovalDto) {
        // Buscar a aprovação do cliente existente
        ClientApproval existingClientApproval = clientApprovalRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Aprovação do cliente não encontrada"));

        // Atualizar os campos
        existingClientApproval.setApprovalStatus(
            ClientApproval.ApprovalStatusEnum.valueOf(clientApprovalDto.getApprovalStatus().toUpperCase())
        );
        
        // Checklist de concordância do cliente
        existingClientApproval.setTermsConditions(clientApprovalDto.getTermsConditions());
        existingClientApproval.setInterestRates(clientApprovalDto.getInterestRates());
        existingClientApproval.setPaymentSchedule(clientApprovalDto.getPaymentSchedule());
        existingClientApproval.setPenaltiesFees(clientApprovalDto.getPenaltiesFees());
        existingClientApproval.setRightWithdrawal(clientApprovalDto.getRightWithdrawal());
        existingClientApproval.setPrivacyPolicy(clientApprovalDto.getPrivacyPolicy());
        existingClientApproval.setInsuranceOptional(clientApprovalDto.getInsuranceOptional());
        
        existingClientApproval.setComments(clientApprovalDto.getComments());

        // Atualizar timestamps baseados no status
        if (clientApprovalDto.getApprovalStatus().equalsIgnoreCase("APPROVED")) {
            existingClientApproval.setClientApprovedAt(LocalDateTime.now());
            existingClientApproval.setClientApprovedBy(clientApprovalDto.getClientApprovedBy());
        } else if (clientApprovalDto.getApprovalStatus().equalsIgnoreCase("REJECTED")) {
            existingClientApproval.setClientRejectedAt(LocalDateTime.now());
            existingClientApproval.setClientRejectedBy(clientApprovalDto.getClientRejectedBy());
        }

        // Salvar no banco
        ClientApproval updatedClientApproval = clientApprovalRepository.save(existingClientApproval);

        // Converter para DTO e retornar
        return convertToDto(updatedClientApproval);
    }

    /**
     * Busca aprovação do cliente por ID
     */
    public ClientApprovalDto findById(Long id) {
        ClientApproval clientApproval = clientApprovalRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Aprovação do cliente não encontrada"));
        
        return convertToDto(clientApproval);
    }

    /**
     * Busca aprovação do cliente por ID do CreditRequest
     */
    public Optional<ClientApprovalDto> findByCreditRequestId(Long creditRequestId) {
        Optional<ClientApproval> optionalClientApproval = clientApprovalRepository.findByCreditRequestId(creditRequestId);

         if (optionalClientApproval.isPresent()) {
            return optionalClientApproval.map(ClientApprovalDto::new);
        }
        return Optional.empty();
         
        
        //throw new MFBussinessRuleException("Aprovação do cliente não encontrada para o CreditRequest informado");
    }

    /**
     * Verifica se existe aprovação do cliente para o CreditRequest
     */
    public boolean existsByCreditRequestId(Long creditRequestId) {
        return clientApprovalRepository.existsByCreditRequestId(creditRequestId);
    }

    /**
     * Remove aprovação do cliente por ID
     */
    @Transactional
    public void deleteClientApproval(Long id) {
        if (!clientApprovalRepository.existsById(id)) {
            throw new MFBussinessRuleException("Aprovação do cliente não encontrada");
        }
        
        clientApprovalRepository.deleteById(id);
    }

    /**
     * Lista todas as aprovações do cliente com paginação
     */
    public Page<ClientApprovalDto> getAllClientApprovalsPaginated(Pageable pageable) {
        Page<ClientApproval> clientApprovalsPage = clientApprovalRepository.findAll(pageable);
        return clientApprovalsPage.map(this::convertToDto);
    }

    /**
     * Busca aprovações do cliente por status
     */
    public List<ClientApprovalDto> getClientApprovalsByStatus(String status) {
        ClientApproval.ApprovalStatusEnum statusEnum = ClientApproval.ApprovalStatusEnum.valueOf(status.toUpperCase());
        List<ClientApproval> clientApprovals = clientApprovalRepository.findByApprovalStatus(statusEnum);
        return clientApprovals.stream().map(this::convertToDto).toList();
    }

    /**
     * Busca aprovações do cliente pendentes
     */
    public List<ClientApprovalDto> getPendingClientApprovals() {
        List<ClientApproval> pendingClientApprovals = clientApprovalRepository.findPendingClientApprovals();
        return pendingClientApprovals.stream().map(this::convertToDto).toList();
    }

    /**
     * Converte entidade para DTO
     */
    private ClientApprovalDto convertToDto(ClientApproval clientApproval) {
        ClientApprovalDto dto = new ClientApprovalDto();
        dto.setId(clientApproval.getId());
        dto.setCreditRequestId(clientApproval.getCreditRequest().getId());
        dto.setApprovalStatus(clientApproval.getApprovalStatus().getValue());
        
        // Checklist de concordância do cliente
        dto.setTermsConditions(clientApproval.getTermsConditions());
        dto.setInterestRates(clientApproval.getInterestRates());
        dto.setPaymentSchedule(clientApproval.getPaymentSchedule());
        dto.setPenaltiesFees(clientApproval.getPenaltiesFees());
        dto.setRightWithdrawal(clientApproval.getRightWithdrawal());
        dto.setPrivacyPolicy(clientApproval.getPrivacyPolicy());
        dto.setInsuranceOptional(clientApproval.getInsuranceOptional());
        
        dto.setComments(clientApproval.getComments());
        dto.setClientApprovedBy(clientApproval.getClientApprovedBy());
        dto.setClientRejectedBy(clientApproval.getClientRejectedBy());
        dto.setClientApprovedAt(clientApproval.getClientApprovedAt());
        dto.setClientRejectedAt(clientApproval.getClientRejectedAt());
        dto.setCreatedAt(clientApproval.getCreatedAt());
        dto.setUpdatedAt(clientApproval.getUpdatedAt());
        
        return dto;
    }
}
