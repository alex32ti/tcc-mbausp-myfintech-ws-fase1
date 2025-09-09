-- Criação da tabela client_approval
CREATE TABLE client_approval (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    credit_request_id BIGINT NOT NULL,
    approval_status ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    
    -- Checklist de concordância do cliente
    terms_conditions BOOLEAN NOT NULL DEFAULT FALSE,
    interest_rates BOOLEAN NOT NULL DEFAULT FALSE,
    payment_schedule BOOLEAN NOT NULL DEFAULT FALSE,
    penalties_fees BOOLEAN NOT NULL DEFAULT FALSE,
    right_withdrawal BOOLEAN NOT NULL DEFAULT FALSE,
    privacy_policy BOOLEAN NOT NULL DEFAULT FALSE,
    insurance_optional BOOLEAN NOT NULL DEFAULT FALSE,
    
    -- Comentários e aprovação/rejeição
    comments TEXT,
    client_approved_by VARCHAR(255),
    client_rejected_by VARCHAR(255),
    
    -- Timestamps
    client_approved_at TIMESTAMP NULL,
    client_rejected_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    -- Chave estrangeira
    CONSTRAINT fk_client_approval_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id),
    
    -- Constraint único para garantir que cada credit_request tenha apenas uma client_approval
    CONSTRAINT uk_client_approval_credit_request 
        UNIQUE (credit_request_id),
    
    -- Índices para melhorar performance das consultas
    INDEX idx_client_approval_credit_request_id (credit_request_id),
    INDEX idx_client_approval_status (approval_status),
    INDEX idx_client_approval_created_at (created_at)
);
