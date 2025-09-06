-- Criação da tabela business
CREATE TABLE business (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assistence_id BIGINT NOT NULL,
    activity_id INTEGER NOT NULL,
    structure_id INTEGER NOT NULL,
    feature VARCHAR(50) NOT NULL,
    acting_time VARCHAR(50) NOT NULL,
    activity_type VARCHAR(50) NOT NULL,
    income VARCHAR(50) NOT NULL,
    local VARCHAR(50) NOT NULL,
    administrative_controls VARCHAR(100) NOT NULL,
    business_plan TEXT,
    number_employees INTEGER,
    years_experience INTEGER,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_business_assistence 
        FOREIGN KEY (assistence_id) REFERENCES assistence(id) ON DELETE CASCADE,
    
    CONSTRAINT uk_business_assistence 
        UNIQUE (assistence_id),
    
    INDEX idx_business_assistence (assistence_id),
    INDEX idx_business_activity (activity_id),
    INDEX idx_business_structure (structure_id),
    INDEX idx_business_feature (feature),
    INDEX idx_business_activity_type (activity_type),
    INDEX idx_business_income (income),
    INDEX idx_business_created (created_at)
);
