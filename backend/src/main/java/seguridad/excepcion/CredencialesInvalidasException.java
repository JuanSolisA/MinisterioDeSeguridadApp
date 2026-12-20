package seguridad.excepcion;

/** Usuario o contraseña incorrectos en el login. Se convierte en HTTP 401. */
public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException(String mensaje) { super(mensaje); }
}
