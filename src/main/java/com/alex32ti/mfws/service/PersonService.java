package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.PersonDto;
import com.alex32ti.mfws.model.Person;
import com.alex32ti.mfws.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public Person findOrCreatePerson(PersonDto personDto) {
        // Buscar por documento se existe
        if (personDto.getDocumentNumber() != null && !personDto.getDocumentNumber().trim().isEmpty()) {
            Optional<Person> existingPerson = personRepository.findByDocumentNumber(personDto.getDocumentNumber());
            if (existingPerson.isPresent()) {
                return existingPerson.get();
            }
        }

        // Se não encontrou, criar nova pessoa
        Person person = new Person();
        person.setName(personDto.getName());
        person.setEmail(personDto.getEmail());
        person.setDocumentNumber(personDto.getDocumentNumber());
        
        return personRepository.save(person);
    }

    public Optional<Person> findByDocumentNumber(String documentNumber) {
        return personRepository.findByDocumentNumber(documentNumber);
    }

    public Optional<Person> findByEmail(String email) {
        return personRepository.findByEmail(email);
    }

    public Person save(Person person) {
        return personRepository.save(person);
    }
}
