-- ============================================================
-- Projeto Carros API — script de criação do banco local
-- PostgreSQL (tarefa 2 do Trello: configurar PostgreSQL e criar banco)
-- Execute como administrador/superusuário:
--   psql -U postgres -f db/init.sql
-- A tabela "carros" é criada automaticamente pelo Hibernate
-- (spring.jpa.hibernate.ddl-auto=update) na primeira execução.
-- ============================================================

CREATE DATABASE carros_db;

-- (Opcional) usuário dedicado para a aplicação:
-- CREATE USER carros_user WITH PASSWORD 'postgres';
-- GRANT ALL PRIVILEGES ON DATABASE carros_db TO carros_user;
