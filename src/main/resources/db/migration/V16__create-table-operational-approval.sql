-- Criação da tabela operational_approval
CREATE TABLE operational_approval (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    credit_request_id BIGINT NOT NULL,
    approval_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    
    -- Dados financeiros calculados
    loan_amount DECIMAL(15,2),
    number_of_installments INT,
    monthly_installment DECIMAL(15,2),
    total_interest DECIMAL(15,2),
    total_amount DECIMAL(15,2),
    interest_rate DECIMAL(5,4),
    
    -- Dados operacionais validados
    cash_flow_analysis BOOLEAN NOT NULL DEFAULT FALSE,
    repayment_capacity BOOLEAN NOT NULL DEFAULT FALSE,
    collateral_valuation BOOLEAN NOT NULL DEFAULT FALSE,
    operational_risk BOOLEAN NOT NULL DEFAULT FALSE,
    liquidity_analysis BOOLEAN NOT NULL DEFAULT FALSE,
    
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
    CONSTRAINT fk_operational_approval_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id),
    
    -- Constraint para garantir que apenas um status seja válido
    CONSTRAINT chk_operational_approval_status 
        CHECK (approval_status IN ('PENDING', 'APPROVED', 'REJECTED'))
);

-- Índices para melhorar performance das consultas
CREATE INDEX idx_operational_approval_credit_request_id ON operational_approval(credit_request_id);
CREATE INDEX idx_operational_approval_status ON operational_approval(approval_status);
CREATE INDEX idx_operational_approval_created_at ON operational_approval(created_at);

-- Índice único para garantir que cada credit_request tenha apenas uma operational_approval
CREATE UNIQUE INDEX uk_operational_approval_credit_request ON operational_approval(credit_request_id);
