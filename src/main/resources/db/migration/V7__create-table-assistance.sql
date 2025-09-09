-- Criação da tabela assistence
CREATE TABLE assistence (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_id BIGINT NOT NULL,
    credit_line_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    grace_period INTEGER,
    months INTEGER NOT NULL,
    status ENUM('CREATED', 'IN_PROGRESS', 'PENDING', 'APPROVED', 'CONVERTED', 'REJECTED', 'NOT_INTERESTED', 'CANCELED') NOT NULL DEFAULT 'CREATED',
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

-- Inserir assistências de exemplo para os clientes
-- 10 assistências para o cliente 1 (João Silva - CPF: 63865881262)
INSERT INTO assistence (client_id, credit_line_id, amount, grace_period, months, status) VALUES
(1, 1, 5000.00, 2, 12, 'CREATED'),
(1, 6, 60000.00, 6, 18, 'PENDING'),
(1, 7, 75000.00, 3, 12, 'REJECTED'),
(1, 1, 2500.00, 1, 6, 'CREATED'),
(1, 3, 30000.00, 6, 42, 'PENDING');

-- 10 assistências para o cliente 2 (Maria Santos - CPF: 55372415363)
INSERT INTO assistence (client_id, credit_line_id, amount, grace_period, months, status) VALUES
(2, 1, 7500.00, 3, 12, 'APPROVED'),
(2, 2, 180000.00, 12, 30, 'CREATED'),
(2, 3, 40000.00, 6, 48, 'PENDING'),
(2, 4, 4500.00, 18, 60, 'APPROVED'),
(2, 5, 6500.00, 36, 72, 'REJECTED'),
(2, 6, 85000.00, 12, 24, 'CREATED'),
(2, 7, 90000.00, 6, 18, 'PENDING'),
(2, 1, 3500.00, 2, 9, 'APPROVED'),
(2, 2, 250000.00, 6, 24, 'CREATED'),
(2, 3, 35000.00, 9, 36, 'PENDING');

-- 10 assistências para o cliente 3 (Carlos Pereira - CPF: 95562715031)
INSERT INTO assistence (client_id, credit_line_id, amount, grace_period, months, status) VALUES
(3, 1, 4000.00, 1, 12, 'CREATED'),
(3, 2, 120000.00, 3, 18, 'APPROVED'),
(3, 3, 20000.00, 6, 24, 'PENDING'),
(3, 4, 2000.00, 12, 36, 'REJECTED'),
(3, 5, 9500.00, 48, 72, 'CREATED'),
(3, 6, 70000.00, 9, 12, 'APPROVED'),
(3, 7, 80000.00, 6, 15, 'PENDING'),
(3, 1, 6000.00, 2, 10, 'CREATED'),
(3, 2, 300000.00, 12, 36, 'APPROVED'),
(3, 3, 45000.00, 12, 48, 'PENDING');
