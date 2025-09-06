package com.alex32ti.mfws.dto;

public class AuthResponse {

    private String token;
    private UserDto user;
    private String expiresAt;

    // Constructors
    public AuthResponse() {}

    public AuthResponse(String token, UserDto user, String expiresAt) {
        this.token = token;
        this.user = user;
        this.expiresAt = expiresAt;
    }

    // Builder pattern
    public static AuthResponseBuilder builder() {
        return new AuthResponseBuilder();
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public String getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
    }

    // Builder class
    public static class AuthResponseBuilder {
        private String token;
        private UserDto user;
        private String expiresAt;

        public AuthResponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public AuthResponseBuilder user(UserDto user) {
            this.user = user;
            return this;
        }

        public AuthResponseBuilder expiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public AuthResponse build() {
            return new AuthResponse(token, user, expiresAt);
        }
    }
}

