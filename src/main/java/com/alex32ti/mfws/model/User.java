package com.alex32ti.mfws.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users", 
       uniqueConstraints = {
           @UniqueConstraint(name = "uk_user_client", columnNames = {"client_id"}),
           @UniqueConstraint(name = "uk_user_staff", columnNames = {"staff_id"})
       },
       indexes = {
           @Index(name = "idx_users_login", columnList = "login"),
           @Index(name = "idx_users_role", columnList = "role"),
           @Index(name = "idx_users_type", columnList = "type"),
           @Index(name = "idx_users_active", columnList = "active"),
           @Index(name = "idx_users_client", columnList = "client_id"),
           @Index(name = "idx_users_staff", columnList = "staff_id")
       })
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "login", unique = true, nullable = false, length = 50)
    @NotBlank(message = "Login é obrigatório")
    private String login;

    @Column(name = "password", nullable = false)
    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 6, message = "Senha deve ter pelo menos 6 caracteres")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserRole role = UserRole.CLIENT;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private UserType type = UserType.CLIENT;

    // Relacionamentos opcionais baseados no type
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "staff_id")
    private Staff staff;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    // Constructors
    public User() {
        this.createdAt = LocalDateTime.now();
    }

    public User(String login, String password) {
        this();
        this.login = login;
        this.password = password;
    }

    public User(String login, String password, UserType type) {
        this();
        this.login = login;
        this.password = password;
        this.type = type;
        this.role = (type == UserType.CLIENT) ? UserRole.CLIENT : UserRole.ADMIN;
    }

    // Construtor para Client
    public User(String login, String password, Client client) {
        this(login, password, UserType.CLIENT);
        this.client = client;
        this.role = UserRole.CLIENT;
        validateClientStaffConsistency();
    }

    // Construtor para Staff
    public User(String login, String password, Staff staff) {
        this(login, password, UserType.STAFF);
        this.staff = staff;
        this.role = UserRole.ADMIN; // ou MANAGER
        validateClientStaffConsistency();
    }

    // Validação para garantir consistência
    private void validateClientStaffConsistency() {
        if (type == UserType.CLIENT && client == null) {
            throw new IllegalStateException("User do tipo CLIENT deve ter um Client associado");
        }
        if (type == UserType.STAFF && staff == null) {
            throw new IllegalStateException("User do tipo STAFF deve ter um Staff associado");
        }
        if (type == UserType.CLIENT && staff != null) {
            throw new IllegalStateException("User do tipo CLIENT não pode ter Staff associado");
        }
        if (type == UserType.STAFF && client != null) {
            throw new IllegalStateException("User do tipo STAFF não pode ter Client associado");
        }
    }

    // Método para obter a Person associada
    public Person getPerson() {
        if (type == UserType.CLIENT && client != null) {
            return client.getPerson();
        }
        if (type == UserType.STAFF && staff != null) {
            return staff.getPerson();
        }
        return null;
    }

    // UserDetails implementation
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.role.name()));
    }

    @Override
    public String getUsername() {
        return this.login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return this.active;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.active;
    }

    // PrePersist and PreUpdate com validação
    @PrePersist
    protected void onCreate() {
        validateClientStaffConsistency();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        validateClientStaffConsistency();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }

    public UserType getType() {
        return type;
    }
    
    public void setType(UserType type) {
        this.type = type;
        validateClientStaffConsistency();
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
        if (client != null) {
            this.type = UserType.CLIENT;
            this.staff = null;
        }
        validateClientStaffConsistency();
    }

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
        if (staff != null) {
            this.type = UserType.STAFF;
            this.client = null;
        }
        validateClientStaffConsistency();
    }

    // Enum para roles
    public enum UserRole {
        CLIENT, BACKOFFICE, ADMIN, MANAGER
    }

    public enum UserType {
        CLIENT, STAFF
    }
}
