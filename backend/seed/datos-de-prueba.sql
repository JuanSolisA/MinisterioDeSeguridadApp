-- Datos de prueba: organismos públicos de Argentina y sus sedes.
-- Cómo usarlo: phpMyAdmin > base ministerio_seguridad > pestaña SQL > pegar todo > Continuar.
-- Requisito: haber levantado el backend al menos una vez (crea las tablas y el usuario admin).
--
-- ATENCIÓN: primero BORRA todos los datos de prueba anteriores (los de bancos incluidos).
-- Solo se conservan los usuarios administradores (admin / admin123).
-- Se puede correr las veces que quieras: siempre deja la base igual.
--
-- Usuarios nuevos (contraseña de todos: clave123)
--   investigador1, investigador2  -> consultan todo
--   vigilante1 (vigilante V-001), vigilante2 (vigilante V-004) -> ven solo su información
--
-- Los domicilios son de ejemplo.

SET NAMES utf8mb4;

-- ---------- 1. Limpiar (en orden: primero lo que depende de otra tabla) ----------
DELETE FROM caso;
DELETE FROM asalto;
DELETE FROM persona_detenida;
DELETE FROM banda;
DELETE FROM contratacion;
DELETE FROM usuario WHERE tipo <> 'ADMINISTRADOR';
DELETE FROM vigilante;
DELETE FROM sucursal;
DELETE FROM entidad;
DELETE FROM juez;

-- ---------- 2. Entidades (organismos públicos) ----------
INSERT INTO entidad (codigo, domicilio_central) VALUES
 ('ANSES',   'Av. Paseo Colón 329, CABA'),
 ('ARCA',    'Hipólito Yrigoyen 370, CABA'),
 ('MSALUD',  'Av. 9 de Julio 1925, CABA'),
 ('MEDUC',   'Pizzurno 935, CABA'),
 ('MJUSTIC', 'Sarmiento 329, CABA');

-- ---------- 3. Sucursales (sedes / delegaciones) ----------
INSERT INTO sucursal (codigo, domicilio, cantidad_empleados, entidad_id)
SELECT s.codigo, s.domicilio, s.empleados, e.id FROM (
  SELECT 'ANSES-01' codigo, 'Av. Rivadavia 6800, Flores, CABA' domicilio, 35 empleados, 'ANSES' ent UNION ALL
  SELECT 'ANSES-02', 'Av. Cabildo 2240, Belgrano, CABA',          28, 'ANSES' UNION ALL
  SELECT 'ANSES-03', 'Av. Hipólito Yrigoyen 8700, Lomas de Zamora', 40, 'ANSES' UNION ALL
  SELECT 'ARCA-01',  'Av. Corrientes 4100, Almagro, CABA',        22, 'ARCA' UNION ALL
  SELECT 'ARCA-02',  'Calle 7 N° 1050, La Plata',                 30, 'ARCA' UNION ALL
  SELECT 'ARCA-03',  'Bv. San Juan 520, Córdoba',                 26, 'ARCA' UNION ALL
  SELECT 'SALUD-01', 'Av. Belgrano 1450, Montserrat, CABA',       18, 'MSALUD' UNION ALL
  SELECT 'SALUD-02', 'Av. Pellegrini 1300, Rosario',              15, 'MSALUD' UNION ALL
  SELECT 'EDUC-01',  'Av. Santa Fe 3200, Palermo, CABA',          20, 'MEDUC' UNION ALL
  SELECT 'EDUC-02',  'San Martín 1100, Mendoza',                  12, 'MEDUC' UNION ALL
  SELECT 'JUST-01',  'Av. de Mayo 1100, CABA',                    25, 'MJUSTIC' UNION ALL
  SELECT 'JUST-02',  'Av. Colón 300, Mar del Plata',              14, 'MJUSTIC'
) s JOIN entidad e ON e.codigo = s.ent;

-- ---------- 4. Vigilantes ----------
INSERT INTO vigilante (codigo, edad) VALUES
 ('V-001', 35), ('V-002', 42), ('V-003', 28), ('V-004', 51), ('V-005', 30),
 ('V-006', 46), ('V-007', 24), ('V-008', 39), ('V-009', 57), ('V-010', 33);

-- ---------- 5. Contrataciones (un vigilante en varias sedes, de distintos organismos) ----------
INSERT INTO contratacion (vigilante_id, sucursal_id, fecha, con_arma)
SELECT v.id, s.id, c.fecha, c.arma FROM (
  SELECT 'V-001' vig, 'ANSES-01' suc, DATE '2026-02-02' fecha, 1 arma UNION ALL
  SELECT 'V-001', 'ARCA-01',  DATE '2026-03-09', 0 UNION ALL
  SELECT 'V-001', 'SALUD-01', DATE '2026-05-15', 1 UNION ALL
  SELECT 'V-002', 'ANSES-02', DATE '2026-02-10', 1 UNION ALL
  SELECT 'V-002', 'ANSES-03', DATE '2026-04-21', 1 UNION ALL
  SELECT 'V-003', 'EDUC-01',  DATE '2026-03-01', 0 UNION ALL
  SELECT 'V-004', 'ARCA-02',  DATE '2026-01-12', 1 UNION ALL
  SELECT 'V-004', 'JUST-01',  DATE '2026-06-30', 1 UNION ALL
  SELECT 'V-005', 'ANSES-01', DATE '2026-07-07', 0 UNION ALL
  SELECT 'V-006', 'ARCA-03',  DATE '2026-03-18', 1 UNION ALL
  SELECT 'V-007', 'SALUD-02', DATE '2026-08-04', 0 UNION ALL
  SELECT 'V-008', 'JUST-02',  DATE '2026-09-01', 1 UNION ALL
  SELECT 'V-008', 'EDUC-02',  DATE '2026-10-13', 0 UNION ALL
  SELECT 'V-009', 'ANSES-03', DATE '2026-05-05', 1 UNION ALL
  SELECT 'V-010', 'ARCA-01',  DATE '2026-11-02', 0
) c
JOIN vigilante v ON v.codigo = c.vig
JOIN sucursal s ON s.codigo = c.suc;

-- ---------- 6. Bandas ----------
INSERT INTO banda (numero, cantidad_miembros) VALUES (1, 4), (2, 3), (3, 6), (4, 5);

-- ---------- 7. Personas detenidas (algunas sin banda) ----------
INSERT INTO persona_detenida (codigo, nombre_completo, banda_id)
SELECT p.codigo, p.nombre, b.id FROM (
  SELECT 'P-001' codigo, 'Carlos Gómez' nombre, 1 banda UNION ALL
  SELECT 'P-002', 'Miguel Fernández',  1 UNION ALL
  SELECT 'P-003', 'Lucía Martínez',    2 UNION ALL
  SELECT 'P-004', 'Jorge Ramírez',     NULL UNION ALL
  SELECT 'P-005', 'Diego Sosa',        3 UNION ALL
  SELECT 'P-006', 'Pablo Herrera',     NULL UNION ALL
  SELECT 'P-007', 'Sofía Acosta',      3 UNION ALL
  SELECT 'P-008', 'Martín Ledesma',    4 UNION ALL
  SELECT 'P-009', 'Rocío Benítez',     4 UNION ALL
  SELECT 'P-010', 'Hernán Quiroga',    NULL
) p LEFT JOIN banda b ON b.numero = p.banda;

-- ---------- 8. Jueces ----------
INSERT INTO juez (clave_interna, nombre, anios_servicio) VALUES
 ('J-01', 'Ana Pérez',        12),
 ('J-02', 'Roberto Díaz',     20),
 ('J-03', 'Marta Suárez',      7),
 ('J-04', 'Gustavo Castillo', 15),
 ('J-05', 'Silvina Ortiz',     4);

-- ---------- 9. Asaltos ----------
-- P-001 asaltó 3 sedes; ANSES-01 fue asaltada por 3 personas (dos el mismo día).
INSERT INTO asalto (persona_id, sucursal_id, fecha)
SELECT p.id, s.id, a.fecha FROM (
  SELECT 'P-001' per, 'ANSES-01' suc, DATE '2026-02-14' fecha UNION ALL
  SELECT 'P-002', 'ANSES-01', DATE '2026-02-14' UNION ALL
  SELECT 'P-001', 'ARCA-01',  DATE '2026-06-03' UNION ALL
  SELECT 'P-001', 'EDUC-01',  DATE '2026-09-19' UNION ALL
  SELECT 'P-003', 'ARCA-02',  DATE '2026-07-22' UNION ALL
  SELECT 'P-004', 'ANSES-03', DATE '2026-09-05' UNION ALL
  SELECT 'P-005', 'SALUD-01', DATE '2026-10-11' UNION ALL
  SELECT 'P-007', 'SALUD-01', DATE '2026-10-11' UNION ALL
  SELECT 'P-006', 'JUST-01',  DATE '2026-04-28' UNION ALL
  SELECT 'P-008', 'ARCA-03',  DATE '2026-08-16' UNION ALL
  SELECT 'P-009', 'ARCA-03',  DATE '2026-08-16' UNION ALL
  SELECT 'P-008', 'SALUD-02', DATE '2026-11-03' UNION ALL
  SELECT 'P-010', 'ANSES-01', DATE '2026-12-01' UNION ALL
  SELECT 'P-002', 'JUST-02',  DATE '2026-12-10'
) a
JOIN persona_detenida p ON p.codigo = a.per
JOIN sucursal s ON s.codigo = a.suc;

-- ---------- 10. Casos judiciales ----------
-- P-001: 3 delitos con 3 jueces distintos. Hay absueltos (0 meses).
-- Los asaltos de P-010 y el segundo de P-002 todavía no tienen caso (están en investigación).
INSERT INTO caso (asalto_id, juez_id, condenado, meses_condena)
SELECT a.id, j.id, c.condenado, c.meses FROM (
  SELECT 'P-001' per, DATE '2026-02-14' fecha, 'J-01' juez, 1 condenado, 48 meses UNION ALL
  SELECT 'P-002', DATE '2026-02-14', 'J-01', 1, 36 UNION ALL
  SELECT 'P-001', DATE '2026-06-03', 'J-02', 1, 24 UNION ALL
  SELECT 'P-001', DATE '2026-09-19', 'J-04', 0, 0  UNION ALL
  SELECT 'P-003', DATE '2026-07-22', 'J-03', 0, 0  UNION ALL
  SELECT 'P-004', DATE '2026-09-05', 'J-02', 1, 18 UNION ALL
  SELECT 'P-005', DATE '2026-10-11', 'J-05', 1, 30 UNION ALL
  SELECT 'P-007', DATE '2026-10-11', 'J-05', 1, 30 UNION ALL
  SELECT 'P-006', DATE '2026-04-28', 'J-03', 1, 12 UNION ALL
  SELECT 'P-008', DATE '2026-08-16', 'J-04', 1, 60 UNION ALL
  SELECT 'P-009', DATE '2026-08-16', 'J-01', 0, 0  UNION ALL
  SELECT 'P-008', DATE '2026-11-03', 'J-02', 1, 40
) c
JOIN persona_detenida p ON p.codigo = c.per
JOIN asalto a ON a.persona_id = p.id AND a.fecha = c.fecha
JOIN juez j ON j.clave_interna = c.juez;

-- ---------- 11. Usuarios (contraseña: clave123, guardada con BCrypt) ----------
INSERT INTO usuario (tipo, nombre_usuario, password, vigilante_id) VALUES
 ('INVESTIGADOR', 'investigador1', '$2a$10$Motl02Gc3m/Z5Y2OOLsfReypaKEIKDkBX6NGu4pQQ5QHptWj7Id62', NULL),
 ('INVESTIGADOR', 'investigador2', '$2a$10$Motl02Gc3m/Z5Y2OOLsfReypaKEIKDkBX6NGu4pQQ5QHptWj7Id62', NULL);
INSERT INTO usuario (tipo, nombre_usuario, password, vigilante_id)
SELECT 'VIGILANTE', 'vigilante1', '$2a$10$Motl02Gc3m/Z5Y2OOLsfReypaKEIKDkBX6NGu4pQQ5QHptWj7Id62', id FROM vigilante WHERE codigo = 'V-001';
INSERT INTO usuario (tipo, nombre_usuario, password, vigilante_id)
SELECT 'VIGILANTE', 'vigilante2', '$2a$10$Motl02Gc3m/Z5Y2OOLsfReypaKEIKDkBX6NGu4pQQ5QHptWj7Id62', id FROM vigilante WHERE codigo = 'V-004';
