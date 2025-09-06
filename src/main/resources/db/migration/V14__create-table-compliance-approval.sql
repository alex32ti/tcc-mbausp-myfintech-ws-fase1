-- Criação da tabela compliance_approval
CREATE TABLE compliance_approval (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    credit_request_id BIGINT NOT NULL,
    approval_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    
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
    
    -- Constraint para garantir que apenas um status seja válido
    CONSTRAINT chk_approval_status 
        CHECK (approval_status IN ('PENDING', 'APPROVED', 'REJECTED'))
);

-- Índices para melhorar performance das consultas
CREATE INDEX idx_compliance_approval_credit_request_id ON compliance_approval(credit_request_id);
CREATE INDEX idx_compliance_approval_status ON compliance_approval(approval_status);
CREATE INDEX idx_compliance_approval_created_at ON compliance_approval(created_at);

-- Índice único para garantir que cada credit_request tenha apenas uma compliance_approval
CREATE UNIQUE INDEX uk_compliance_approval_credit_request ON compliance_approval(credit_request_id);
