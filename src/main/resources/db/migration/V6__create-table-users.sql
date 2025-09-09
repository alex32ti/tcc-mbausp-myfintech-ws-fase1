-- Criação da tabela users (sistema de autenticação)
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('CLIENT', 'BACKOFFICE', 'ADMIN', 'MANAGER') NOT NULL DEFAULT 'CLIENT',
    type ENUM('CLIENT', 'STAFF') NOT NULL DEFAULT 'CLIENT',
    client_id BIGINT NULL,
    staff_id BIGINT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    last_login TIMESTAMP NULL,
    
    -- Foreign keys
    CONSTRAINT fk_users_client 
        FOREIGN KEY (client_id) REFERENCES client(id) ON DELETE SET NULL,
    CONSTRAINT fk_users_staff 
        FOREIGN KEY (staff_id) REFERENCES staff(id) ON DELETE SET NULL,
    
    -- Unique constraints
    CONSTRAINT uk_user_client UNIQUE (client_id),
    CONSTRAINT uk_user_staff UNIQUE (staff_id),
    
    -- Índices para performance
    INDEX idx_users_login (login),
    INDEX idx_users_role (role),
    INDEX idx_users_type (type),
    INDEX idx_users_active (active),
    INDEX idx_users_client (client_id),
    INDEX idx_users_staff (staff_id)
);

-- Comentários da tabela
ALTER TABLE users COMMENT = 'Tabela de usuários do sistema com autenticação e autorização';

-- Inserir dados de exemplo na tabela users
-- Senha para todos os usuários: 123456
INSERT INTO users (login, password, role, type, active, client_id, staff_id) VALUES
('63865881262', '$2a$12$nh/WFE2wQbGdmg745A2oTeE2tAQcv6sry/0EbfcUyLn/XivwCbvPq', 'CLIENT', 'CLIENT', TRUE, 1, NULL),
('55372415363', '$2a$12$nh/WFE2wQbGdmg745A2oTeE2tAQcv6sry/0EbfcUyLn/XivwCbvPq', 'CLIENT', 'CLIENT', TRUE, 2, NULL),
('95562715031', '$2a$12$nh/WFE2wQbGdmg745A2oTeE2tAQcv6sry/0EbfcUyLn/XivwCbvPq', 'CLIENT', 'CLIENT', TRUE, 3, NULL),
('pedro.oliveira@empresa.com', '$2a$12$nh/WFE2wQbGdmg745A2oTeE2tAQcv6sry/0EbfcUyLn/XivwCbvPq', 'ADMIN', 'STAFF', TRUE, NULL, 1),
('ana.costa@empresa.com', '$2a$12$nh/WFE2wQbGdmg745A2oTeE2tAQcv6sry/0EbfcUyLn/XivwCbvPq', 'BACKOFFICE', 'STAFF', TRUE, NULL, 2),
('carlos.pereira@email.com', '$2a$12$nh/WFE2wQbGdmg745A2oTeE2tAQcv6sry/0EbfcUyLn/XivwCbvPq', 'MANAGER', 'STAFF', TRUE, NULL, 3);
