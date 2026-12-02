-- Script de base de datos: Uniko - Blusas a medida
CREATE DATABASE IF NOT EXISTS uniko_db CHARACTER SET utf8mb4;
USE uniko_db;

CREATE TABLE IF NOT EXISTS cliente (
    id_cliente   INT AUTO_INCREMENT PRIMARY KEY,
    nombre       VARCHAR(60) NOT NULL,
    apellido     VARCHAR(60) NOT NULL,
    telefono     VARCHAR(15),
    correo       VARCHAR(80),
    busto        DECIMAL(5,1),
    cintura      DECIMAL(5,1),
    cadera       DECIMAL(5,1),
    largo_blusa  DECIMAL(5,1),
    ancho_hombro DECIMAL(5,1),
    largo_manga  DECIMAL(5,1)
);

-- Datos de prueba (opcional)
INSERT INTO cliente (nombre, apellido, telefono, correo, busto, cintura, cadera, largo_blusa, ancho_hombro, largo_manga)
VALUES ('Laura', 'Gómez', '3001234567', 'laura@correo.com', 90.0, 70.0, 96.0, 60.0, 38.0, 58.0);
