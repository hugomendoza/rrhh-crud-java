-- Active: 1780621898465@@127.0.0.1@3306@rrhh

-- Creación de la base de datos para el sistema de recursos humanos
CREATE DATABASE rrhh;

-- Tabla de países para almacenar información geográfica básica
CREATE TABLE paises (
  pais_id int AUTO_INCREMENT PRIMARY KEY,
  pais_nombre VARCHAR(50) NOT NULL
);

-- Tabla de ciudades con referencia al país al que pertenecen
CREATE TABLE ciudades (
  ciud_id int AUTO_INCREMENT PRIMARY KEY,
  ciud_nombre VARCHAR(50) NOT NULL,
  ciud_pais_id int NOT NULL,
  FOREIGN KEY (ciud_pais_id) REFERENCES paises(pais_id)
);

-- Tabla de localizaciones con dirección física y referencia a la ciudad
CREATE TABLE localizaciones (
  localiz_id int AUTO_INCREMENT PRIMARY KEY,
  localiz_direccion VARCHAR(100) NOT NULL,
  localiz_ciudad_id int NOT NULL,
  FOREIGN KEY (localiz_ciudad_id) REFERENCES ciudades(ciud_id)
);

-- Tabla de departamentos con ubicación física en la organización
CREATE TABLE departamentos (
  dpto_id int AUTO_INCREMENT PRIMARY KEY,
  dpto_nombre VARCHAR(50) NOT NULL,
  dpto_localiz_id int NOT NULL,
  FOREIGN KEY (dpto_localiz_id) REFERENCES localizaciones(localiz_id)
);

-- Tabla de cargos con rangos salariales definidos
CREATE TABLE cargos (
  cargo_id int AUTO_INCREMENT PRIMARY KEY,
  cargo_nombre VARCHAR(200) NOT NULL,
  cargo_sueldo_minimo DECIMAL(10, 2) NOT NULL,
  cargo_sueldo_maximo DECIMAL(10, 2) NOT NULL,
  -- El sueldo mínimo debe ser mayor que cero
  CHECK (cargo_sueldo_minimo > 0),
  -- El sueldo máximo debe ser al menos el sueldo mínimo
  CHECK (cargo_sueldo_maximo >= cargo_sueldo_minimo)
);

-- Tabla de empleados con datos personales, salariales y jerárquicos
CREATE TABLE empleados (
  empl_id int AUTO_INCREMENT PRIMARY KEY,
  empl_primer_nombre VARCHAR(100) NOT NULL,
  empl_segundo_nombre VARCHAR(100) NOT NULL,
  empl_email VARCHAR(100) NOT NULL,
  empl_fecha_nac DATE NOT NULL,
  empl_sueldo DECIMAL(10, 2) NOT NULL,
  empl_comision INT NOT NULL,
  empl_cargo_id INT NOT NULL,
  FOREIGN KEY (empl_cargo_id) REFERENCES cargos(cargo_id),
  empl_dpto_id INT NOT NULL,
  FOREIGN KEY (empl_dpto_id) REFERENCES departamentos(dpto_id),
  empl_gerente_id int,
  -- Referencia al empleado que es su gerente (autoreferencia)
  FOREIGN KEY (empl_gerente_id) REFERENCES empleados(empl_id)
);

-- Tabla de histórico para registrar empleados que han dejado la empresa
CREATE TABLE historico (
  emphist_id int AUTO_INCREMENT PRIMARY KEY,
  emphist_fecha_retiro DATE NOT NULL,
  emphist_cargo_id INT NOT NULL,
  FOREIGN KEY (emphist_cargo_id) REFERENCES cargos(cargo_id),
  emphist_dpto_id INT NOT NULL,
  FOREIGN KEY (emphist_dpto_id) REFERENCES departamentos(dpto_id)
);
