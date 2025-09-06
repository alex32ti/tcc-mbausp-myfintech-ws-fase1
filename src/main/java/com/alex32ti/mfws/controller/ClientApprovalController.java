package com.alex32ti.mfws.controller;

import com.alex32ti.mfws.dto.ClientApprovalDto;
import com.alex32ti.mfws.service.ClientApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/client-approval")
public class ClientApprovalController {

    @Autowired
    private ClientApprovalService clientApprovalService;

    /**
     * Cria uma nova aprovação do cliente
     */
    @PostMapping
    public ResponseEntity<ClientApprovalDto> createClientApproval(@RequestBody ClientApprovalDto clientApprovalDto) {
        ClientApprovalDto createdClientApproval = clientApprovalService.createClientApproval(clientApprovalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdClientApproval);
    }

    /**
     * Atualiza uma aprovação do cliente existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClientApprovalDto> updateClientApproval(@PathVariable Long id, @RequestBody ClientApprovalDto clientApprovalDto) {
        ClientApprovalDto updatedClientApproval = clientApprovalService.updateClientApproval(id, clientApprovalDto);
        return ResponseEntity.ok(updatedClientApproval);
    }

    /**
     * Busca aprovação do cliente por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClientApprovalDto> getClientApprovalById(@PathVariable Long id) {
        ClientApprovalDto clientApproval = clientApprovalService.findById(id);
        return ResponseEntity.ok(clientApproval);
    }

    /**
     * Busca aprovação do cliente por ID do CreditRequest
     */
    @GetMapping("/credit-request/{creditRequestId}")
    public ResponseEntity<ClientApprovalDto> getClientApprovalByCreditRequestId(@PathVariable Long creditRequestId) {
        try {
            Optional<ClientApprovalDto> clientApproval = clientApprovalService.findByCreditRequestId(creditRequestId);
            return clientApproval.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Verifica se existe aprovação do cliente para o CreditRequest
     */
    @GetMapping("/exists/credit-request/{creditRequestId}")
    public ResponseEntity<Boolean> existsByCreditRequestId(@PathVariable Long creditRequestId) {
        boolean exists = clientApprovalService.existsByCreditRequestId(creditRequestId);
        return ResponseEntity.ok(exists);
    }

    /**
     * Remove aprovação do cliente por ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClientApproval(@PathVariable Long id) {
        clientApprovalService.deleteClientApproval(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Lista todas as aprovações do cliente com paginação
     */
    @GetMapping
    public ResponseEntity<Page<ClientApprovalDto>> getAllClientApprovals(Pageable pageable) {
        Page<ClientApprovalDto> clientApprovals = clientApprovalService.getAllClientApprovalsPaginated(pageable);
        return ResponseEntity.ok(clientApprovals);
    }

    /**
     * Busca aprovações do cliente por status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ClientApprovalDto>> getClientApprovalsByStatus(@PathVariable String status) {
        List<ClientApprovalDto> clientApprovals = clientApprovalService.getClientApprovalsByStatus(status);
        return ResponseEntity.ok(clientApprovals);
    }

    /**
     * Busca aprovações do cliente pendentes
     */
    @GetMapping("/pending")
    public ResponseEntity<List<ClientApprovalDto>> getPendingClientApprovals() {
        List<ClientApprovalDto> pendingClientApprovals = clientApprovalService.getPendingClientApprovals();
        return ResponseEntity.ok(pendingClientApprovals);
    }
}
