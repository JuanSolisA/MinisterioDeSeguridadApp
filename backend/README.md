# Backend - Ministerio de Seguridad

API REST en Java 21 con Spring Boot. Usa **Spring Data JPA (Hibernate)** para guardar los datos en MySQL/MariaDB (XAMPP).

## Cómo levantarlo en una sola PC

1. Abrir el panel de XAMPP y prender **MySQL**.
2. En esta carpeta:
   ```
   mvnw.cmd spring-boot:run
   ```
   (en Linux/Mac: `./mvnw spring-boot:run`)
3. La API queda en `http://localhost:8080/api/...`. La base `ministerio_seguridad` y sus tablas se crean solas.

## Configuración por variables de entorno

| Variable       | Para qué                          | Valor por defecto        |
|----------------|-----------------------------------|--------------------------|
| `DB_HOST`      | IP de la PC con XAMPP             | `localhost`              |
| `DB_PORT`      | Puerto de MySQL                   | `3306`                   |
| `DB_NAME`      | Nombre de la base                 | `ministerio_seguridad`   |
| `DB_USER`      | Usuario de MySQL                  | `root`                   |
| `DB_PASS`      | Contraseña de MySQL               | (vacía)                  |
| `SERVER_PORT`  | Puerto del backend                | `8080`                   |
| `FRONT_ORIGIN` | URL del front permitida por CORS  | `http://localhost:5173`  |

Ejemplo en Windows (PowerShell), con la base en otra PC:
```
$env:DB_HOST="192.168.1.10"; $env:DB_USER="app"; $env:DB_PASS="app123"; $env:FRONT_ORIGIN="http://192.168.1.30:5173"
.\mvnw.cmd spring-boot:run
```

## Endpoints

| Método | Ruta                                   | Qué hace                         |
|--------|----------------------------------------|----------------------------------|
| GET    | `/api/entidades`                       | Lista entidades                  |
| POST   | `/api/entidades`                       | Crea entidad                     |
| GET    | `/api/entidades/{id}/sucursales`       | Sucursales de una entidad        |
| POST   | `/api/entidades/{id}/sucursales`       | Agrega sucursal                  |
| GET    | `/api/sucursales`                      | Todas las sucursales             |
| GET    | `/api/sucursales/{id}/contrataciones`  | Vigilantes contratados           |
| GET    | `/api/vigilantes`                      | Lista vigilantes                 |
| POST   | `/api/vigilantes`                      | Crea vigilante                   |
| GET    | `/api/vigilantes/{id}/contrataciones`  | Contrataciones de un vigilante   |
| POST   | `/api/contrataciones`                  | Contrata vigilante en sucursal   |
| GET    | `/api/bandas`                          | Lista bandas                     |
| POST   | `/api/bandas`                          | Crea banda                       |
| GET    | `/api/personas`                        | Lista personas detenidas         |
| POST   | `/api/personas`                        | Crea persona (bandaId opcional)  |
| GET    | `/api/asaltos?sucursalId=&personaId=`  | Lista asaltos (con filtro)       |
| POST   | `/api/asaltos`                         | Registra asalto                  |
| GET    | `/api/casos?personaId=`                | Lista casos judiciales           |
| POST   | `/api/casos`                           | Registra caso de un asalto       |

## Estructura

```
seguridad/
  modelo/        clases @Entity (cada una es una tabla)
  repositorio/   interfaces JpaRepository (acceso a la base)
  servicio/      reglas de negocio (validaciones, relaciones)
  controlador/   endpoints REST (JSON)
  dto/           datos que llegan del front
  excepcion/     errores -> respuestas HTTP
  config/        CORS
```
