-- Criação da tabela approved_installments para armazenar as parcelas aprovadas
-- relacionadas a um CreditRequest após a aprovação operacional

CREATE TABLE approved_installments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    credit_request_id BIGINT NOT NULL,
    installment_number INT NOT NULL,
    installment_order INT NOT NULL,
    due_date DATE NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    principal DECIMAL(15,2) NOT NULL,
    interest DECIMAL(15,2) NOT NULL,
    outstanding_balance DECIMAL(15,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_approved_installments_credit_request 
        FOREIGN KEY (credit_request_id) REFERENCES credit_request(id) ON DELETE CASCADE,
    
    INDEX idx_approved_installments_credit_request (credit_request_id),
    INDEX idx_approved_installments_number (credit_request_id, installment_number),
    INDEX idx_approved_installments_due_date (due_date)
);

-- Comentários para documentação
ALTER TABLE approved_installments 
    COMMENT = 'Tabela para armazenar as parcelas aprovadas de um empréstimo após aprovação operacional';

ALTER TABLE approved_installments 
    MODIFY COLUMN installment_number INT NOT NULL COMMENT 'Número da parcela (1, 2, 3, etc.)';

ALTER TABLE approved_installments 
    MODIFY COLUMN installment_order INT NOT NULL COMMENT 'Ordem da parcela incluindo período de carência';

ALTER TABLE approved_installments 
    MODIFY COLUMN due_date DATE NOT NULL COMMENT 'Data de vencimento da parcela';

ALTER TABLE approved_installments 
    MODIFY COLUMN amount DECIMAL(15,2) NOT NULL COMMENT 'Valor total da parcela';

ALTER TABLE approved_installments 
    MODIFY COLUMN principal DECIMAL(15,2) NOT NULL COMMENT 'Valor principal (amortização)';

ALTER TABLE approved_installments 
    MODIFY COLUMN interest DECIMAL(15,2) NOT NULL COMMENT 'Valor dos juros';

ALTER TABLE approved_installments 
    MODIFY COLUMN outstanding_balance DECIMAL(15,2) NOT NULL COMMENT 'Saldo devedor após esta parcela';
