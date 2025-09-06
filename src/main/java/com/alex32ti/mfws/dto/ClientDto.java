package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Client;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ClientDto {

    private Long id;
    private PersonDto person;
    
    @NotBlank(message = "Endereço é obrigatório para clientes")
    private String endereco;

    @NotBlank(message = "Cidade é obrigatória para clientes")
    private String cidade;

    @NotBlank(message = "Estado é obrigatório para clientes")
    private String estado;

    private java.util.Date createdAt;
    private java.util.Date updatedAt;

    public ClientDto(Client client) {
        this.id = client.getId();
        this.endereco = client.getEndereco();
        this.cidade = client.getCidade();
        this.estado = client.getEstado();
        this.createdAt = client.getCreatedAt();
        this.updatedAt = client.getUpdatedAt();
        
        if (client.getPerson() != null) {
            this.person = new PersonDto();
            this.person.setName(client.getPerson().getName());
            this.person.setEmail(client.getPerson().getEmail());
            this.person.setDocumentNumber(client.getPerson().getDocumentNumber());
            this.person.setPhoneNumber(client.getPerson().getPhoneNumber());
        }
    }

    // Métodos de conveniência para acessar dados da Person
    public String getName() {
        return person != null ? person.getName() : null;
    }

    public String getEmail() {
        return person != null ? person.getEmail() : null;
    }

    public String getDocumentNumber() {
        return person != null ? person.getDocumentNumber() : null;
    }

    public String getPhoneNumber() {
        return person != null ? person.getPhoneNumber() : null;
    }

    public void setName(String name) {
        if (person == null) person = new PersonDto();
        person.setName(name);
    }

    public void setEmail(String email) {
        if (person == null) person = new PersonDto();
        person.setEmail(email);
    }

    public void setDocumentNumber(String documentNumber) {
        if (person == null) person = new PersonDto();
        person.setDocumentNumber(documentNumber);
    }
    public void setPhoneNumber(String phoneNumber) {
        if (person == null) person = new PersonDto();
        person.setPhoneNumber(phoneNumber);
    }


}
