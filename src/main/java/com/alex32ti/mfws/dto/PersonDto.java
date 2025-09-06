package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.Person;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PersonDto {
    private Long id;
    private String name;
    private String documentNumber;
    private String email;
    private String phoneNumber;

    public PersonDto(Person person) {
        this.id = person.getId();
        this.name = person.getName();
        this.email = person.getEmail();
        this.documentNumber = person.getDocumentNumber();
        this.phoneNumber = person.getPhoneNumber();
    }
}
