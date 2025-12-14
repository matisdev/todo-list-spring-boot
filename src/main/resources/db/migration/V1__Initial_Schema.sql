-- V1__Initial_Schema.sql

-- Creación de una tabla de ejemplo: Usuario
CREATE TABLE app_user (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW()
);

-- Inserción de un registro inicial (opcional)
INSERT INTO app_user (username, email) VALUES ('admin', 'admin@example.com');