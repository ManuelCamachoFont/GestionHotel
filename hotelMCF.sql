-- Base de datos hotelMCF (Manuel Camacho Font)

-- 1. Creación de la base de datos
DROP DATABASE IF EXISTS hotelMCF;
CREATE DATABASE hotelMCF CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish2_ci;
USE hotelMCF;
-- 2. Tabla clienteMCF:
CREATE TABLE clienteMCF
(
	idCliente INT          NOT NULL AUTO_INCREMENT,
	nombre    VARCHAR(45)  NOT NULL,
	apellidos VARCHAR(100) NOT NULL,
	email     VARCHAR(100) NOT NULL,
	dni       VARCHAR(9)   NOT NULL,
	clave     VARCHAR(45)  NOT NULL,
	PRIMARY KEY (idCliente)
);

-- 3. Usuario
DROP USER IF EXISTS 'adminHotelMCF'@'localhost';
CREATE USER 'adminHotelMCF'@'localhost' IDENTIFIED BY 'Studium2025';
GRANT ALL PRIVILEGES ON hotelMCF.* TO 'adminHotelMCF'@'localhost';
FLUSH PRIVILEGES;
