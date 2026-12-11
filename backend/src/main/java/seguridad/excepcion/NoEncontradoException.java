package seguridad.excepcion;

/** Se lanza cuando se busca algo por id y no existe. El controller la convierte en HTTP 404. */
public class NoEncontradoException extends RuntimeException {
    public NoEncontradoException(String mensaje) { super(mensaje); }
}
