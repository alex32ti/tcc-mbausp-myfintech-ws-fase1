package com.alex32ti.mfws.model;

import com.alex32ti.mfws.dto.ClientDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "client", indexes = {
    @Index(name = "idx_client_person", columnList = "person_id")
})
@Getter
@Setter
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

    
    @Column(name = "endereco", nullable = false, length = 500)
    @NotBlank(message = "Endereço é obrigatório para clientes")
    private String endereco;

    @Column(name = "cidade", nullable = false, length = 100)
    @NotBlank(message = "Cidade é obrigatória para clientes")
    private String cidade;

    @Column(name = "estado", nullable = false, length = 2)
    @NotBlank(message = "Estado é obrigatório para clientes")
    private String estado;

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private java.util.Date createdAt;

    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private java.util.Date updatedAt;

    public Client(Person person, String endereco, String cidade, String estado) {
        this.person = person;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.createdAt = new java.util.Date();
        this.updatedAt = new java.util.Date();
        validateClient();
    }

    public Client(ClientDto c, Person person) {
        this.person = person;
        this.endereco = c.getEndereco();
        this.cidade = c.getCidade();
        this.estado = c.getEstado();
        this.createdAt = new java.util.Date();
        this.updatedAt = new java.util.Date();
        validateClient();
    }

    private void validateClient() {
        if (person == null) {
            throw new IllegalArgumentException("Person é obrigatória para Cliente");
        }
        if (person.getDocumentNumber() == null || person.getDocumentNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("CPF/CNPJ é obrigatório para clientes");
        }
        if (person.getDocumentNumber().length() < 11 || person.getDocumentNumber().length() > 14) {
            throw new IllegalArgumentException("CPF deve ter 11 dígitos ou CNPJ deve ter 14 dígitos");
        }
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço é obrigatório para clientes");
        }
        if (cidade == null || cidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Cidade é obrigatória para clientes");
        }
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Estado é obrigatório para clientes");
        }
        if (estado.length() != 2) {
            throw new IllegalArgumentException("Estado deve ter exatamente 2 caracteres");
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = new java.util.Date();
    }

    // Métodos de conveniência para acessar dados da Person
    public String getName() {
        return person != null ? person.getName() : null;
    }

    public String getEmail() {
        return person != null ? person.getEmail() : null;
    }

    public String getPhoneNumber() {
        return person != null ? person.getPhoneNumber() : null;
    }

    public String getDocumentNumber() {
        return person != null ? person.getDocumentNumber() : null;
    }
}
