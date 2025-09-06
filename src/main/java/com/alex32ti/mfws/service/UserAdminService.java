package com.alex32ti.mfws.service;

import com.alex32ti.mfws.dto.CreateUserDto;
import com.alex32ti.mfws.dto.UpdateUserDto;
import com.alex32ti.mfws.model.Client;
import com.alex32ti.mfws.model.Staff;
import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.model.User.UserRole;
import com.alex32ti.mfws.model.User.UserType;
import com.alex32ti.mfws.repository.UserRepository;
import com.alex32ti.mfws.repository.ClientRepository;
import com.alex32ti.mfws.repository.StaffRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserAdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Busca todos os usuários com filtros
     */
    public Page<User> findAllUsers(
            Pageable pageable,
            String search,
            UserRole role,
            UserType userType,
            Boolean active) {
        
        Specification<User> spec = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filtro de busca por nome, login ou email
            if (search != null && !search.trim().isEmpty()) {
                String searchPattern = "%" + search.toLowerCase() + "%";
                Predicate loginPredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("login")), searchPattern);
                
                // Buscar também no nome da pessoa associada
                Predicate clientNamePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.join("client").join("person").get("name")), searchPattern);
                Predicate staffNamePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.join("staff").join("person").get("name")), searchPattern);
                
                predicates.add(criteriaBuilder.or(loginPredicate, clientNamePredicate, staffNamePredicate));
            }

            // Filtro por role
            if (role != null) {
                predicates.add(criteriaBuilder.equal(root.get("role"), role));
            }

            // Filtro por tipo
            if (userType != null) {
                predicates.add(criteriaBuilder.equal(root.get("type"), userType));
            }

            // Filtro por status ativo
            if (active != null) {
                predicates.add(criteriaBuilder.equal(root.get("active"), active));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return userRepository.findAll(spec, pageable);
    }

    /**
     * Busca usuário por ID
     */
    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * Busca usuários por termo de pesquisa
     */
    public List<User> searchUsers(String query) {
        return userRepository.findByLoginContainingIgnoreCaseOrPersonNameContainingIgnoreCase(
            query, query);
    }

    /**
     * Cria um novo usuário
     */
    @Transactional
    public User createUser(CreateUserDto createUserDto) {
        // Verificar se o login já existe
        if (userRepository.findByLogin(createUserDto.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Login já existe: " + createUserDto.getLogin());
        }

        User user = new User();
        user.setLogin(createUserDto.getLogin());
        user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));
        user.setRole(createUserDto.getRole());
        user.setType(createUserDto.getUserType());
        user.setActive(true);

        // Associar cliente ou staff se especificado
        if (createUserDto.getClientId() != null) {
            Client client = clientRepository.findById(createUserDto.getClientId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
            user.setClient(client);
        }

        if (createUserDto.getStaffId() != null) {
            Staff staff = staffRepository.findById(createUserDto.getStaffId())
                .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado"));
            user.setStaff(staff);
        }

        return userRepository.save(user);
    }

    /**
     * Atualiza um usuário existente
     */
    @Transactional
    public User updateUser(Long id, UpdateUserDto updateUserDto) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado: " + id));

        // Verificar se o novo login já existe (se foi alterado)
        if (updateUserDto.getLogin() != null && 
            !updateUserDto.getLogin().equals(user.getLogin())) {
            if (userRepository.findByLogin(updateUserDto.getLogin()).isPresent()) {
                throw new IllegalArgumentException("Login já existe: " + updateUserDto.getLogin());
            }
            user.setLogin(updateUserDto.getLogin());
        }

        // Atualizar campos opcionais
        if (updateUserDto.getName() != null) {
            // Atualizar nome na pessoa associada
            if (user.getClient() != null && user.getClient().getPerson() != null) {
                user.getClient().getPerson().setName(updateUserDto.getName());
            }
            if (user.getStaff() != null && user.getStaff().getPerson() != null) {
                user.getStaff().getPerson().setName(updateUserDto.getName());
            }
        }

        if (updateUserDto.getEmail() != null) {
            // Atualizar email na pessoa associada
            if (user.getClient() != null && user.getClient().getPerson() != null) {
                user.getClient().getPerson().setEmail(updateUserDto.getEmail());
            }
            if (user.getStaff() != null && user.getStaff().getPerson() != null) {
                user.getStaff().getPerson().setEmail(updateUserDto.getEmail());
            }
        }

        if (updateUserDto.getRole() != null) {
            user.setRole(updateUserDto.getRole());
        }

        if (updateUserDto.getActive() != null) {
            user.setActive(updateUserDto.getActive());
        }

        return userRepository.save(user);
    }

    /**
     * Exclui um usuário
     */
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado: " + id));
        
        userRepository.delete(user);
    }
}
