package com.alex32ti.mfws.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import com.alex32ti.mfws.model.User.UserRole;

public class UpdateUserDto {
    
    @Size(min = 3, max = 50, message = "Login deve ter entre 3 e 50 caracteres")
    private String login;
    
    private String name;
    
    @Email(message = "Email deve ser válido")
    private String email;
    
    private UserRole role;
    
    private Boolean active;

    // Constructors
    public UpdateUserDto() {}

    public UpdateUserDto(String login, String name, String email, UserRole role, Boolean active) {
        this.login = login;
        this.name = name;
        this.email = email;
        this.role = role;
        this.active = active;
    }

    // Getters and Setters
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
}
