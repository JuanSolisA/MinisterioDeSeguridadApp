-- Datos de prueba para la demo. Correr en phpMyAdmin > base ministerio_seguridad > pestaña SQL.
-- Requisito: haber levantado el backend al menos una vez (crea las tablas y el usuario admin).
-- Se puede correr más de una vez: lo que ya existe no se duplica.
-- Contraseña de todos los usuarios nuevos: clave123

SET NAMES utf8mb4;

-- Entidades
INSERT IGNORE INTO entidad (codigo, domicilio_central) VALUES
 ('BNA',     'Bartolomé Mitre 326, CABA'),
 ('GALICIA', 'Tte. Gral. Perón 430, CABA'),
 ('SANTAND', 'Av. Juan de Garay 151, CABA');

-- Sucursales
INSERT IGNORE INTO sucursal (codigo, domicilio, cantidad_empleados, entidad_id)
SELECT s.codigo, s.domicilio, s.empleados, e.id FROM (
  SELECT 'BNA-001' codigo, 'Av. Rivadavia 5000' domicilio, 25 empleados, 'BNA' ent UNION ALL
  SELECT 'BNA-002', 'Av. Cabildo 2100', 18, 'BNA' UNION ALL
  SELECT 'BNA-003', 'Av. Corrientes 3500', 30, 'BNA' UNION ALL
  SELECT 'GAL-001', 'Av. Santa Fe 1800', 22, 'GALICIA' UNION ALL
  SELECT 'GAL-002', 'Av. Belgrano 900', 15, 'GALICIA' UNION ALL
  SELECT 'SAN-001', 'Av. Callao 650', 20, 'SANTAND' UNION ALL
  SELECT 'SAN-002', 'Av. Pueyrredón 1200', 12, 'SANTAND'
) s JOIN entidad e ON e.codigo = s.ent;

-- Vigilantes
INSERT IGNORE INTO vigilante (codigo, edad) VALUES
 ('V-001', 35), ('V-002', 42), ('V-003', 28), ('V-004', 51), ('V-005', 30);

-- Contrataciones (un mismo vigilante en varias sucursales, distintas fechas)
INSERT INTO contratacion (vigilante_id, sucursal_id, fecha, con_arma)
SELECT v.id, s.id, c.fecha, c.arma FROM (
  SELECT 'V-001' vig, 'BNA-001' suc, DATE '2026-03-02' fecha, 1 arma UNION ALL
  SELECT 'V-001', 'GAL-001', DATE '2026-03-09', 0 UNION ALL
  SELECT 'V-001', 'SAN-002', DATE '2026-04-15', 1 UNION ALL
  SELECT 'V-002', 'BNA-002', DATE '2026-05-04', 1 UNION ALL
  SELECT 'V-002', 'BNA-003', DATE '2026-05-05', 1 UNION ALL
  SELECT 'V-003', 'GAL-002', DATE '2026-06-10', 0 UNION ALL
  SELECT 'V-004', 'SAN-001', DATE '2026-07-01', 1 UNION ALL
  SELECT 'V-005', 'BNA-001', DATE '2026-08-20', 0
) c
JOIN vigilante v ON v.codigo = c.vig
JOIN sucursal s ON s.codigo = c.suc
WHERE NOT EXISTS (SELECT 1 FROM contratacion x WHERE x.vigilante_id = v.id AND x.sucursal_id = s.id AND x.fecha = c.fecha);

-- Bandas
INSERT IGNORE INTO banda (numero, cantidad_miembros) VALUES (1, 4), (2, 3), (3, 6);

-- Personas detenidas (algunas sin banda)
INSERT IGNORE INTO persona_detenida (codigo, nombre_completo, banda_id)
SELECT p.codigo, p.nombre, b.id FROM (
  SELECT 'P-001' codigo, 'Carlos Gómez' nombre, 1 banda UNION ALL
  SELECT 'P-002', 'Miguel Fernández', 1 UNION ALL
  SELECT 'P-003', 'Lucía Martínez', 2 UNION ALL
  SELECT 'P-004', 'Jorge Ramírez', NULL UNION ALL
  SELECT 'P-005', 'Diego Sosa', 3 UNION ALL
  SELECT 'P-006', 'Pablo Herrera', NULL
) p LEFT JOIN banda b ON b.numero = p.banda;

-- Jueces (si J-01 ya existe, se respeta)
INSERT IGNORE INTO juez (clave_interna, nombre, anios_servicio) VALUES
 ('J-01', 'Ana Perez', 12),
 ('J-02', 'Roberto Díaz', 20),
 ('J-03', 'Marta Suárez', 7);

-- Asaltos (una persona asalta varias sucursales; una sucursal es asaltada por varias personas)
INSERT INTO asalto (persona_id, sucursal_id, fecha)
SELECT p.id, s.id, a.fecha FROM (
  SELECT 'P-001' per, 'BNA-001' suc, DATE '2026-02-14' fecha UNION ALL
  SELECT 'P-002', 'BNA-001', DATE '2026-02-14' UNION ALL
  SELECT 'P-001', 'GAL-002', DATE '2026-06-03' UNION ALL
  SELECT 'P-003', 'SAN-001', DATE '2026-07-22' UNION ALL
  SELECT 'P-004', 'BNA-003', DATE '2026-09-05' UNION ALL
  SELECT 'P-005', 'GAL-001', DATE '2026-10-11'
) a
JOIN persona_detenida p ON p.codigo = a.per
JOIN sucursal s ON s.codigo = a.suc
WHERE NOT EXISTS (SELECT 1 FROM asalto x WHERE x.persona_id = p.id AND x.sucursal_id = s.id AND x.fecha = a.fecha);

-- Casos judiciales (P-001 tiene dos delitos con jueces distintos)
INSERT IGNORE INTO caso (asalto_id, juez_id, condenado, meses_condena)
SELECT a.id, j.id, c.condenado, c.meses FROM (
  SELECT 'P-001' per, DATE '2026-02-14' fecha, 'J-01' juez, 1 condenado, 48 meses UNION ALL
  SELECT 'P-002', DATE '2026-02-14', 'J-01', 1, 36 UNION ALL
  SELECT 'P-001', DATE '2026-06-03', 'J-02', 1, 24 UNION ALL
  SELECT 'P-003', DATE '2026-07-22', 'J-03', 0, 0 UNION ALL
  SELECT 'P-004', DATE '2026-09-05', 'J-02', 1, 18
) c
JOIN persona_detenida p ON p.codigo = c.per
JOIN asalto a ON a.persona_id = p.id AND a.fecha = c.fecha
JOIN juez j ON j.clave_interna = c.juez;

-- Usuarios (contraseña: clave123, guardada con BCrypt)
INSERT IGNORE INTO usuario (tipo, nombre_usuario, password, vigilante_id) VALUES
 ('INVESTIGADOR', 'investigador1', '$2a$10$cYiiIxCpUz6eww8SjOO5xetl9SXQawz2cr1nu5MM1sZ3b4ly72Em.', NULL);
INSERT IGNORE INTO usuario (tipo, nombre_usuario, password, vigilante_id)
SELECT 'VIGILANTE', 'vigilante1', '$2a$10$cYiiIxCpUz6eww8SjOO5xetl9SXQawz2cr1nu5MM1sZ3b4ly72Em.', id
FROM vigilante WHERE codigo = 'V-001';
