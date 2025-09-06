package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.SimulationRequestDto;
import com.alex32ti.mfws.infra.exception.MFBussinessRuleException;
import com.alex32ti.mfws.model.Assistence;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.CreditLine;
import com.alex32ti.mfws.repository.AssistenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssistenceFactory {

    @Autowired
    private AssistenceRepository assistenceRepository;

    public static final Integer MAX_ASSISTENCE_ANSWER_DAYS = 7;

    public Assistence createAssistence(SimulationRequestDto s, Client client, CreditLine creditLine) {
        Assistence assistence = this.createRules(s, client, creditLine);
        Assistence assistenceSaved = assistenceRepository.save(assistence);
        return assistenceSaved;
    }

    public Assistence createRules(SimulationRequestDto s, Client client, CreditLine creditLine) {
        Assistence assistence = new Assistence(s, client, creditLine);
        List<Assistence> aList = assistenceRepository.findByCreditLineIdAndClientId(
                assistence.getCreditLine().getId(),
                assistence.getClient().getId()
        );
        ruleDeadlineAnswer(aList);
        ruleAssistenceInProgress(aList);

        return assistence;

    }

    private void ruleAssistenceInProgress(List<Assistence> aList) {
        List<AssistenceStatusEnum> inProgressStatuses = AssistenceStatusEnum.getInProgressStatuses();

        boolean hasInProgress = aList.stream()
                .anyMatch(a -> inProgressStatuses.contains(a.getStatus()));

        if (hasInProgress) {
            throw new MFBussinessRuleException("Já existe um atendimento em andamento para este cliente e linha de crédito.");
        }
    }

    private void ruleDeadlineAnswer(List<Assistence> aList) {
        aList.stream().filter(a -> a.getStatus().equals(AssistenceStatusEnum.CREATED) &&
                        a.getUpdatedAt().plusDays(AssistenceFactory.MAX_ASSISTENCE_ANSWER_DAYS).isAfter(LocalDateTime.now())).findFirst()
                .ifPresent(a -> {
                    throw new MFBussinessRuleException("Já existe um atendimento dentro do prazo para este cliente e linha de crédito. A Badespi entrará em contato.");
                });
    }


}
