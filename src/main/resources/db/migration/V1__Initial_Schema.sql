-- V1__Initial_Schema.sql

-- Creación de una tabla de ejemplo: Usuario
CREATE TABLE tasks (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, -- ¡CLAVE: MySQL usa AUTO_INCREMENT!
    title VARCHAR(255) NOT NULL,
    description TEXT,
    completed BOOLEAN NOT NULL DEFAULT FALSE
);