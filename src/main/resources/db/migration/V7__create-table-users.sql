-- Criação da tabela users (sistema de autenticação)
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('CLIENT', 'ADMIN', 'MANAGER') NOT NULL DEFAULT 'CLIENT',
    type ENUM('CLIENT', 'STAFF') NOT NULL DEFAULT 'CLIENT',
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    last_login TIMESTAMP NULL,
    
    -- Índices para performance
    INDEX idx_users_login (login),
    INDEX idx_users_role (role),
    INDEX idx_users_type (type),
    INDEX idx_users_active (active)
);

-- Comentários da tabela
ALTER TABLE users COMMENT = 'Tabela de usuários do sistema com autenticação e autorização';
