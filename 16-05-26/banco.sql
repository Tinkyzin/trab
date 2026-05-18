-- ============================================================
--  Projeto: Cadastro de Clientes
--  Banco:   MySQL
-- ============================================================

CREATE DATABASE IF NOT EXISTS cadastro_clientes
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE cadastro_clientes;

-- Tabela principal de clientes
CREATE TABLE IF NOT EXISTS clientes (
    id         INT          AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    email      VARCHAR(150) NOT NULL UNIQUE,
    telefone   VARCHAR(20),
    cpf        CHAR(11)     NOT NULL UNIQUE,
    endereco   VARCHAR(255),
    cidade     VARCHAR(100),
    uf         CHAR(2),
    created_at DATETIME     DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Dados de exemplo
INSERT INTO clientes (nome, email, telefone, cpf, endereco, cidade, uf) VALUES
  ('Ana Lima',      'ana.lima@email.com',      '31999990001', '12345678901', 'Rua das Flores, 10',   'Belo Horizonte', 'MG'),
  ('Carlos Souza',  'carlos.souza@email.com',  '31999990002', '98765432100', 'Av. Brasil, 200',      'Santa Luzia',    'MG'),
  ('Mariana Costa', 'mariana.costa@email.com', '31999990003', '11122233344', 'Rua Ipiranga, 55',     'Contagem',       'MG');
