package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.AssistenceDto;
import com.alex32ti.mfws.dto.AtendimentoMunicipioDto;
import com.alex32ti.mfws.model.AssistenceStatusEnum;
import com.alex32ti.mfws.service.AssistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/assistance")
public class AssistenceController {

    @Autowired
    private AssistenceService assistenceService;

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<AssistenceDto>> getAssistencesByClient(@PathVariable Long clientId) {
        List<AssistenceDto> assistenceDtos = assistenceService.findByClientId(clientId);
        return ResponseEntity.ok(assistenceDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssistenceDto> getAssistenceById(@PathVariable Long id) {
        AssistenceDto assistenceDto = assistenceService.findById(id);
        if (assistenceDto != null) {
            return ResponseEntity.ok(assistenceDto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<AssistenceDto>> getAllAssistences() {
        List<AssistenceDto> assistenceDtos = assistenceService.findAll();
        return ResponseEntity.ok(assistenceDtos);
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<AssistenceDto>> getAllAssistencesPaginated(
            Pageable pageable,
            @RequestParam(required = false) Long creditLineId,
            @RequestParam(required = false) String clientName,
            @RequestParam(required = false) String documentNumber,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @RequestParam(required = false) BigDecimal minAmount,
            @RequestParam(required = false) BigDecimal maxAmount) {
        
        // Converter string status para enum se fornecido
        AssistenceStatusEnum statusEnum = null;
        if (status != null && !status.trim().isEmpty()) {
            try {
                statusEnum = AssistenceStatusEnum.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                // Status inválido - ignorar ou retornar erro
                statusEnum = null;
            }
        }
        
        Page<AssistenceDto> assistenceDtos = assistenceService.findAllPaginatedWithFilters(
                pageable, creditLineId, clientName, documentNumber, statusEnum, 
                startDate, endDate, minAmount, maxAmount);
        return ResponseEntity.ok(assistenceDtos);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<AssistenceDto> updateAssistenceStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        AssistenceDto updatedAssistenceDto = assistenceService.updateStatus(id, status);
        if (updatedAssistenceDto != null) {
            return ResponseEntity.ok(updatedAssistenceDto);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/status-with-comment")
    public ResponseEntity<AssistenceDto> updateAssistenceStatusWithComment(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam String comment) {
        AssistenceDto updatedAssistenceDto = assistenceService.updateStatusWithComment(id, status, comment);
        if (updatedAssistenceDto != null) {
            return ResponseEntity.ok(updatedAssistenceDto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/relatorio/municipios")
    public ResponseEntity<List<AtendimentoMunicipioDto>> getAssistencesByMunicipio(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        List<AtendimentoMunicipioDto> resultado = assistenceService.getAssistencesByMunicipioInPeriod(startDate, endDate);
        return ResponseEntity.ok(resultado);
    }
}
