-- ============================================
-- PRUEBA DE CARGA - DATOS INICIALES
-- ============================================

-- 1. PAISES (Sin dependencias)
INSERT INTO paises (pais_nombre) VALUES 
('Colombia'),
('Argentina'),
('México'),
('Chile'),
('Perú');

-- 2. CIUDADES (Depende de paises)
INSERT INTO ciudades (ciud_nombre, ciud_pais_id) VALUES 
('Bogotá', 1),
('Medellín', 1),
('Buenos Aires', 2),
('Ciudad de México', 3),
('Santiago', 4);

-- 3. LOCALIZACIONES (Depende de ciudades)
INSERT INTO localizaciones (localiz_direccion, localiz_ciudad_id) VALUES 
('Carrera 7 #100-50, Piso 10', 1),
('Calle 50 #45-30, Centro', 2),
('Avenida 9 de Julio 1234', 3),
('Paseo de la Reforma 505', 4),
('Andrés Bello 2777, Piso 15', 5);

-- 4. DEPARTAMENTOS (Depende de localizaciones)
INSERT INTO departamentos (dpto_nombre, dpto_localiz_id) VALUES 
('Recursos Humanos', 1),
('Finanzas', 2),
('Operaciones', 3),
('Tecnología', 4),
('Ventas', 5);

-- 5. CARGOS (Sin dependencias)
INSERT INTO cargos (cargo_nombre, cargo_sueldo_minimo, cargo_sueldo_maximo) VALUES 
('Director General', 5000000, 8000000),
('Gerente de Área', 3000000, 5000000),
('Especialista', 2000000, 3500000),
('Técnico', 1500000, 2500000),
('Auxiliar', 1000000, 1500000);

-- 6. EMPLEADOS (Depende de cargos, departamentos y empleados)
INSERT INTO empleados (empl_primer_nombre, empl_segundo_nombre, empl_email, empl_fecha_nac, empl_sueldo, empl_comision, empl_cargo_id, empl_dpto_id, empl_gerente_id) VALUES 
('Carlos', 'García López', 'carlos.garcia@empresa.com', '1980-03-15', 6500000, 0, 1, 1, NULL),
('María', 'Rodríguez Pérez', 'maria.rodriguez@empresa.com', '1985-07-22', 4200000, 0, 2, 2, 1),
('Juan', 'Martínez Torres', 'juan.martinez@empresa.com', '1990-11-08', 2500000, 5, 3, 3, 2),
('Ana', 'Hernández Silva', 'ana.hernandez@empresa.com', '1992-05-30', 1800000, 0, 4, 4, 2),
('Pedro', 'López Vargas', 'pedro.lopez@empresa.com', '1995-09-12', 1200000, 0, 5, 5, 2);

-- 7. HISTORICO (Depende de cargos y departamentos)
INSERT INTO historico (emphist_fecha_retiro, emphist_cargo_id, emphist_dpto_id) VALUES 
('2023-01-15', 5, 1),
('2023-06-20', 4, 2),
('2024-02-28', 3, 3),
('2024-05-10', 5, 4),
('2024-08-30', 4, 5);
