-- Criação da tabela compliance_approval
CREATE TABLE compliance_approval (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    credit_request_id BIGINT NOT NULL,
    approval_status ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    
    -- Checklist de verificações
    document_verification BOOLEAN NOT NULL DEFAULT FALSE,
    credit_history BOOLEAN NOT NULL DEFAULT FALSE,
    income_verification BOOLEAN NOT NULL DEFAULT FALSE,
    fraud_check BOOLEAN NOT NULL DEFAULT FALSE,
    regulatory_compliance BOOLEAN NOT NULL DEFAULT FALSE,
    risk_assessment BOOLEAN NOT NULL DEFAULT FALSE,
    
    -- Comentários e aprovação/rejeição
    comments TEXT,
    approved_by VARCHAR(255),
    rejected_by VARCHAR(255),
    
    -- Timestamps
    approved_at TIMESTAMP NULL,
    rejected_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    -- Chave estrangeira
    CONSTRAINT fk_compliance_approval_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id),
    
    -- Constraint único para garantir que cada credit_request tenha apenas uma compliance_approval
    CONSTRAINT uk_compliance_approval_credit_request 
        UNIQUE (credit_request_id),
    
    -- Índices para melhorar performance das consultas
    INDEX idx_compliance_approval_credit_request_id (credit_request_id),
    INDEX idx_compliance_approval_status (approval_status),
    INDEX idx_compliance_approval_created_at (created_at)
);
