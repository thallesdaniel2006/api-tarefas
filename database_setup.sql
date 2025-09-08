-- Script SQL para configuração do banco de dados
-- Desenvolvido por: THALLES DANIEL DE CARVALHO SOARES - RU: 4711386

-- Criar o banco de dados
CREATE DATABASE IF NOT EXISTS api_tarefas;

-- Usar o banco de dados
USE api_tarefas;

-- Criar a tabela de tarefas (será criada automaticamente pelo Hibernate, mas aqui está o script de referência)
CREATE TABLE IF NOT EXISTS tarefas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_entrega DATE,
    responsavel VARCHAR(255) NOT NULL
);

-- Inserir dados de exemplo
INSERT INTO tarefas (nome, data_entrega, responsavel) VALUES 
('Trabalho de Desenvolvimento Web Back-end - THALLES DANIEL DE CARVALHO SOARES', '2024-02-15', 'THALLES DANIEL DE CARVALHO SOARES - RU: 4711386'),
('Implementação de API RESTful', '2024-02-20', 'THALLES DANIEL DE CARVALHO SOARES - RU: 4711386'),
('Testes com Postman', '2024-02-25', 'THALLES DANIEL DE CARVALHO SOARES - RU: 4711386');

-- Verificar os dados inseridos
SELECT * FROM tarefas;
