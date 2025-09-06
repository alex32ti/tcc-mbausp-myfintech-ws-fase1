-- Criação da tabela client (relacionamento com person + endereço)
CREATE TABLE client (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    person_id BIGINT NOT NULL,
    endereco VARCHAR(500) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_client_person 
        FOREIGN KEY (person_id) REFERENCES person(id) ON DELETE CASCADE,
    
    INDEX idx_client_person (person_id)
);
