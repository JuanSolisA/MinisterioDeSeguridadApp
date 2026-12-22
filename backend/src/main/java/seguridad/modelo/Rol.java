package seguridad.modelo;

/**
 * Los tres tipos de usuario que pide la consigna.
 */
public enum Rol {
    ADMINISTRADOR, // administra todo
    INVESTIGADOR, // consulta todo
    VIGILANTE, // solo consulta su información
    CHUSMA,
}
