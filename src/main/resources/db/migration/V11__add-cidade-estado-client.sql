-- Adiciona colunas cidade e estado na tabela client
ALTER TABLE client 
ADD COLUMN cidade VARCHAR(100) NOT NULL AFTER endereco,
ADD COLUMN estado VARCHAR(2) NOT NULL AFTER cidade;
