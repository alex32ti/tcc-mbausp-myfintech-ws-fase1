-- Criação da tabela staff (relacionamento com person + matrícula)
CREATE TABLE staff (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    person_id BIGINT NOT NULL,
    matricula VARCHAR(20) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_staff_person 
        FOREIGN KEY (person_id) REFERENCES person(id) ON DELETE CASCADE,
    
    INDEX idx_staff_person (person_id),
    INDEX idx_staff_matricula (matricula)
);

-- Inserir funcionários de exemplo (Pedro e Ana são funcionários)
INSERT INTO staff (person_id, matricula) VALUES
(3, 'FUNC001'),
(4, 'FUNC002');

-- Carlos é tanto cliente quanto funcionário
INSERT INTO staff (person_id, matricula) VALUES
(5, 'FUNC003');
