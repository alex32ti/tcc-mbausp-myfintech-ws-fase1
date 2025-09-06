package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Staff;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StaffDto {

    private Long id;
    private PersonDto person;
    
    @NotBlank(message = "Matrícula é obrigatória")
    @Size(min = 3, max = 20, message = "Matrícula deve ter entre 3 e 20 caracteres")
    private String matricula;

    private java.util.Date createdAt;
    private java.util.Date updatedAt;

    public StaffDto(Staff staff) {
        this.id = staff.getId();
        this.matricula = staff.getMatricula();
        this.createdAt = staff.getCreatedAt();
        this.updatedAt = staff.getUpdatedAt();
        
        if (staff.getPerson() != null) {
            this.person = new PersonDto(staff.getPerson());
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
