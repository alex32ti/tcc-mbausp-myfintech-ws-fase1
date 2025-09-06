package com.alex32ti.mfws.dto;

import com.alex32ti.mfws.model.User;
import com.alex32ti.mfws.model.User.UserRole;
import com.alex32ti.mfws.model.User.UserType;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserDto {

    private Long id;
    private String login;
    private String name;
    private String email;
    private UserRole role;
    private UserType type;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
    private Long clientId;
    private Long staffId;
    private String personName;

    // Constructors
    public UserDto() {}

    public UserDto(Long id, String login, String name, String email, UserRole role, UserType type, Boolean active) {
        this.id = id;
        this.login = login;
        this.name = name;
        this.email = email;
        this.role = role;
        this.type = type;
        this.active = active;
    }

    // Factory method
    public static UserDto fromEntity(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setLogin(user.getLogin());
        dto.setRole(user.getRole());
        dto.setType(user.getType());
        dto.setActive(user.getActive());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());
        dto.setLastLogin(user.getLastLogin());
        
        if (user.getClient() != null) {
            dto.setClientId(user.getClient().getId());
            if (user.getClient().getPerson() != null) {
                dto.setPersonName(user.getClient().getPerson().getName());
                dto.setEmail(user.getClient().getPerson().getEmail());
            }
        }
        
        if (user.getStaff() != null) {
            dto.setStaffId(user.getStaff().getId());
            if (user.getStaff().getPerson() != null) {
                dto.setPersonName(user.getStaff().getPerson().getName());
                dto.setEmail(user.getStaff().getPerson().getEmail());
            }
        }
        
        return dto;
    }
}

