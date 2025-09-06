package com.alex32ti.mfws.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.alex32ti.mfws.dto.UserDto;
import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.model.User.UserRole;
import com.alex32ti.mfws.model.User.UserType;
import com.alex32ti.mfws.service.UserService;
import com.alex32ti.mfws.repository.UserRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class UserAdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<Page<UserDto>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) UserRole role,
            @RequestParam(required = false) UserType userType,
            @RequestParam(required = false) Boolean active) {
        
        try {
            Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
            
            Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
            
            // Criar specification dinâmica baseada nos filtros
            Specification<User> spec = createUserSpecification(search, role, userType, active);
            
            Page<User> users = userRepository.findAll(spec, pageable);
            Page<UserDto> userDtos = users.map(UserDto::fromEntity);
            
            return ResponseEntity.ok(userDtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private Specification<User> createUserSpecification(String search, UserRole role, UserType userType, Boolean active) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filtro de busca por login, nome da pessoa (client ou staff)
            if (search != null && !search.trim().isEmpty()) {
                String searchPattern = "%" + search.toLowerCase() + "%";
                
                // Join com client e person
                Join<User, com.alex32ti.mfws.model.Client> clientJoin = root.join("client", JoinType.LEFT);
                Join<com.alex32ti.mfws.model.Client, com.alex32ti.mfws.model.Person> clientPersonJoin = 
                    clientJoin.join("person", JoinType.LEFT);
                
                // Join com staff e person
                Join<User, com.alex32ti.mfws.model.Staff> staffJoin = root.join("staff", JoinType.LEFT);
                Join<com.alex32ti.mfws.model.Staff, com.alex32ti.mfws.model.Person> staffPersonJoin = 
                    staffJoin.join("person", JoinType.LEFT);

                Predicate loginLike = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("login")), searchPattern);
                Predicate clientNameLike = criteriaBuilder.like(
                    criteriaBuilder.lower(clientPersonJoin.get("name")), searchPattern);
                Predicate staffNameLike = criteriaBuilder.like(
                    criteriaBuilder.lower(staffPersonJoin.get("name")), searchPattern);
                Predicate clientEmailLike = criteriaBuilder.like(
                    criteriaBuilder.lower(clientPersonJoin.get("email")), searchPattern);
                Predicate staffEmailLike = criteriaBuilder.like(
                    criteriaBuilder.lower(staffPersonJoin.get("email")), searchPattern);

                predicates.add(criteriaBuilder.or(loginLike, clientNameLike, staffNameLike, 
                    clientEmailLike, staffEmailLike));
            }

            // Filtro por role
            if (role != null) {
                predicates.add(criteriaBuilder.equal(root.get("role"), role));
            }

            // Filtro por tipo de usuário
            if (userType != null) {
                predicates.add(criteriaBuilder.equal(root.get("type"), userType));
            }

            // Filtro por status ativo
            if (active != null) {
                predicates.add(criteriaBuilder.equal(root.get("active"), active));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        try {
            Optional<User> user = userRepository.findById(id);
            if (user.isPresent()) {
                return ResponseEntity.ok(UserDto.fromEntity(user.get()));
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<UserDto>> searchUsers(@RequestParam String q) {
        try {
            List<User> users = userRepository.findByLoginContainingIgnoreCaseOrPersonNameContainingIgnoreCase(q, q);
            List<UserDto> userDtos = users.stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
            return ResponseEntity.ok(userDtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}/activate")
    public ResponseEntity<?> activateUser(@PathVariable Long id) {
        try {
            User user = userService.activateUser(id);
            return ResponseEntity.ok(UserDto.fromEntity(user));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Usuário não encontrado: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Erro interno do servidor: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable Long id) {
        try {
            User user = userService.deactivateUser(id);
            return ResponseEntity.ok(UserDto.fromEntity(user));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Usuário não encontrado: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Erro interno do servidor: " + e.getMessage());
        }
    }
}
