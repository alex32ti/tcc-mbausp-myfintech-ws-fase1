package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.ClientDto;
import com.alex32ti.mfws.dto.PersonDto;
import com.alex32ti.mfws.dto.UpdateAddressDto;
import com.alex32ti.mfws.dto.UpdatePersonalInfoDto;
import com.alex32ti.mfws.infra.exception.AuthenticationException;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.Person;
import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.repository.ClientRepository;
import com.alex32ti.mfws.repository.UserRepository;
import com.alex32ti.mfws.util.CpfValidator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PersonService personService;

    public Client findOrCreateClient(ClientDto c) {
        // Valida o CPF
        if (!CpfValidator.isValid(c.getDocumentNumber())) {
            throw new AuthenticationException("CPF inválido");
        }

        // Remove formatação do CPF
        String cleanLogin = CpfValidator.clean(c.getDocumentNumber());
        c.setDocumentNumber(cleanLogin);

        Optional<Client> opClient = clientRepository.findByDocumentNumber(c.getDocumentNumber());

        if (opClient.isPresent()) {
            return opClient.get();
        }
        Client client = this.createClient(c);
        return client;
    }

    public Client createClient(ClientDto c) {
        // Criar ou encontrar a Person
        PersonDto personDto = c.getPerson();
        if (personDto == null) {
            personDto = new PersonDto();
            personDto.setName(c.getName());
            personDto.setEmail(c.getEmail());
            personDto.setDocumentNumber(c.getDocumentNumber());
        }
        
        Person person = personService.findOrCreatePerson(personDto);
        
        // Criar o Client
        Client client = new Client(person, c.getEndereco(), c.getCidade(), c.getEstado());
        
        System.out.println("DataHora:" + LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME) + 
                          " Creating client: " + client.getName() + 
                          " with document number: " + client.getDocumentNumber());
        
        Client clientSaved = clientRepository.save(client);
        return clientSaved;
    }

    public Optional<Client> findClient(String login) {
        return clientRepository.findByDocumentNumber(login)
                .map(client -> {
                    System.out.println("Cliente encontrado: " + client.getName());
                    return client;
                })
                .or(() -> {
                    System.out.println("Cliente não encontrado com o login: " + login);
                    return Optional.empty();
                });
    }

    public ClientDto findByDocumentNumber(String documentNumber) {
        Optional<Client> opClient = clientRepository.findByDocumentNumber(documentNumber);
        if (opClient.isEmpty()) {
            return null;
        }
        Client client = opClient.get();
        ClientDto clientDto = new ClientDto(client);

        return clientDto;
    }
     public ClientDto findById(Long id ) {


        Optional<Client> opClient = clientRepository.findById(id);
        if (opClient.isEmpty()) {
            return null;
        }
        Client client = opClient.get();
        ClientDto clientDto = new ClientDto(client);

        return clientDto;
    }

    public Client findClientByUserId(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent()) {
            return null;
        }
        String documentNumber = user.get().getLogin();

        Optional<Client> opClient = clientRepository.findByDocumentNumber(documentNumber);
        if (opClient.isEmpty()) {
            return null;
        }
        return opClient.get();
    }

    @Transactional
    public void updateClientAddress(String documentNumber, UpdateAddressDto updateAddressDto) {
        // Valida o CPF
        if (!CpfValidator.isValid(documentNumber)) {
            throw new IllegalArgumentException("CPF inválido");
        }

        // Remove formatação do CPF
        String cleanLogin = CpfValidator.clean(documentNumber);

        Optional<Client> opClient = clientRepository.findByDocumentNumber(cleanLogin);
        if (opClient.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }

        Client client = opClient.get();
        client.setEndereco(updateAddressDto.getEndereco());
        client.setCidade(updateAddressDto.getCidade());
        client.setEstado(updateAddressDto.getEstado().toUpperCase());

        clientRepository.save(client);

        System.out.println("DataHora:" + LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME) + 
                          " Updated address for client: " + client.getName() + 
                          " with document number: " + client.getDocumentNumber());
    }

    @Transactional
    public void updateClientPersonalInfo(String documentNumber, UpdatePersonalInfoDto updatePersonalInfoDto) {
        // Valida o CPF
        if (!CpfValidator.isValid(documentNumber)) {
            throw new IllegalArgumentException("CPF inválido");
        }

        // Remove formatação do CPF
        String cleanLogin = CpfValidator.clean(documentNumber);

        Optional<Client> opClient = clientRepository.findByDocumentNumber(cleanLogin);
        if (opClient.isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado");
        }

        Client client = opClient.get();
        Person person = client.getPerson();
        
        // Atualizar dados pessoais
        person.setName(updatePersonalInfoDto.getName());
        person.setEmail(updatePersonalInfoDto.getEmail());
        person.setPhoneNumber(updatePersonalInfoDto.getPhoneNumber());

        // Salvar as alterações
        personService.save(person);
        clientRepository.save(client);

        System.out.println("DataHora:" + LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME) + 
                          " Updated personal info for client: " + client.getName() + 
                          " with document number: " + client.getDocumentNumber());
    }

    public Page<ClientDto> getAllClientsPaginated(
            Pageable pageable, 
            String search, 
            Boolean active, 
            String city, 
            String state) {
        
        Specification<Client> spec = createClientSpecification(search, active, city, state);
        Page<Client> clientPage = clientRepository.findAll(spec, pageable);
        
        return clientPage.map(ClientDto::new);
    }

    private Specification<Client> createClientSpecification(
            String search, 
            Boolean active, 
            String city, 
            String state) {
        
        return (root, query, criteriaBuilder) -> {
            java.util.List<Predicate> predicates = new ArrayList<>();

            // Filtro de busca - busca em nome, email e documento
            if (search != null && !search.trim().isEmpty()) {
                String searchPattern = "%" + search.toLowerCase() + "%";
                Predicate searchPredicate = criteriaBuilder.or(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("person").get("name")), 
                        searchPattern
                    ),
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("person").get("email")), 
                        searchPattern
                    ),
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("person").get("documentNumber")), 
                        searchPattern
                    )
                );
                predicates.add(searchPredicate);
            }

            // Filtro por cidade
            if (city != null && !city.trim().isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("cidade")), 
                        "%" + city.toLowerCase() + "%"
                    )
                );
            }

            // Filtro por estado
            if (state != null && !state.trim().isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("estado")), 
                        "%" + state.toLowerCase() + "%"
                    )
                );
            }

            // TODO: Implementar filtro por ativo quando tiver o campo no modelo
            // if (active != null) {
            //     predicates.add(criteriaBuilder.equal(root.get("active"), active));
            // }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
