package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.InstallmentDto;
import com.alex32ti.mfws.model.ApprovedInstallment;
import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.repository.ApprovedInstallmentRepository;
import com.alex32ti.mfws.repository.CreditRequestRepository;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApprovedInstallmentService {

    @Autowired
    private ApprovedInstallmentRepository approvedInstallmentRepository;

    @Autowired
    private CreditRequestRepository creditRequestRepository;

    @Autowired
    private InstalmentService instalmentService;

    /**
     * Gera e salva as parcelas aprovadas para um CreditRequest
     */
    @Transactional
    public List<ApprovedInstallment> generateAndSaveApprovedInstallments(Long creditRequestId) {
        // Buscar o CreditRequest
        CreditRequest creditRequest = creditRequestRepository.findById(creditRequestId)
                .orElseThrow(() -> new MFBussinessRuleException("Solicitação de crédito não encontrada"));

        // Verificar se já existem parcelas aprovadas - se sim, remover
        if (approvedInstallmentRepository.existsByCreditRequestId(creditRequestId)) {
            approvedInstallmentRepository.deleteByCreditRequestId(creditRequestId);
        }

        // Calcular as parcelas usando o InstalmentService
        List<InstallmentDto> calculatedInstallments = instalmentService.calcularParcelas(
                creditRequest.getAmount(),
                creditRequest.getCreditLine().getInterestRate().divide(BigDecimal.valueOf(100)), // Converter % para decimal
                creditRequest.getGracePeriod() != null ? creditRequest.getGracePeriod() : 0,
                creditRequest.getMonths(),
                LocalDate.now(), // Data de liberação
                LocalDate.now().plusMonths(creditRequest.getGracePeriod() != null ? creditRequest.getGracePeriod() + 1 : 1) // Vencimento inicial
        );

        // Converter InstallmentDto para ApprovedInstallment e salvar
        List<ApprovedInstallment> approvedInstallments = calculatedInstallments.stream()
                .map(dto -> new ApprovedInstallment(
                        creditRequest,
                        dto.getNumber(),
                        dto.getOrder(),
                        dto.getDueDate(),
                        dto.getAmount(),
                        dto.getPrincipal(),
                        dto.getInterest(),
                        dto.getOutstandingBalance()
                ))
                .collect(Collectors.toList());

        // Salvar todas as parcelas
        return approvedInstallmentRepository.saveAll(approvedInstallments);
    }

    /**
     * Busca as parcelas aprovadas de um CreditRequest
     */
    public List<ApprovedInstallment> getApprovedInstallmentsByCreditRequestId(Long creditRequestId) {
        return approvedInstallmentRepository.findByCreditRequestIdOrderByInstallmentNumber(creditRequestId);
    }

    /**
     * Verifica se existem parcelas aprovadas para um CreditRequest
     */
    public boolean hasApprovedInstallments(Long creditRequestId) {
        return approvedInstallmentRepository.existsByCreditRequestId(creditRequestId);
    }

    /**
     * Remove todas as parcelas aprovadas de um CreditRequest
     */
    @Transactional
    public void deleteApprovedInstallments(Long creditRequestId) {
        approvedInstallmentRepository.deleteByCreditRequestId(creditRequestId);
    }

    /**
     * Converte ApprovedInstallment para InstallmentDto
     */
    private InstallmentDto convertToDto(ApprovedInstallment approvedInstallment) {
        return new InstallmentDto(
                approvedInstallment.getInstallmentNumber(),
                approvedInstallment.getInstallmentOrder(),
                approvedInstallment.getDueDate(),
                approvedInstallment.getAmount(),
                approvedInstallment.getPrincipal(),
                approvedInstallment.getInterest(),
                approvedInstallment.getOutstandingBalance()
        );
    }

    /**
     * Converte lista de ApprovedInstallment para lista de InstallmentDto
     */
    public List<InstallmentDto> convertToDtoList(List<ApprovedInstallment> approvedInstallments) {
        return approvedInstallments.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}
