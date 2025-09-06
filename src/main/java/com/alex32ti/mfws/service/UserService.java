package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.ClientCreateDto;
import com.alex32ti.mfws.dto.ClientDto;
import com.alex32ti.mfws.dto.PersonDto;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.Staff;
import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.model.User.UserType;
import com.alex32ti.mfws.repository.UserRepository;
import com.alex32ti.mfws.repository.ClientRepository;
import com.alex32ti.mfws.repository.StaffRepository;
import com.alex32ti.mfws.util.CpfValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ClientService clientService;

    /**
     * Cria um cliente com usuário associado
     */
    @Transactional
    public Client createClientWithUser(ClientCreateDto clientCreateDto) {
        // Validar CPF
        if (!CpfValidator.isValid(clientCreateDto.getDocumentNumber())) {
            throw new IllegalArgumentException("CPF inválido");
        }

        // Limpar formatação do CPF
        String cleanCpf = CpfValidator.clean(clientCreateDto.getDocumentNumber());
        clientCreateDto.setDocumentNumber(cleanCpf);

        // Verificar se já existe usuário com este CPF
        if (userRepository.findByLogin(cleanCpf).isPresent()) {
            throw new IllegalArgumentException("Já existe um usuário cadastrado com este CPF");
        }

        // Criar PersonDto
        PersonDto personDto = new PersonDto();
        personDto.setName(clientCreateDto.getName());
        personDto.setEmail(clientCreateDto.getEmail());
        personDto.setDocumentNumber(cleanCpf);
        personDto.setPhoneNumber(clientCreateDto.getPhoneNumber());

        // Criar ClientDto
        ClientDto clientDto = new ClientDto();
        clientDto.setPerson(personDto);
        clientDto.setName(clientCreateDto.getName());
        clientDto.setEmail(clientCreateDto.getEmail());
        clientDto.setDocumentNumber(cleanCpf);
        clientDto.setPhoneNumber(clientCreateDto.getPhoneNumber());
        clientDto.setEndereco(clientCreateDto.getEndereco());
        clientDto.setCidade(clientCreateDto.getCidade());
        clientDto.setEstado(clientCreateDto.getEstado().toUpperCase());

        // Criar cliente
        Client client = clientService.findOrCreateClient(clientDto);

        // Criar usuário
        String encodedPassword = passwordEncoder.encode(clientCreateDto.getPassword());
        User user = new User(cleanCpf, encodedPassword, client);
        userRepository.save(user);

        return client;
    }

    /**
     * Cria um usuário para um cliente
     */
    @Transactional
    public User createUserForClient(String login, String password, Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado: " + clientId));

        // Verificar se já existe um usuário para este cliente
        if (userRepository.existsByClient(client)) {
            throw new RuntimeException("Cliente já possui um usuário cadastrado");
        }

        // Verificar se o login já existe
        if (userRepository.findByLogin(login).isPresent()) {
            throw new RuntimeException("Login já existe: " + login);
        }

        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(login, encodedPassword, client);
        
        return userRepository.save(user);
    }

    /**
     * Cria um usuário para um funcionário
     */
    @Transactional
    public User createUserForStaff(String login, String password, Long staffId) {
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado: " + staffId));

        // Verificar se já existe um usuário para este funcionário
        if (userRepository.existsByStaff(staff)) {
            throw new RuntimeException("Funcionário já possui um usuário cadastrado");
        }

        // Verificar se o login já existe
        if (userRepository.findByLogin(login).isPresent()) {
            throw new RuntimeException("Login já existe: " + login);
        }

        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(login, encodedPassword, staff);
        
        return userRepository.save(user);
    }

    /**
     * Busca usuário por login
     */
    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }

    /**
     * Busca usuário ativo por login
     */
    public Optional<User> findByLoginAndActiveTrue(String login) {
        return userRepository.findByLoginAndActiveTrue(login);
    }

    /**
     * Busca usuário por cliente
     */
    public Optional<User> findByClient(Client client) {
        return userRepository.findByClient(client);
    }

    /**
     * Busca usuário por funcionário
     */
    public Optional<User> findByStaff(Staff staff) {
        return userRepository.findByStaff(staff);
    }

    /**
     * Ativa um usuário
     */
    @Transactional
    public User activateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + userId));
        
        user.setActive(true);
        return userRepository.save(user);
    }

    /**
     * Desativa um usuário
     */
    @Transactional
    public User deactivateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + userId));
        
        user.setActive(false);
        return userRepository.save(user);
    }

    /**
     * Altera a senha de um usuário
     */
    @Transactional
    public User changePassword(Long userId, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + userId));
        
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        
        return userRepository.save(user);
    }

    /**
     * Altera a senha de um usuário com validação da senha atual
     */
    @Transactional
    public User changePassword(Long userId, String currentPassword, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + userId));
        
        // Verifica se a senha atual está correta
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new BadCredentialsException("Senha atual incorreta");
        }
        
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        
        return userRepository.save(user);
    }

    /**
     * Verifica se existe usuário para uma pessoa e tipo específicos
     */
    public boolean existsByPersonAndType(Long personId, UserType type) {
        return userRepository.existsByPersonIdAndType(personId, type);
    }

    /**
     * Busca usuário por pessoa
     */
    public Optional<User> findByPersonId(Long personId) {
        return userRepository.findByPersonId(personId);
    }

    /**
     * Atualiza o último login do usuário
     */
    @Transactional
    public void updateLastLogin(Long userId) {
        userRepository.updateLastLogin(userId, java.time.LocalDateTime.now());
    }
}
