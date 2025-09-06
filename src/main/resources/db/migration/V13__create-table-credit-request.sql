-- Criação da tabela credit_request
CREATE TABLE credit_request (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assistance_id BIGINT NOT NULL,
    credit_line_id BIGINT NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'CREATED',
    amount DECIMAL(15,2) NOT NULL,
    grace_period INT,
    months INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_credit_request_assistance 
        FOREIGN KEY (assistance_id) REFERENCES assistence(id),
    CONSTRAINT fk_credit_request_credit_line 
        FOREIGN KEY (credit_line_id) REFERENCES credit_line(id)
);

-- Índices para melhorar performance das consultas
CREATE INDEX idx_credit_request_assistance_id ON credit_request(assistance_id);
CREATE INDEX idx_credit_request_status ON credit_request(status);
CREATE INDEX idx_credit_request_created_at ON credit_request(created_at);
