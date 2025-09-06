-- Script SQL para criação das tabelas OperationalApproval e ClientApproval

-- Tabela para Aprovação Operacional
CREATE TABLE operational_approval (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    credit_request_id BIGINT NOT NULL,
    approval_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    
    -- Dados financeiros calculados
    loan_amount DECIMAL(15,2),
    number_of_installments INTEGER,
    monthly_installment DECIMAL(15,2),
    total_interest DECIMAL(15,2),
    total_amount DECIMAL(15,2),
    interest_rate DECIMAL(5,2),
    
    -- Checklist operacional
    cash_flow_analysis BOOLEAN DEFAULT FALSE,
    repayment_capacity BOOLEAN DEFAULT FALSE,
    collateral_valuation BOOLEAN DEFAULT FALSE,
    operational_risk BOOLEAN DEFAULT FALSE,
    liquidity_analysis BOOLEAN DEFAULT FALSE,
    
    comments TEXT,
    approved_by VARCHAR(255),
    rejected_by VARCHAR(255),
    approved_at TIMESTAMP NULL,
    rejected_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    -- Constraints
    CONSTRAINT fk_operational_approval_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id),
    CONSTRAINT ck_operational_approval_status 
        CHECK (approval_status IN ('PENDING', 'APPROVED', 'REJECTED')),
    CONSTRAINT uk_operational_approval_credit_request 
        UNIQUE (credit_request_id)
);

-- Tabela para Aprovação do Cliente
CREATE TABLE client_approval (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    credit_request_id BIGINT NOT NULL,
    approval_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    
    -- Checklist de concordância do cliente
    terms_conditions BOOLEAN DEFAULT FALSE,
    interest_rates BOOLEAN DEFAULT FALSE,
    payment_schedule BOOLEAN DEFAULT FALSE,
    penalties_fees BOOLEAN DEFAULT FALSE,
    right_withdrawal BOOLEAN DEFAULT FALSE,
    privacy_policy BOOLEAN DEFAULT FALSE,
    insurance_optional BOOLEAN DEFAULT FALSE,
    
    comments TEXT,
    client_approved_by VARCHAR(255),
    client_rejected_by VARCHAR(255),
    client_approved_at TIMESTAMP NULL,
    client_rejected_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    -- Constraints
    CONSTRAINT fk_client_approval_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id),
    CONSTRAINT ck_client_approval_status 
        CHECK (approval_status IN ('PENDING', 'APPROVED', 'REJECTED')),
    CONSTRAINT uk_client_approval_credit_request 
        UNIQUE (credit_request_id)
);

-- Índices para melhor performance
CREATE INDEX idx_operational_approval_status ON operational_approval(approval_status);
CREATE INDEX idx_operational_approval_created_at ON operational_approval(created_at);
CREATE INDEX idx_client_approval_status ON client_approval(approval_status);
CREATE INDEX idx_client_approval_created_at ON client_approval(created_at);

-- Comentários nas tabelas
ALTER TABLE operational_approval 
COMMENT = 'Tabela para armazenar as aprovações operacionais dos empréstimos';

ALTER TABLE client_approval 
COMMENT = 'Tabela para armazenar as aprovações e concordâncias dos clientes';
