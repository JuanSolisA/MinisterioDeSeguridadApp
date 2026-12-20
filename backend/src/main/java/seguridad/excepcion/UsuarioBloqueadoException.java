package seguridad.excepcion;

/** Demasiados intentos fallidos de login. Se convierte en HTTP 429 (Too Many Requests). */
public class UsuarioBloqueadoException extends RuntimeException {
    public UsuarioBloqueadoException(String mensaje) { super(mensaje); }
}
