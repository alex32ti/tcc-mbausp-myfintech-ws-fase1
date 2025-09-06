package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.CreditProcessCommentDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.CreditProcessComment;
import com.alex32ti.mfws.model.CreditRequest;
import com.alex32ti.mfws.model.CreditRequestStatusEnum;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import com.alex32ti.mfws.repository.CreditProcessCommentRepository;
import com.alex32ti.mfws.repository.CreditRequestRepository;
import com.alex32ti.mfws.repository.AssistenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CreditProcessCommentService {

    @Autowired
    private CreditProcessCommentRepository assistenceCommentRepository;

    @Autowired
    private AssistenceRepository assistenceRepository;

    @Autowired
    private CreditRequestRepository creditRequestRepository;

    public CreditProcessCommentDto createComment(Long assistenceId, String comment, 
                                            AssistenceStatusEnum previousStatus, 
                                            AssistenceStatusEnum actualStatus) {
        Optional<Assistence> assistenceOpt = assistenceRepository.findById(assistenceId);
        if (assistenceOpt.isEmpty()) {
            throw new MFBussinessRuleException("Atendimento não encontrado com ID: " + assistenceId);
        }

        Assistence assistence = assistenceOpt.get();
        CreditProcessComment assistenceComment = new CreditProcessComment(
                null, 
                assistence, 
                comment, 
                previousStatus.toString(), 
                actualStatus.toString(), 
                LocalDateTime.now()
        );

        CreditProcessComment savedComment = assistenceCommentRepository.save(assistenceComment);
        return new CreditProcessCommentDto(savedComment);
    }
    public CreditProcessCommentDto createComment(Long creditRequestId, String comment, 
                                            CreditRequestStatusEnum previousStatus, 
                                            CreditRequestStatusEnum actualStatus) {
        Optional<CreditRequest> creditRequestOpt = creditRequestRepository.findById(creditRequestId);
        if (creditRequestOpt.isEmpty()) {
            throw new MFBussinessRuleException("Solicitação de crédito não encontrada com ID: " + creditRequestId);
        }

        CreditRequest creditRequest = creditRequestOpt.get();
        CreditProcessComment creditProcessComment = new CreditProcessComment(
                null,
                creditRequest,
                comment,
                previousStatus.toString(),
                actualStatus.toString(),
                LocalDateTime.now()
        );

        CreditProcessComment savedComment = assistenceCommentRepository.save(creditProcessComment);
        return new CreditProcessCommentDto(savedComment);
    }
      

    public List<CreditProcessCommentDto> getCommentsByAssistenceId(Long assistenceId) {
        List<CreditProcessComment> comments = assistenceCommentRepository.findByAssistenceIdOrderByCreatedAtDesc(assistenceId);
        return CreditProcessCommentDto.fromList(comments);
    }

    public List<CreditProcessCommentDto> getCommentsByAssistenceIdAsc(Long assistenceId) {
        List<CreditProcessComment> comments = assistenceCommentRepository.findByAssistenceIdOrderByCreatedAtAsc(assistenceId);
        return CreditProcessCommentDto.fromList(comments);
    }

    public CreditProcessCommentDto getCommentById(Long id) {
        Optional<CreditProcessComment> comment = assistenceCommentRepository.findById(id);
        return comment.map(CreditProcessCommentDto::new).orElse(null);
    }

    public long getCommentsCountByAssistenceId(Long assistenceId) {
        return assistenceCommentRepository.countByAssistenceId(assistenceId);
    }

    public List<CreditProcessCommentDto> getCommentsByCreditRequestId(Long creditRequestId) {
        List<CreditProcessComment> comments = assistenceCommentRepository.findByCreditRequestIdOrderByCreatedAtDesc(creditRequestId);
        return CreditProcessCommentDto.fromList(comments);
    }

    public List<CreditProcessCommentDto> getCommentsByCreditRequestIdAsc(Long creditRequestId) {
        List<CreditProcessComment> comments = assistenceCommentRepository.findByCreditRequestIdOrderByCreatedAtAsc(creditRequestId);
        return CreditProcessCommentDto.fromList(comments);
    }

    public long getCommentsCountByCreditRequestId(Long creditRequestId) {
        return assistenceCommentRepository.countByCreditRequestId(creditRequestId);
    }

    public void deleteComment(Long id) {
        if (!assistenceCommentRepository.existsById(id)) {
            throw new MFBussinessRuleException("Comentário não encontrado com ID: " + id);
        }
        assistenceCommentRepository.deleteById(id);
    }

    public void createAutomaticComment(Long assistenceId, AssistenceStatusEnum previousStatus, AssistenceStatusEnum newStatus) {
        // Só cria comentário automático se houve mudança de status
        if (previousStatus != newStatus) {
            String automaticComment = String.format("Status alterado de %s para %s", 
                getStatusDescription(previousStatus), 
                getStatusDescription(newStatus));
            
            createComment(assistenceId, automaticComment, previousStatus, newStatus);
        }
    }

    public void createAutomaticCommentNovo(Long creditRequestId, CreditRequestStatusEnum previousStatus, CreditRequestStatusEnum newStatus) {
        // Só cria comentário automático se houve mudança de status
        if (previousStatus != newStatus) {
            String automaticComment = String.format("Status alterado de %s para %s", 
                getStatusDescription(previousStatus), 
                getStatusDescription(newStatus));
            
            createComment(creditRequestId, automaticComment, previousStatus, newStatus);
        }
    }

    private String getStatusDescription(AssistenceStatusEnum status) {
        if (status == null) return "N/A";
        
        switch (status) {
            case CREATED: return "Criado";
            case IN_PROGRESS: return "Em Andamento";
            case PENDING: return "Pendente";
            case APPROVED: return "Aprovado";
            case CONVERTED: return "Convertido";
            case REJECTED: return "Rejeitado";
            case NOT_INTERESTED: return "Não Interessado";
            case CANCELED: return "Cancelado";
            default: return status.name();
        }
    }

    private String getStatusDescription(CreditRequestStatusEnum status) {
        if (status == null) return "N/A";
        
        switch (status) {
            case CREATED: return "Criado";
            case IN_PROGRESS: return "Em Andamento";
            case PENDING: return "Pendente";
            case APPROVED: return "Aprovado";
            
            case REJECTED: return "Rejeitado";
            
            default: return status.name();
        }
    }


}
