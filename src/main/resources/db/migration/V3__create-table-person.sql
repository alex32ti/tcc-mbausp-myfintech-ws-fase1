-- Criação da tabela person (entidade independente)
CREATE TABLE person (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255),
    phone_number VARCHAR(20),
    document_number VARCHAR(14),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_person_email (email),
    INDEX idx_person_name (name),
    INDEX idx_person_document (document_number)
);

-- Inserir pessoas de exemplo
INSERT INTO person (name, email, phone_number, document_number) VALUES
('João Silva', 'joao.silva@email.com', '11999999999', '63865881262'),
('Maria Santos', 'maria.santos@email.com', '11888888888', '55372415363'),
('Pedro Oliveira', 'pedro.oliveira@empresa.com', '11777777777', '81652963375'),
('Ana Costa', 'ana.costa@empresa.com', '11666666666', '44433322211'),
('Carlos Pereira', 'carlos.pereira@email.com', '11555555555', '95562715031');