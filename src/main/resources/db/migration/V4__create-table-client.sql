-- Criação da tabela client (relacionamento com person + endereço)
CREATE TABLE client (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    person_id BIGINT NOT NULL,
    endereco VARCHAR(500) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    estado VARCHAR(2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_client_person 
        FOREIGN KEY (person_id) REFERENCES person(id) ON DELETE CASCADE,
    
    INDEX idx_client_person (person_id)
);

-- Inserir clientes de exemplo (João e Maria são clientes)
INSERT INTO client (person_id, endereco, cidade, estado) VALUES
(1, 'Rua das Flores, 123, São Paulo, SP', 'São Paulo', 'SP'),
(2, 'Av. Paulista, 456, São Paulo, SP', 'São Paulo', 'SP');

-- Carlos é tanto cliente quanto funcionário (mesma person, registros diferentes)
INSERT INTO client (person_id, endereco, cidade, estado) VALUES
(5, 'Rua do Comércio, 789, São Paulo, SP', 'Campinas', 'SP');
