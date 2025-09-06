package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.ComplianceApprovalDto;
import com.alex32ti.mfws.dto.OperationalApprovalDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.OperationalApproval;
import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.repository.OperationalApprovalRepository;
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
public class OperationalApprovalService {

    @Autowired
    private OperationalApprovalRepository operationalApprovalRepository;

    @Autowired
    private CreditRequestRepository creditRequestRepository;

    @Autowired
    private ApprovedInstallmentService approvedInstallmentService;

    /**
     * Cria uma nova aprovação operacional
     */
    @Transactional
    public OperationalApprovalDto createOperationalApproval(OperationalApprovalDto operationalApprovalDto) {
        // Validar se o CreditRequest existe
        CreditRequest creditRequest = creditRequestRepository.findById(operationalApprovalDto.getCreditRequestId())
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Verificar se já existe uma aprovação operacional para este CreditRequest
        if (operationalApprovalRepository.existsByCreditRequestId(operationalApprovalDto.getCreditRequestId())) {
            throw new MFBussinessRuleException("Já existe uma aprovação operacional para esta solicitação de crédito");
        }

        // Criar a entidade OperationalApproval
        OperationalApproval operationalApproval = new OperationalApproval();
        operationalApproval.setCreditRequest(creditRequest);
        operationalApproval.setApprovalStatus(
            OperationalApproval.ApprovalStatusEnum.valueOf(operationalApprovalDto.getApprovalStatus().toUpperCase())
        );
        
        // Dados financeiros
        operationalApproval.setLoanAmount(operationalApprovalDto.getLoanAmount());
        operationalApproval.setNumberOfInstallments(operationalApprovalDto.getNumberOfInstallments());
        operationalApproval.setMonthlyInstallment(operationalApprovalDto.getMonthlyInstallment());
        operationalApproval.setTotalInterest(operationalApprovalDto.getTotalInterest());
        operationalApproval.setTotalAmount(operationalApprovalDto.getTotalAmount());
        operationalApproval.setInterestRate(operationalApprovalDto.getInterestRate());
        
        // Checklist operacional
        operationalApproval.setCashFlowAnalysis(operationalApprovalDto.getCashFlowAnalysis());
        operationalApproval.setRepaymentCapacity(operationalApprovalDto.getRepaymentCapacity());
        operationalApproval.setCollateralValuation(operationalApprovalDto.getCollateralValuation());
        operationalApproval.setOperationalRisk(operationalApprovalDto.getOperationalRisk());
        operationalApproval.setLiquidityAnalysis(operationalApprovalDto.getLiquidityAnalysis());
        
        operationalApproval.setComments(operationalApprovalDto.getComments());

        // Definir timestamps baseados no status
        if (operationalApprovalDto.getApprovalStatus().equalsIgnoreCase("APPROVED")) {
            operationalApproval.setApprovedAt(LocalDateTime.now());
            operationalApproval.setApprovedBy(operationalApprovalDto.getApprovedBy());
        } else if (operationalApprovalDto.getApprovalStatus().equalsIgnoreCase("REJECTED")) {
            operationalApproval.setRejectedAt(LocalDateTime.now());
            operationalApproval.setRejectedBy(operationalApprovalDto.getRejectedBy());
        }

        // Salvar no banco
        OperationalApproval savedOperationalApproval = operationalApprovalRepository.save(operationalApproval);

        // Se a aprovação foi aprovada, gerar e salvar as parcelas aprovadas
        if (operationalApprovalDto.getApprovalStatus().equalsIgnoreCase("APPROVED")) {
            try {
                approvedInstallmentService.generateAndSaveApprovedInstallments(creditRequest.getId());
            } catch (Exception e) {
                // Log do erro mas não interrompe o processo principal
                System.err.println("Erro ao gerar parcelas aprovadas: " + e.getMessage());
            }
        }

        // Converter para DTO e retornar
        return convertToDto(savedOperationalApproval);
    }

    /**
     * Atualiza uma aprovação operacional existente
     */
    @Transactional
    public OperationalApprovalDto updateOperationalApproval(Long id, OperationalApprovalDto operationalApprovalDto) {
        // Buscar a aprovação operacional existente
        OperationalApproval existingOperationalApproval = operationalApprovalRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Aprovação operacional não encontrada"));

        // Atualizar os campos
        existingOperationalApproval.setApprovalStatus(
            OperationalApproval.ApprovalStatusEnum.valueOf(operationalApprovalDto.getApprovalStatus().toUpperCase())
        );
        
        // Dados financeiros
        existingOperationalApproval.setLoanAmount(operationalApprovalDto.getLoanAmount());
        existingOperationalApproval.setNumberOfInstallments(operationalApprovalDto.getNumberOfInstallments());
        existingOperationalApproval.setMonthlyInstallment(operationalApprovalDto.getMonthlyInstallment());
        existingOperationalApproval.setTotalInterest(operationalApprovalDto.getTotalInterest());
        existingOperationalApproval.setTotalAmount(operationalApprovalDto.getTotalAmount());
        existingOperationalApproval.setInterestRate(operationalApprovalDto.getInterestRate());
        
        // Checklist operacional
        existingOperationalApproval.setCashFlowAnalysis(operationalApprovalDto.getCashFlowAnalysis());
        existingOperationalApproval.setRepaymentCapacity(operationalApprovalDto.getRepaymentCapacity());
        existingOperationalApproval.setCollateralValuation(operationalApprovalDto.getCollateralValuation());
        existingOperationalApproval.setOperationalRisk(operationalApprovalDto.getOperationalRisk());
        existingOperationalApproval.setLiquidityAnalysis(operationalApprovalDto.getLiquidityAnalysis());
        
        existingOperationalApproval.setComments(operationalApprovalDto.getComments());

        // Atualizar timestamps baseados no status
        if (operationalApprovalDto.getApprovalStatus().equalsIgnoreCase("APPROVED")) {
            existingOperationalApproval.setApprovedAt(LocalDateTime.now());
            existingOperationalApproval.setApprovedBy(operationalApprovalDto.getApprovedBy());
        } else if (operationalApprovalDto.getApprovalStatus().equalsIgnoreCase("REJECTED")) {
            existingOperationalApproval.setRejectedAt(LocalDateTime.now());
            existingOperationalApproval.setRejectedBy(operationalApprovalDto.getRejectedBy());
        }

        // Salvar no banco
        OperationalApproval updatedOperationalApproval = operationalApprovalRepository.save(existingOperationalApproval);

        // Se a aprovação foi aprovada, gerar e salvar as parcelas aprovadas
        if (operationalApprovalDto.getApprovalStatus().equalsIgnoreCase("APPROVED")) {
            try {
                approvedInstallmentService.generateAndSaveApprovedInstallments(existingOperationalApproval.getCreditRequest().getId());
            } catch (Exception e) {
                // Log do erro mas não interrompe o processo principal
                System.err.println("Erro ao gerar parcelas aprovadas: " + e.getMessage());
            }
        }

        // Converter para DTO e retornar
        return convertToDto(updatedOperationalApproval);
    }

    /**
     * Busca aprovação operacional por ID
     */
    public OperationalApprovalDto findById(Long id) {
        OperationalApproval operationalApproval = operationalApprovalRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Aprovação operacional não encontrada"));
        
        return convertToDto(operationalApproval);
    }

    /**
     * Busca aprovação operacional por ID do CreditRequest
     */
    public Optional<OperationalApprovalDto> findByCreditRequestId(Long creditRequestId) {
        Optional<OperationalApproval> optionalOperationalApproval = operationalApprovalRepository.findByCreditRequestId(creditRequestId);
        if (optionalOperationalApproval.isPresent()) {
            return optionalOperationalApproval.map(OperationalApprovalDto::new);
        }
        return Optional.empty();
                
        //throw new MFBussinessRuleException("Aprovação operacional não encontrada para o CreditRequest informado");
    }

    /**
     * Verifica se existe aprovação operacional para o CreditRequest
     */
    public boolean existsByCreditRequestId(Long creditRequestId) {
        return operationalApprovalRepository.existsByCreditRequestId(creditRequestId);
    }

    /**
     * Remove aprovação operacional por ID
     */
    @Transactional
    public void deleteOperationalApproval(Long id) {
        if (!operationalApprovalRepository.existsById(id)) {
            throw new MFBussinessRuleException("Aprovação operacional não encontrada");
        }
        
        operationalApprovalRepository.deleteById(id);
    }

    /**
     * Lista todas as aprovações operacionais com paginação
     */
    public Page<OperationalApprovalDto> getAllOperationalApprovalsPaginated(Pageable pageable) {
        Page<OperationalApproval> operationalApprovalsPage = operationalApprovalRepository.findAll(pageable);
        return operationalApprovalsPage.map(this::convertToDto);
    }

    /**
     * Busca aprovações operacionais por status
     */
    public List<OperationalApprovalDto> getOperationalApprovalsByStatus(String status) {
        OperationalApproval.ApprovalStatusEnum statusEnum = OperationalApproval.ApprovalStatusEnum.valueOf(status.toUpperCase());
        List<OperationalApproval> operationalApprovals = operationalApprovalRepository.findByApprovalStatus(statusEnum);
        return operationalApprovals.stream().map(this::convertToDto).toList();
    }

    /**
     * Busca aprovações operacionais pendentes
     */
    public List<OperationalApprovalDto> getPendingOperationalApprovals() {
        List<OperationalApproval> pendingOperationalApprovals = operationalApprovalRepository.findPendingOperationalApprovals();
        return pendingOperationalApprovals.stream().map(this::convertToDto).toList();
    }

    /**
     * Converte entidade para DTO
     */
    private OperationalApprovalDto convertToDto(OperationalApproval operationalApproval) {
        OperationalApprovalDto dto = new OperationalApprovalDto();
        dto.setId(operationalApproval.getId());
        dto.setCreditRequestId(operationalApproval.getCreditRequest().getId());
        dto.setApprovalStatus(operationalApproval.getApprovalStatus().getValue());
        
        // Dados financeiros
        dto.setLoanAmount(operationalApproval.getLoanAmount());
        dto.setNumberOfInstallments(operationalApproval.getNumberOfInstallments());
        dto.setMonthlyInstallment(operationalApproval.getMonthlyInstallment());
        dto.setTotalInterest(operationalApproval.getTotalInterest());
        dto.setTotalAmount(operationalApproval.getTotalAmount());
        dto.setInterestRate(operationalApproval.getInterestRate());
        
        // Checklist operacional
        dto.setCashFlowAnalysis(operationalApproval.getCashFlowAnalysis());
        dto.setRepaymentCapacity(operationalApproval.getRepaymentCapacity());
        dto.setCollateralValuation(operationalApproval.getCollateralValuation());
        dto.setOperationalRisk(operationalApproval.getOperationalRisk());
        dto.setLiquidityAnalysis(operationalApproval.getLiquidityAnalysis());
        
        dto.setComments(operationalApproval.getComments());
        dto.setApprovedBy(operationalApproval.getApprovedBy());
        dto.setRejectedBy(operationalApproval.getRejectedBy());
        dto.setApprovedAt(operationalApproval.getApprovedAt());
        dto.setRejectedAt(operationalApproval.getRejectedAt());
        dto.setCreatedAt(operationalApproval.getCreatedAt());
        dto.setUpdatedAt(operationalApproval.getUpdatedAt());
        
        return dto;
    }
}
