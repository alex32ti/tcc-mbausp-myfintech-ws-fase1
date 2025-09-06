-- Atualizar tabela users para incluir relacionamentos com Client e Staff

-- Adicionar colunas para relacionamentos
ALTER TABLE users 
ADD COLUMN client_id BIGINT,
ADD COLUMN staff_id BIGINT;

-- Adicionar constraints de chave estrangeira
ALTER TABLE users 
ADD CONSTRAINT fk_users_client 
    FOREIGN KEY (client_id) REFERENCES client(id) ON DELETE SET NULL;

ALTER TABLE users 
ADD CONSTRAINT fk_users_staff 
    FOREIGN KEY (staff_id) REFERENCES staff(id) ON DELETE SET NULL;

-- Adicionar constraints para garantir que apenas um dos relacionamentos exista
ALTER TABLE users 
ADD CONSTRAINT chk_user_relationship 
    CHECK ((type = 'CLIENT' AND client_id IS NOT NULL AND staff_id IS NULL) OR 
           (type = 'STAFF' AND staff_id IS NOT NULL AND client_id IS NULL));

-- Adicionar constraint única para evitar duplicação
-- Um Client pode ter apenas um User
ALTER TABLE users 
ADD CONSTRAINT uk_users_client_id 
    UNIQUE (client_id);

-- Um Staff pode ter apenas um User  
ALTER TABLE users 
ADD CONSTRAINT uk_users_staff_id 
    UNIQUE (staff_id);

-- Índices para performance
CREATE INDEX idx_users_client_id ON users(client_id);
CREATE INDEX idx_users_staff_id ON users(staff_id);

