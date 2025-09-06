package com.alex32ti.mfws.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonRelationshipTest {

    @Test
    void testStaffRelationship() {
        // Criar Person
        Person person = new Person();
        person.setName("João Silva");
        person.setEmail("joao@email.com");
        person.setPhoneNumber("11999999999");
        person.setDocumentNumber("12345678901");
        
        // Criar Staff
        Staff staff = new Staff(person, "FUNC001");
        
        // Teste dos campos através do relacionamento
        assertEquals("João Silva", staff.getName());
        assertEquals("joao@email.com", staff.getEmail());
        assertEquals("11999999999", staff.getPhoneNumber());
        assertEquals("12345678901", staff.getDocumentNumber());
        assertEquals("FUNC001", staff.getMatricula());
        
        // Verificar se tem Person associada
        assertNotNull(staff.getPerson());
        assertEquals(person, staff.getPerson());
    }

    @Test
    void testClientRelationship() {
        // Criar Person
        Person person = new Person();
        person.setName("Maria Santos");
        person.setEmail("maria@email.com");
        person.setPhoneNumber("11888888888");
        person.setDocumentNumber("98765432100");
        
        // Criar Client
        Client client = new Client(person, "Rua das Flores, 123", "São Paulo", "SP");

        // Teste dos campos através do relacionamento
        assertEquals("Maria Santos", client.getName());
        assertEquals("maria@email.com", client.getEmail());
        assertEquals("11888888888", client.getPhoneNumber());
        assertEquals("98765432100", client.getDocumentNumber());
        assertEquals("Rua das Flores, 123", client.getEndereco());
        
        // Verificar se tem Person associada
        assertNotNull(client.getPerson());
        assertEquals(person, client.getPerson());
    }

    @Test
    void testStaffEmailValidation() {
        // Teste de validação: Staff deve ter email obrigatório
        Person person = new Person();
        person.setName("João");
        person.setEmail(null);
        person.setPhoneNumber("11999999999");
        person.setDocumentNumber("123");
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Staff(person, "FUNC001");
        });
        assertEquals("Email é obrigatório para funcionários", exception.getMessage());

        // Teste de validação: Staff deve ter email válido
        Person person2 = new Person();
        person2.setName("João");
        person2.setEmail("email-inválido");
        person2.setPhoneNumber("11999999999");
        person2.setDocumentNumber("123");
        
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            new Staff(person2, "FUNC001");
        });
        assertEquals("Email deve ter um formato válido", exception2.getMessage());
    }

    @Test
    void testClientDocumentValidation() {
        // Teste de validação: Client deve ter documentNumber obrigatório
        Person person = new Person();
        person.setName("Maria");
        person.setEmail("maria@email.com");
        person.setPhoneNumber("11888888888");
        person.setDocumentNumber(null);
        
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Client(person, "Rua das Flores, 123", "São Paulo", "SP");
        });
        assertEquals("CPF/CNPJ é obrigatório para clientes", exception.getMessage());

        // Teste de validação: Client deve ter documentNumber com tamanho válido
        Person person2 = new Person();
        person2.setName("Maria");
        person2.setEmail("maria@email.com");
        person2.setPhoneNumber("11888888888");
        person2.setDocumentNumber("123");
        
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            new Client(person2, "Rua das Flores, 123", "São Paulo", "SP");
        });
        assertEquals("CPF deve ter 11 dígitos ou CNPJ deve ter 14 dígitos", exception2.getMessage());
    }

    @Test
    void testSamePersonMultipleRoles() {
        // Uma mesma person pode ser tanto client quanto staff
        Person person = new Person();
        person.setName("Carlos Pereira");
        person.setEmail("carlos@email.com");
        person.setPhoneNumber("11555555555");
        person.setDocumentNumber("55566677788");
        
        // Criar Client
        Client client = new Client(person, "Av. Paulista, 1000", "São Paulo", "SP");
        
        // Criar Staff com a mesma Person
        Staff staff = new Staff(person, "FUNC003");
        
        // Ambos devem ter a mesma Person
        assertEquals(client.getPerson(), staff.getPerson());
        assertEquals("Carlos Pereira", client.getName());
        assertEquals("Carlos Pereira", staff.getName());
        assertEquals("carlos@email.com", client.getEmail());
        assertEquals("carlos@email.com", staff.getEmail());
    }

    @Test
    void testValidStaffWithoutDocument() {
        // Staff pode não ter documento
        Person person = new Person();
        person.setName("Ana");
        person.setEmail("ana@email.com");
        person.setPhoneNumber("11777777777");
        person.setDocumentNumber(null);
        
        Staff staff = new Staff(person, "FUNC002");
        
        assertNull(staff.getDocumentNumber());
        assertEquals("ana@email.com", staff.getEmail());
        assertEquals("FUNC002", staff.getMatricula());
    }
}
