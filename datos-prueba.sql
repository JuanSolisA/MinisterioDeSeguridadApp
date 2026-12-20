-- Datos de prueba para ministerio_seguridad (MySQL / MariaDB de XAMPP).
-- Vacía todas las tablas y carga datos nuevos.
-- Primero hay que levantar el backend una vez, para que Hibernate cree las tablas.
-- Uso: phpMyAdmin > base ministerio_seguridad > Importar > este archivo.
-- Usuarios: admin / admin123, investigador1 / investigador123, vigilante1 / vigilante123
-- (las contraseñas van encriptadas con BCrypt, igual que las guarda la aplicación)

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE caso;
TRUNCATE TABLE asalto;
TRUNCATE TABLE contratacion;
TRUNCATE TABLE usuario;
TRUNCATE TABLE persona_detenida;
TRUNCATE TABLE banda;
TRUNCATE TABLE sucursal;
TRUNCATE TABLE entidad;
TRUNCATE TABLE vigilante;
TRUNCATE TABLE juez;
SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO entidad (id, codigo, domicilio_central) VALUES
  (1, 'BNA', 'Bartolomé Mitre 326, CABA'),
  (2, 'GAL', 'Tte. Gral. Perón 430, CABA'),
  (3, 'PRO', 'Reconquista 330, CABA');

INSERT INTO sucursal (id, codigo, domicilio, cantidad_empleados, entidad_id) VALUES
  (1, 'BNA-01', 'Av. Corrientes 1200', 25, 1),
  (2, 'BNA-02', 'Av. Rivadavia 5000', 18, 1),
  (3, 'GAL-01', 'Av. Santa Fe 2100', 30, 2),
  (4, 'GAL-02', 'Av. Cabildo 1800', 12, 2),
  (5, 'PRO-01', 'Av. Belgrano 900', 20, 3);

INSERT INTO vigilante (id, codigo, edad) VALUES
  (1, 'V-01', 35),
  (2, 'V-02', 42),
  (3, 'V-03', 28),
  (4, 'V-04', 51);

-- Un vigilante puede ser contratado por distintas sucursales y entidades en distintas fechas
INSERT INTO contratacion (id, vigilante_id, sucursal_id, fecha, con_arma) VALUES
  (1, 1, 1, '2026-11-02', 1),
  (2, 1, 3, '2026-11-09', 0),
  (3, 2, 2, '2026-11-02', 1),
  (4, 3, 4, '2026-11-15', 0),
  (5, 4, 5, '2026-12-01', 1);

INSERT INTO banda (id, numero, cantidad_miembros) VALUES
  (1, 1, 4),
  (2, 2, 3);

-- banda_id NULL = la persona no pertenece a ninguna banda
INSERT INTO persona_detenida (id, codigo, nombre_completo, banda_id) VALUES
  (1, 'P-01', 'Carlos Gómez', 1),
  (2, 'P-02', 'Lucía Fernández', 1),
  (3, 'P-03', 'Martín Ruiz', 2),
  (4, 'P-04', 'Sofía Herrera', NULL);

INSERT INTO juez (id, clave_interna, nombre, anios_servicio) VALUES
  (1, 'J-01', 'Ana Perez', 12),
  (2, 'J-02', 'Roberto Díaz', 20),
  (3, 'J-03', 'Marta Sánchez', 7);

INSERT INTO asalto (id, persona_id, sucursal_id, fecha) VALUES
  (1, 1, 1, '2026-10-05'),
  (2, 2, 1, '2026-10-05'),
  (3, 1, 3, '2026-11-20'),
  (4, 4, 5, '2026-12-03');

-- Cada asalto tiene como máximo un caso; el asalto 4 todavía no tiene juez asignado
INSERT INTO caso (id, asalto_id, juez_id, condenado, meses_condena) VALUES
  (1, 1, 1, 1, 24),
  (2, 2, 2, 0, 0),
  (3, 3, 3, 1, 36);

-- tipo = rol del usuario (herencia SINGLE_TABLE: una sola tabla para los tres tipos)
INSERT INTO usuario (id, tipo, nombre_usuario, password, vigilante_id) VALUES
  (1, 'ADMINISTRADOR', 'admin',         '$2a$10$H9zoX2SlWziB1qLkgyZFJeOKFraP/1dfjuhF8wo7P8h6j7qmxWmwe', NULL),
  (2, 'INVESTIGADOR',  'investigador1', '$2a$10$q8yOndjfKJlnc7jHXOUK1egpqrkyvVkCnpT8y5sua4LZIQ5JL37Au', NULL),
  (3, 'VIGILANTE',     'vigilante1',    '$2a$10$kZ6jU5LYTynZXfho2Egwluz1YeoK9DojSgxsRIAfs8y3F8eA.2PP.', 1);
