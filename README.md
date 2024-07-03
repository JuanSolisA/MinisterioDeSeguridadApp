# Sistema de Ministerio de Seguridad

Este proyecto es un sistema de gestión para el Ministerio del Interior sobre la seguridad en diversas entidades. El sistema permite administrar entidades, sucursales, vigilantes, asaltos y jueces, proporcionando funcionalidades específicas para diferentes tipos de usuarios: administradores, vigilantes e investigadores.

## Funcionalidades

### Administrador
- Agregar entidades
- Agregar sucursales a una entidad
- Contratar vigilantes para una sucursal
- Registrar asaltos en una sucursal
- Consultar entidades
- Consultar usuarios
- Consultar sucursales de una entidad
- Consultar asaltos en una sucursal
- Agregar jueces
- Consultar jueces
- Registrar casos judiciales

### Vigilante
- Consultar su propia información

### Investigador
- Consultar entidades
- Consultar usuarios
- Consultar sucursales de una entidad
- Consultar asaltos en una sucursal
- Consultar jueces

## Requisitos

- Java 8 o superior

## Estructura del Proyecto

El proyecto está estructurado en varios paquetes que contienen las clases necesarias para las diferentes funcionalidades del sistema.

seguridad/
├── AdministradorUsuario.java
├── Asalto.java
├── Banda.java
├── Caso.java
├── Entidad.java
├── EntradaSalida.java
├── InvestigadorUsuario.java
├── Juez.java
├── PersonaDetenida.java
├── Sucursal.java
├── Sistema.java
├── Usuario.java
├── Vigilante.java
└── VigilanteUsuario.java


## Instalación y Ejecución

1. **Clonar el repositorio**:
    ```sh
    git clone https://github.com/JuanSolisA/MinisterioDeSeguridadApp.git
    cd MinisterioDeSeguridadApp
    ```

2. **Compilar el proyecto**:
    ```sh
    javac -d build/classes src/seguridad/*.java
    ```

3. **Ejecutar el proyecto**:
    ```sh
    java -cp build/classes seguridad.Sistema
    ```

## Uso

### Primera Ejecución

La primera vez que se ejecuta el sistema, se va a solicitar el ingreso de un usuario y contraseña para crear un administrador. Este administrador va a ser el encargado de configurar el sistema agregando entidades, sucursales, vigilantes y jueces.

### Menú de Opciones

Dependiendo del tipo de usuario que inicie sesión, el sistema va a mostrar un menú con las opciones disponibles para ese usuario. El administrador va a tener acceso a todas las funcionalidades, mientras que los vigilantes e investigadores van a tener acceso limitado a las funcionalidades de consulta.

### Persistencia de Datos

El sistema utiliza serialización para guardar y cargar el estado del sistema en un archivo llamado sistema.txt. Cada vez que se realiza una operación de modificación (como agregar una entidad o registrar un asalto), el sistema guarda automáticamente el estado actualizado en este archivo.

## Contribuciones

Las contribuciones son bienvenidas. Por favor, abrí un issue para discutir los cambios que te gustaría realizar.


## Contacto

Si tienes preguntas o comentarios sobre el proyecto, no dudes en ponerte en contacto con nosotros:

- Mandame un mail --> [Juan Solis](mailto:juan.solis.trabajo@gmail.com)
- Revisa más proyectos en mi GitHub --> [JuanSolisA](https://github.com/JuanSolisA)

