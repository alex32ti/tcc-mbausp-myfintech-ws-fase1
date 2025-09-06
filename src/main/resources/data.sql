-- Dados de exemplo para a nova estrutura com relacionamentos

-- Inserir pessoas na tabela person
INSERT INTO person (name, email, phone_number, document_number) VALUES
('João Silva', 'joao.silva@email.com', '11999999999', '63865881262'),
('Maria Santos', 'maria.santos@email.com', '11888888888', '55372415363'),
('Pedro Oliveira', 'pedro.oliveira@empresa.com', '11777777777', '81652963375'),
('Ana Costa', 'ana.costa@empresa.com', '11666666666', '44433322211'),
('Carlos Pereira', 'carlos.pereira@email.com', '11555555555', '95562715031');

-- Inserir clientes (João e Maria são clientes)
INSERT INTO client (person_id, endereco, cidade, estado) VALUES
(1, 'Rua das Flores, 123, São Paulo, SP', 'São Paulo', 'SP'),
(2, 'Av. Paulista, 456, São Paulo, SP', 'São Paulo', 'SP');

-- Inserir funcionários (Pedro e Ana são funcionários)
INSERT INTO staff (person_id, matricula) VALUES
(3, 'FUNC001'),
(4, 'FUNC002');

-- Carlos é tanto cliente quanto funcionário (mesma person, registros diferentes)
INSERT INTO client (person_id, endereco, cidade, estado) VALUES
(5, 'Rua do Comércio, 789, São Paulo, SP', 'Campinas', 'SP');

INSERT INTO staff (person_id, matricula) VALUES
(5, 'FUNC003');

-- Inserir dados na tabela users
INSERT INTO users (login, password, role, type, active, client_id, staff_id) VALUES
('63865881262', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'CLIENT', 'CLIENT', TRUE, 1, NULL),
('55372415363', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'CLIENT', 'CLIENT', TRUE, 2, NULL),
('95562715031', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'CLIENT', 'CLIENT', TRUE, 3, null);
('pedro.oliveira@empresa.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN', 'STAFF', TRUE, NULL, 1),
('ana.costa@empresa.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'BACKOFFICE', 'STAFF', TRUE, NULL, 2),
('carlos.pereira@email.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'MANAGER', 'STAFF', TRUE, NULL, 3);



-- Senha para todos os usuários: 123456

-- Inserir assistências para os clientes
-- 10 assistências para o cliente 1 (João Silva - CPF: 63865881262)
INSERT INTO assistence (client_id, credit_line_id, amount, grace_period, months, status) VALUES
(1, 1, 5000.00, 2, 12, 'CREATED'),
(1, 2, 150000.00, 6, 24, 'APPROVED'),
(1, 3, 25000.00, 3, 36, 'PENDING'),
(1, 4, 3000.00, 12, 48, 'CREATED'),
(1, 5, 8000.00, 24, 60, 'APPROVED'),
(1, 6, 60000.00, 6, 18, 'PENDING'),
(1, 7, 75000.00, 3, 12, 'REJECTED'),
(1, 1, 2500.00, 1, 6, 'CREATED'),
(1, 2, 200000.00, 12, 36, 'APPROVED'),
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