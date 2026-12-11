package seguridad.excepcion;

/** Se lanza cuando los datos no son válidos (por ejemplo, un código repetido). Se convierte en HTTP 400. */
public class DatoInvalidoException extends RuntimeException {
    public DatoInvalidoException(String mensaje) { super(mensaje); }
}
