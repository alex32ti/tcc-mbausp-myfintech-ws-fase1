package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.PersonDto;
import com.alex32ti.mfws.dto.StaffDto;
import com.alex32ti.mfws.model.Person;
import com.alex32ti.mfws.model.Staff;
import com.alex32ti.mfws.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private PersonService personService;

    public List<Staff> findAll() {
        return staffRepository.findAll();
    }

    public Optional<Staff> findById(Long id) {
        return staffRepository.findById(id);
    }

    public Optional<Staff> findByEmail(String email) {
        return staffRepository.findByEmail(email);
    }

    public Optional<Staff> findByDocumentNumber(String documentNumber) {
        return staffRepository.findByDocumentNumber(documentNumber);
    }

    public Optional<Staff> findByMatricula(String matricula) {
        return staffRepository.findByMatricula(matricula);
    }

    public List<Staff> findByName(String name) {
        return staffRepository.findByNameContainingIgnoreCase(name);
    }

    public Staff save(StaffDto staffDto) {
        // Validar se email já existe
        if (staffDto.getId() == null && staffRepository.existsByEmail(staffDto.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        // Validar se matrícula já existe
        if (staffDto.getId() == null && staffRepository.existsByMatricula(staffDto.getMatricula())) {
            throw new IllegalArgumentException("Matrícula já cadastrada");
        }

        // Validar se documento já existe (se informado)
        if (staffDto.getDocumentNumber() != null && 
            !staffDto.getDocumentNumber().isEmpty() &&
            staffDto.getId() == null && 
            staffRepository.existsByDocumentNumber(staffDto.getDocumentNumber())) {
            throw new IllegalArgumentException("Documento já cadastrado");
        }

        // Criar ou encontrar a Person
        PersonDto personDto = staffDto.getPerson();
        if (personDto == null) {
            personDto = new PersonDto();
            personDto.setName(staffDto.getName());
            personDto.setEmail(staffDto.getEmail());
            personDto.setDocumentNumber(staffDto.getDocumentNumber());
            personDto.setPhoneNumber(staffDto.getPhoneNumber());
        }
        
        Person person = personService.findOrCreatePerson(personDto);
        
        // Criar o Staff
        Staff staff = new Staff(person, staffDto.getMatricula());
        return staffRepository.save(staff);
    }

    public Staff update(Long id, StaffDto staffDto) {
        Optional<Staff> existingStaff = staffRepository.findById(id);
        if (existingStaff.isEmpty()) {
            throw new IllegalArgumentException("Staff não encontrado");
        }

        Staff staff = existingStaff.get();

        // Validar se email já existe em outro registro
        Optional<Staff> staffWithSameEmail = staffRepository.findByEmail(staffDto.getEmail());
        if (staffWithSameEmail.isPresent() && !staffWithSameEmail.get().getId().equals(id)) {
            throw new IllegalArgumentException("Email já cadastrado em outro registro");
        }

        // Validar se matrícula já existe em outro registro
        Optional<Staff> staffWithSameMatricula = staffRepository.findByMatricula(staffDto.getMatricula());
        if (staffWithSameMatricula.isPresent() && !staffWithSameMatricula.get().getId().equals(id)) {
            throw new IllegalArgumentException("Matrícula já cadastrada em outro registro");
        }

        // Validar se documento já existe em outro registro (se informado)
        if (staffDto.getDocumentNumber() != null && !staffDto.getDocumentNumber().isEmpty()) {
            Optional<Staff> staffWithSameDoc = staffRepository.findByDocumentNumber(staffDto.getDocumentNumber());
            if (staffWithSameDoc.isPresent() && !staffWithSameDoc.get().getId().equals(id)) {
                throw new IllegalArgumentException("Documento já cadastrado em outro registro");
            }
        }

        // Atualizar dados da Person
        Person person = staff.getPerson();
        person.setName(staffDto.getName());
        person.setEmail(staffDto.getEmail());
        person.setDocumentNumber(staffDto.getDocumentNumber());
        person.setPhoneNumber(staffDto.getPhoneNumber());
        personService.save(person);

        // Atualizar matrícula do Staff
        staff.setMatricula(staffDto.getMatricula());

        return staffRepository.save(staff);
    }

    public void deleteById(Long id) {
        if (!staffRepository.existsById(id)) {
            throw new IllegalArgumentException("Staff não encontrado");
        }
        staffRepository.deleteById(id);
    }
}
