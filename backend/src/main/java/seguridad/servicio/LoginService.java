package seguridad.servicio;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import seguridad.excepcion.CredencialesInvalidasException;
import seguridad.excepcion.UsuarioBloqueadoException;
import seguridad.modelo.Usuario;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Login: valida usuario y contraseña (BCrypt) y devuelve un JWT.
 * Contra fuerza bruta: después de 5 intentos fallidos el usuario queda bloqueado 5 minutos.
 */
@Service
public class LoginService {

    private static final int MAX_INTENTOS = 5;
    private static final Duration BLOQUEO = Duration.ofMinutes(5);

    /** Intentos fallidos por usuario. ConcurrentHashMap porque llegan pedidos al mismo tiempo. */
    private final Map<String, Intentos> fallidos = new ConcurrentHashMap<>();

    private final UsuarioService usuarioService;
    private final PasswordEncoder encoder;
    private final TokenService tokenService;

    public LoginService(UsuarioService usuarioService, PasswordEncoder encoder, TokenService tokenService) {
        this.usuarioService = usuarioService;
        this.encoder = encoder;
        this.tokenService = tokenService;
    }

    public Map<String, Object> ingresar(String nombreUsuario, String password) {
        Intentos intentos = fallidos.get(nombreUsuario);
        if (intentos != null && intentos.estaBloqueado()) {
            throw new UsuarioBloqueadoException("Demasiados intentos fallidos. Probá de nuevo en unos minutos.");
        }

        Usuario usuario = buscar(nombreUsuario);
        if (usuario == null || !encoder.matches(password, usuario.getPassword())) {
            fallidos.computeIfAbsent(nombreUsuario, k -> new Intentos()).sumarFallo();
            // Mismo mensaje si no existe el usuario o si la contraseña está mal: no damos pistas
            throw new CredencialesInvalidasException("Usuario o contraseña incorrectos");
        }

        fallidos.remove(nombreUsuario); // login correcto: se reinicia el contador
        return Map.of("token", tokenService.generar(usuario),
                      "minutos", tokenService.getMinutos(),
                      "nombreUsuario", usuario.getNombreUsuario(),
                      "rol", usuario.getRol());
    }

    private Usuario buscar(String nombreUsuario) {
        try {
            return usuarioService.buscarPorNombre(nombreUsuario);
        } catch (UsernameNotFoundException e) {
            return null;
        }
    }

    /** Cuenta los fallos de un usuario y hasta cuándo está bloqueado. */
    private static class Intentos {
        private int cantidad;
        private Instant bloqueadoHasta;

        synchronized void sumarFallo() {
            cantidad++;
            if (cantidad >= MAX_INTENTOS) {
                bloqueadoHasta = Instant.now().plus(BLOQUEO);
                cantidad = 0;
            }
        }

        synchronized boolean estaBloqueado() {
            return bloqueadoHasta != null && Instant.now().isBefore(bloqueadoHasta);
        }
    }
}
