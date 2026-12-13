CREATE DATABASE IF NOT EXISTS instituto CHARACTER SET utf8mb4;
USE instituto;

-- TABLA DE ESTUDIANTES
CREATE TABLE IF NOT EXISTS estudiantes (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL,
 apellido VARCHAR(100) NOT NULL,
 carrera VARCHAR(100) NOT NULL,
 edad INT NOT NULL,
 promedio DECIMAL(5,2) NOT NULL
);
-- Ejecutar una sola vez si desea datos de prueba:
INSERT INTO estudiantes (nombre, apellido, carrera, edad, promedio)
VALUES ('Ana','Lopez','Software',20,9.20), ('Luis','Perez','Redes',21,8.50);

-- TABLA DE ASIGNATURAS
CREATE TABLE IF NOT EXISTS asignaturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    creditos INT NOT NULL,
    horas INT NOT NULL
);

-- Ejecutar una sola vez si desea datos de prueba:
INSERT INTO asignaturas (codigo, nombre, creditos, horas)
VALUES
('POO01', 'Programación Orientada a Objetos', 4, 64),
('SO01', 'Sistemas Operativos', 3, 48),
('BD01', 'Bases de Datos', 4, 64),
('DM01', 'Desarrollo Móvil', 4, 64);

-- TABLA DE USUARIOS
CREATE TABLE IF NOT EXISTS usuarios (
 id INT AUTO_INCREMENT PRIMARY KEY,
 usuario VARCHAR(50) NOT NULL UNIQUE,
 contrasena VARCHAR(255) NOT NULL,
 perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
 estudiante_id INT UNIQUE,
 FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
 CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL)
 OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

-- Ejecutar una sola vez si desea datos de prueba:
INSERT INTO usuarios (usuario, contrasena, perfil, estudiante_id)
VALUES ('ana', SHA2('ana123',256), 'ESTUDIANTE', 1),
 ('luis', SHA2('luis123',256), 'ESTUDIANTE', 2),
 ('profesor', SHA2('profe123',256), 'PROFESOR', NULL);

-- TABLA DE NOTAS
CREATE TABLE IF NOT EXISTS notas (
 id INT AUTO_INCREMENT PRIMARY KEY,
 estudiante_id INT NOT NULL,
 asignatura_id INT NOT NULL,
 profesor_id INT NOT NULL,
 calificacion DECIMAL(4,2) NOT NULL,
 FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
 FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
 FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
 CHECK (calificacion BETWEEN 0 AND 10),
 UNIQUE (estudiante_id, asignatura_id)
);

SELECT * FROM estudiantes;
SELECT * FROM asignaturas;
SELECT * FROM usuarios;
SELECT * FROM notas;