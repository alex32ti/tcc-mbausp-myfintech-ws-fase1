package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.ComplianceApprovalDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.ComplianceApproval;
import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.repository.ComplianceApprovalRepository;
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
public class ComplianceApprovalService {

    @Autowired
    private ComplianceApprovalRepository complianceApprovalRepository;

    @Autowired
    private CreditRequestRepository creditRequestRepository;

    /**
     * Cria uma nova aprovação de compliance
     */
    @Transactional
    public ComplianceApprovalDto createComplianceApproval(ComplianceApprovalDto complianceApprovalDto) {
        // Validar se o CreditRequest existe
        CreditRequest creditRequest = creditRequestRepository.findById(complianceApprovalDto.getCreditRequestId())
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Verificar se já existe uma aprovação de compliance para este CreditRequest
        if (complianceApprovalRepository.existsByCreditRequestId(complianceApprovalDto.getCreditRequestId())) {
            throw new MFBussinessRuleException("Já existe uma aprovação de compliance para esta solicitação de crédito");
        }

        // Criar a entidade ComplianceApproval
        ComplianceApproval complianceApproval = new ComplianceApproval();
        complianceApproval.setCreditRequest(creditRequest);
        complianceApproval.setApprovalStatus(
            ComplianceApproval.ApprovalStatusEnum.valueOf(complianceApprovalDto.getApprovalStatus().toUpperCase())
        );
        complianceApproval.setDocumentVerification(complianceApprovalDto.getDocumentVerification());
        complianceApproval.setCreditHistory(complianceApprovalDto.getCreditHistory());
        complianceApproval.setIncomeVerification(complianceApprovalDto.getIncomeVerification());
        complianceApproval.setFraudCheck(complianceApprovalDto.getFraudCheck());
        complianceApproval.setRegulatoryCompliance(complianceApprovalDto.getRegulatoryCompliance());
        complianceApproval.setRiskAssessment(complianceApprovalDto.getRiskAssessment());
        complianceApproval.setComments(complianceApprovalDto.getComments());
        complianceApproval.setApprovedBy(complianceApprovalDto.getApprovedBy());
        complianceApproval.setRejectedBy(complianceApprovalDto.getRejectedBy());

        // Definir timestamps baseado no status
        if ("APPROVED".equals(complianceApprovalDto.getApprovalStatus().toUpperCase())) {
            complianceApproval.setApprovedAt(LocalDateTime.now());
        } else if ("REJECTED".equals(complianceApprovalDto.getApprovalStatus().toUpperCase())) {
            complianceApproval.setRejectedAt(LocalDateTime.now());
        }

        // Validar dados obrigatórios
        if (!complianceApproval.isValid()) {
            throw new MFBussinessRuleException("Dados obrigatórios não preenchidos");
        }

        ComplianceApproval savedComplianceApproval = complianceApprovalRepository.save(complianceApproval);
        return new ComplianceApprovalDto(savedComplianceApproval);
    }

    /**
     * Atualiza uma aprovação de compliance existente
     */
    @Transactional
    public ComplianceApprovalDto updateComplianceApproval(Long id, ComplianceApprovalDto complianceApprovalDto) {
        ComplianceApproval existingComplianceApproval = complianceApprovalRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Aprovação de compliance não encontrada"));

        // Atualizar campos
        existingComplianceApproval.setApprovalStatus(
            ComplianceApproval.ApprovalStatusEnum.valueOf(complianceApprovalDto.getApprovalStatus().toUpperCase())
        );
        existingComplianceApproval.setDocumentVerification(complianceApprovalDto.getDocumentVerification());
        existingComplianceApproval.setCreditHistory(complianceApprovalDto.getCreditHistory());
        existingComplianceApproval.setIncomeVerification(complianceApprovalDto.getIncomeVerification());
        existingComplianceApproval.setFraudCheck(complianceApprovalDto.getFraudCheck());
        existingComplianceApproval.setRegulatoryCompliance(complianceApprovalDto.getRegulatoryCompliance());
        existingComplianceApproval.setRiskAssessment(complianceApprovalDto.getRiskAssessment());
        existingComplianceApproval.setComments(complianceApprovalDto.getComments());
        existingComplianceApproval.setApprovedBy(complianceApprovalDto.getApprovedBy());
        existingComplianceApproval.setRejectedBy(complianceApprovalDto.getRejectedBy());

        // Atualizar timestamps baseado no status
        if ("APPROVED".equals(complianceApprovalDto.getApprovalStatus().toUpperCase())) {
            existingComplianceApproval.setApprovedAt(LocalDateTime.now());
            existingComplianceApproval.setRejectedAt(null);
        } else if ("REJECTED".equals(complianceApprovalDto.getApprovalStatus().toUpperCase())) {
            existingComplianceApproval.setRejectedAt(LocalDateTime.now());
            existingComplianceApproval.setApprovedAt(null);
        }

        existingComplianceApproval.setUpdatedAt();

        // Validar dados obrigatórios
        if (!existingComplianceApproval.isValid()) {
            throw new MFBussinessRuleException("Dados obrigatórios não preenchidos");
        }

        ComplianceApproval savedComplianceApproval = complianceApprovalRepository.save(existingComplianceApproval);
        return new ComplianceApprovalDto(savedComplianceApproval);
    }

    /**
     * Busca uma aprovação de compliance por ID
     */
    public ComplianceApprovalDto findById(Long id) {
        ComplianceApproval complianceApproval = complianceApprovalRepository.findById(id)
                .orElseThrow(() -> new MFBussinessRuleException("Aprovação de compliance não encontrada"));
        return new ComplianceApprovalDto(complianceApproval);
    }

    /**
     * Busca aprovação de compliance por ID do CreditRequest
     */
    public Optional<ComplianceApprovalDto> findByCreditRequestId(Long creditRequestId) {
        Optional<ComplianceApproval> complianceApproval = complianceApprovalRepository.findByCreditRequestId(creditRequestId);
        if(complianceApproval.isPresent()) {
            return complianceApproval.map(ComplianceApprovalDto::new);
        }
        return Optional.empty();
    }

    /**
     * Lista todas as aprovações de compliance
     */
    public List<ComplianceApprovalDto> findAll() {
        List<ComplianceApproval> complianceApprovals = complianceApprovalRepository.findAll();
        return ComplianceApprovalDto.fromList(complianceApprovals);
    }

    /**
     * Lista todas as aprovações de compliance paginadas
     */
    public Page<ComplianceApprovalDto> findAllPaginated(Pageable pageable) {
        Page<ComplianceApproval> complianceApprovals = complianceApprovalRepository.findAll(pageable);
        return complianceApprovals.map(ComplianceApprovalDto::new);
    }

    /**
     * Busca aprovações por status
     */
    public List<ComplianceApprovalDto> findByStatus(String status) {
        ComplianceApproval.ApprovalStatusEnum statusEnum = ComplianceApproval.ApprovalStatusEnum.valueOf(status.toUpperCase());
        List<ComplianceApproval> complianceApprovals = complianceApprovalRepository.findByApprovalStatus(statusEnum);
        return ComplianceApprovalDto.fromList(complianceApprovals);
    }

    /**
     * Busca aprovações pendentes
     */
    public List<ComplianceApprovalDto> findPendingApprovals() {
        List<ComplianceApproval> complianceApprovals = complianceApprovalRepository.findPendingApprovals();
        return ComplianceApprovalDto.fromList(complianceApprovals);
    }

    /**
     * Verifica se existe aprovação de compliance para um CreditRequest
     */
    public boolean existsByCreditRequestId(Long creditRequestId) {
        return complianceApprovalRepository.existsByCreditRequestId(creditRequestId);
    }

    /**
     * Obtém estatísticas das aprovações por status
     */
    public List<Object[]> getComplianceApprovalStatisticsByStatus() {
        return complianceApprovalRepository.countByApprovalStatus();
    }

    /**
     * Deleta uma aprovação de compliance
     */
    @Transactional
    public void deleteComplianceApproval(Long id) {
        if (!complianceApprovalRepository.existsById(id)) {
            throw new MFBussinessRuleException("Aprovação de compliance não encontrada");
        }
        complianceApprovalRepository.deleteById(id);
    }
}
