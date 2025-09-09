package com.alex32ti.mfws.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "person", indexes = {
    @Index(name = "idx_person_email", columnList = "email"),
    @Index(name = "idx_person_name", columnList = "name"),
    @Index(name = "idx_person_document", columnList = "document_number")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", length = 100, nullable = false)
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    private String name;
    
    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "document_number", length = 14)
    private String documentNumber;

    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private java.util.Date createdAt;

    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private java.util.Date updatedAt;

    public Person(String name, String email, String phoneNumber, String documentNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.documentNumber = documentNumber;
        this.createdAt = new java.util.Date();
        this.updatedAt = new java.util.Date();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = new java.util.Date();
    }
}
