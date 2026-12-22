# Sistema de Ministerio de Seguridad

Trabajo práctico final de Programación II. Es un sistema para llevar el registro de las entidades y sus sucursales, los vigilantes que contratan, los asaltos que sufren y los casos judiciales de las personas detenidas.

El backend está hecho en Java con Spring Boot, el frontend en React y los datos se guardan en MySQL.

## Usuarios

- Administrador: consulta y carga todo (entidades, sucursales, vigilantes, contrataciones, bandas, personas detenidas, asaltos, casos, jueces y usuarios). También puede editar los casos y la cantidad de miembros de una banda.
- Investigador: ve lo mismo que el administrador, pero no puede modificar nada.
- Vigilante: solo ve su propia información.
- Chusma: puede mirar todo pero no cargar ni editar nada, igual que el investigador. Es el rol que me pidieron agregar en el examen final.

## Tecnologías

- Java 21 y Spring Boot 4.1
- Spring Data JPA / Hibernate para la base de datos
- Spring Security para el login con JWT y los permisos de cada rol
- React 19 con Vite
- MySQL (usé el que viene con XAMPP)

## Cómo levantarlo

Hace falta tener instalado Java 21, Node (yo usé la versión 24) y XAMPP. Maven no, porque el proyecto trae `mvnw`.

```sh
git clone https://github.com/JuanSolisA/MinisterioDeSeguridadApp.git
cd MinisterioDeSeguridadApp
```

### 1. Base de datos

Prender MySQL desde el panel de XAMPP. La base `ministerio_seguridad` y las tablas se crean solas la primera vez que arranca el backend.

Por defecto se conecta a `localhost:3306` con el usuario `root` sin contraseña. Si tu MySQL está configurado distinto, se cambia en `backend/src/main/resources/application.properties` o con las variables de entorno `DB_HOST`, `DB_PORT`, `DB_USER` y `DB_PASS`.

### 2. Backend

```sh
cd backend
./mvnw spring-boot:run
```

En Windows es `.\mvnw spring-boot:run`. Queda en http://localhost:8080.

### 3. Frontend

En otra terminal, desde la carpeta del proyecto:

```sh
cd frontend
npm install
npm run dev
```

Después entrar a http://localhost:5173 con `admin` / `admin123`. Ese usuario se crea solo cuando la base está vacía.

### 4. Datos de prueba (opcional)

Para no cargar todo a mano está `backend/seed/datos-de-prueba.sql`. Con el backend ya levantado una vez, abrir phpMyAdmin (hay que prender también Apache en XAMPP), entrar a la base `ministerio_seguridad` y pegar el contenido en la pestaña SQL.

Ojo que el script borra lo que haya cargado antes, menos los administradores. Agrega estos usuarios, todos con la contraseña `clave123`:

| Usuario | Rol |
|---|---|
| `investigador1`, `investigador2` | Investigador |
| `vigilante1`, `vigilante2` | Vigilante |

## Carpetas

- `backend/`: la API en Java. Está separada en `controlador`, `servicio`, `repositorio` y `modelo`.
- `frontend/`: las pantallas en React.
- `postman/`: colección para probar la API con Postman.
- `DS2/`: diagramas UML.
- `src/`, `nbproject/` y `build.xml`: la primera versión del trabajo, que era por consola y guardaba los datos en un archivo. La dejé como referencia, no hace falta para correr la actual.

## Tests

```sh
cd backend
./mvnw test
```

Usan una base H2 en memoria, así que se pueden correr sin tener MySQL prendido.

## Contacto

Juan Solis: [juan.solis.trabajo@gmail.com](mailto:juan.solis.trabajo@gmail.com) / [JuanSolisA](https://github.com/JuanSolisA)
