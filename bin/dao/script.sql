-- 1. Crear la base de datos
CREATE DATABASE administracion_db;
USE administracion_db;

-- 2. Modelo Relacional: Tabla de Departamentos (Entidad fuerte)
CREATE TABLE departamentos (
    id_departamento INT AUTO_INCREMENT PRIMARY KEY,
    nombre_area VARCHAR(100) NOT NULL
);

-- 3. Modelo Relacional: Tabla de Funcionarios (Entidad débil/relacionada)
CREATE TABLE funcionarios (
    id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
    documento VARCHAR(20) UNIQUE NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    id_departamento INT,
    salario DECIMAL(12,2),
    -- Relación: Un funcionario pertenece a un departamento
    FOREIGN KEY (id_departamento) REFERENCES departamentos(id_departamento) ON DELETE SET NULL
);

-- 4. Poblado de tablas (Datos iniciales)
INSERT INTO departamentos (nombre_area) VALUES 
('Oficina de Contratación'), 
('Secretaría de Planeación'), 
('Hacienda Municipal');

INSERT INTO funcionarios (documento, nombres, apellidos, id_departamento, salario) VALUES 
('1075001', 'Ana Maria', 'Perez', 1, 3500000.00),
('1075002', 'Luis Fernando', 'Gomez', 2, 2800000.00),
('1075003', 'Carlos Eduardo', 'Ramirez', 1, 4100000.00);