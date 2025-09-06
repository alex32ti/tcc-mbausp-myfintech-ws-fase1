-- Criação da tabela entrepreneur
CREATE TABLE entrepreneur (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    assistence_id BIGINT NOT NULL,
    document_number VARCHAR(14) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    phone_number_whatsapp VARCHAR(20) NOT NULL,
    birthday VARCHAR(10) NOT NULL,
    gender_id INTEGER NOT NULL,
    occupation_id INTEGER NOT NULL,
    material_status_id INTEGER NOT NULL,
    
    -- Atributos do empresário
    birthplace VARCHAR(255) NOT NULL,
    nationality VARCHAR(50) NOT NULL,
    father_name VARCHAR(255) NOT NULL,
    mother_name VARCHAR(255) NOT NULL,
    type_document VARCHAR(50) NOT NULL,
    rg VARCHAR(20) NOT NULL,
    issuing_agency_rg VARCHAR(20) NOT NULL,
    shipping_date VARCHAR(10) NOT NULL,
    experience_credit_operations VARCHAR(50) NOT NULL,
    number_of_dependents INTEGER NOT NULL,
    
    -- Campos condicionais para casados/união estável
    marriage_regime VARCHAR(50),
    spouse_name VARCHAR(255),
    spouse_document_number VARCHAR(14),
    spouse_phone_number VARCHAR(20),
    spouse_phone_number_whatsapp VARCHAR(20),
    spouse_gender_id INTEGER,
    spouse_rg VARCHAR(20),
    spouse_issuing_agency_rg VARCHAR(20),
    spouse_shipping_date VARCHAR(10),
    
    -- Endereço residencial
    address_zipcode VARCHAR(10) NOT NULL,
    address_street VARCHAR(255) NOT NULL,
    address_number VARCHAR(20) NOT NULL,
    address_complement VARCHAR(255),
    address_neighborhood VARCHAR(255) NOT NULL,
    address_city VARCHAR(255) NOT NULL,
    address_state VARCHAR(2) NOT NULL,
    address_residence_time_city VARCHAR(50),
    address_residence_time_property VARCHAR(50),
    address_situation VARCHAR(50),
    
    -- Endereço de correspondência (opcional)
    mailing_zipcode VARCHAR(10),
    mailing_street VARCHAR(255),
    mailing_number VARCHAR(20),
    mailing_complement VARCHAR(255),
    mailing_neighborhood VARCHAR(255),
    mailing_city VARCHAR(255),
    mailing_state VARCHAR(2),
    
    same_home_address BOOLEAN NOT NULL DEFAULT TRUE,
    
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_entrepreneur_assistence 
        FOREIGN KEY (assistence_id) REFERENCES assistence(id) ON DELETE CASCADE,
    
    CONSTRAINT uk_entrepreneur_assistence 
        UNIQUE (assistence_id),
        
    CONSTRAINT uk_entrepreneur_document 
        UNIQUE (document_number),
    
    INDEX idx_entrepreneur_assistence (assistence_id),
    INDEX idx_entrepreneur_document (document_number),
    INDEX idx_entrepreneur_name (name),
    INDEX idx_entrepreneur_email (email),
    INDEX idx_entrepreneur_gender (gender_id),
    INDEX idx_entrepreneur_occupation (occupation_id),
    INDEX idx_entrepreneur_material_status (material_status_id),
    INDEX idx_entrepreneur_city (address_city),
    INDEX idx_entrepreneur_state (address_state),
    INDEX idx_entrepreneur_created (created_at)
);
