-- Criação da tabela assistence
CREATE TABLE assistence (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_id BIGINT NOT NULL,
    credit_line_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    grace_period INTEGER,
    months INTEGER NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'CREATED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_assistence_client 
        FOREIGN KEY (client_id) REFERENCES client(id) ON DELETE CASCADE,
    
    CONSTRAINT fk_assistence_credit_line 
        FOREIGN KEY (credit_line_id) REFERENCES credit_line(id) ON DELETE CASCADE,
    
    INDEX idx_assistence_client (client_id),
    INDEX idx_assistence_credit_line (credit_line_id),
    INDEX idx_assistence_status (status),
    INDEX idx_assistence_created (created_at)
);
