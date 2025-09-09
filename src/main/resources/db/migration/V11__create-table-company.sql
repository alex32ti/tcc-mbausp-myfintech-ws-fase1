-- Criação da tabela company
CREATE TABLE company (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assistence_id BIGINT NOT NULL,
    document_number VARCHAR(18) NOT NULL,
    company_name VARCHAR(255) NOT NULL,
    fantasy_name VARCHAR(255) NOT NULL,
    opening_at VARCHAR(10) NOT NULL,
    activity_id INTEGER NOT NULL,
    structure_id INTEGER NOT NULL,
    
    -- Atributos da empresa
    phone_number1 VARCHAR(20) NOT NULL,
    phone_number2 VARCHAR(20),
    email VARCHAR(255) NOT NULL,
    description TEXT,
    has_employes ENUM('YES', 'NO') NOT NULL DEFAULT 'NO',
    feature VARCHAR(50) NOT NULL,
    acting_time VARCHAR(50) NOT NULL,
    activity_type VARCHAR(50) NOT NULL,
    income VARCHAR(50) NOT NULL,
    local VARCHAR(50) NOT NULL,
    administrative_controls VARCHAR(100) NOT NULL,
    business_plan TEXT,
    number_employees INTEGER,
    years_experience INTEGER,
    
    -- Endereço comercial
    comercial_zipcode VARCHAR(10) NOT NULL,
    comercial_street VARCHAR(255) NOT NULL,
    comercial_number VARCHAR(20) NOT NULL,
    comercial_complement VARCHAR(255),
    comercial_neighborhood VARCHAR(255) NOT NULL,
    comercial_city VARCHAR(255) NOT NULL,
    comercial_state VARCHAR(2) NOT NULL,
    comercial_residence_time_city VARCHAR(50),
    comercial_residence_time_property VARCHAR(50),
    comercial_situation VARCHAR(50),
    
    -- Endereço secundário (opcional)
    secondary_zipcode VARCHAR(10),
    secondary_street VARCHAR(255),
    secondary_number VARCHAR(20),
    secondary_complement VARCHAR(255),
    secondary_neighborhood VARCHAR(255),
    secondary_city VARCHAR(255),
    secondary_state VARCHAR(2),
    secondary_residence_time_city VARCHAR(50),
    secondary_residence_time_property VARCHAR(50),
    secondary_situation VARCHAR(50),
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_company_assistence 
        FOREIGN KEY (assistence_id) REFERENCES assistence(id) ON DELETE CASCADE,
    
    CONSTRAINT uk_company_assistence 
        UNIQUE (assistence_id),
    
    CONSTRAINT uk_company_document 
        UNIQUE (document_number),
    
    INDEX idx_company_assistence (assistence_id),
    INDEX idx_company_document (document_number),
    INDEX idx_company_activity (activity_id),
    INDEX idx_company_structure (structure_id),
    INDEX idx_company_feature (feature),
    INDEX idx_company_activity_type (activity_type),
    INDEX idx_company_income (income),
    INDEX idx_company_city (comercial_city),
    INDEX idx_company_state (comercial_state),
    INDEX idx_company_created (created_at)
);
