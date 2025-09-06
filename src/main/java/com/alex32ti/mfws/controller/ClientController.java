package com.alex32ti.mfws.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alex32ti.mfws.dto.ClientCreateDto;
import com.alex32ti.mfws.dto.ClientDto;
import com.alex32ti.mfws.dto.UpdateAddressDto;
import com.alex32ti.mfws.dto.UpdatePersonalInfoDto;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.service.ClientService;
import com.alex32ti.mfws.service.UserService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @Autowired
    private UserService userService;

    @GetMapping("/{documentNumber}")
    public ResponseEntity<ClientDto> getClientByDocumentNumber(@PathVariable String documentNumber) {
        ClientDto client = clientService.findByDocumentNumber(documentNumber);
        if (client != null) {
            return ResponseEntity.ok(client);
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable Long id) {
        ClientDto client = clientService.findById(id);
        if (client != null) {
            return ResponseEntity.ok(client);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<ClientDto>> getAllClientsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state) {
        
        Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<ClientDto> clients = clientService.getAllClientsPaginated(pageable, search, active, city, state);
        return ResponseEntity.ok(clients);
    }

    @PostMapping
    public ResponseEntity<?> createClient(@Valid @RequestBody ClientCreateDto clientCreateDto) {
        try {
            // Criar cliente e usuário associado
            Client client = userService.createClientWithUser(clientCreateDto);
            ClientDto responseDto = new ClientDto(client);
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro de validação: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }

    @PutMapping("/{documentNumber}/address")
    public ResponseEntity<?> updateClientAddress(
            @PathVariable String documentNumber, 
            @Valid @RequestBody UpdateAddressDto updateAddressDto) {
        try {
            clientService.updateClientAddress(documentNumber, updateAddressDto);
            return ResponseEntity.ok().body("Endereço atualizado com sucesso");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro de validação: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }

    @PutMapping("/{documentNumber}/personal-info")
    public ResponseEntity<?> updateClientPersonalInfo(
            @PathVariable String documentNumber, 
            @Valid @RequestBody UpdatePersonalInfoDto updatePersonalInfoDto) {
        try {
            clientService.updateClientPersonalInfo(documentNumber, updatePersonalInfoDto);
            return ResponseEntity.ok().body("Informações pessoais atualizadas com sucesso");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro de validação: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno do servidor: " + e.getMessage());
        }
    }
}
