package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "staff", indexes = {
    @Index(name = "idx_staff_person", columnList = "person_id"),
    @Index(name = "idx_staff_matricula", columnList = "matricula")
})
@Getter
@Setter
@NoArgsConstructor
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;
    

    @Column(name = "matricula", nullable = false, unique = true, length = 20)
    @NotBlank(message = "Matrícula é obrigatória para funcionários")
    private String matricula;

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private java.util.Date createdAt;

    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private java.util.Date updatedAt;

    public Staff(Person person, String matricula) {
        this.person = person;
        this.matricula = matricula;
        this.createdAt = new java.util.Date();
        this.updatedAt = new java.util.Date();
        validateStaff();
    }

    private void validateStaff() {
        if (person == null) {
            throw new IllegalArgumentException("Person é obrigatória para Staff");
        }
        if (person.getEmail() == null || person.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email é obrigatório para funcionários");
        }
        if (!person.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Email deve ter um formato válido");
        }
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("Matrícula é obrigatória para funcionários");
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
