package seguridad.servicio;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import seguridad.dto.Requests.UsuarioRequest;
import seguridad.excepcion.DatoInvalidoException;
import seguridad.excepcion.NoEncontradoException;
import seguridad.modelo.*;
import seguridad.repositorio.UsuarioRepository;

import java.util.List;

/**
 * Usuarios del sistema. Implementa UserDetailsService (la interfaz estándar de Spring Security
 * para buscar un usuario y su rol). El login con JWT está en LoginService.
 */
@Service
public class UsuarioService implements UserDetailsService {

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final VigilanteService vigilanteService;
    private final String adminInicial;
    private final String passwordInicial;

    public UsuarioService(UsuarioRepository usuarios, PasswordEncoder encoder, VigilanteService vigilanteService,
                          @Value("${app.admin.usuario}") String adminInicial,
                          @Value("${app.admin.password}") String passwordInicial) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.vigilanteService = vigilanteService;
        this.adminInicial = adminInicial;
        this.passwordInicial = passwordInicial;
    }

    @Override
    public UserDetails loadUserByUsername(String nombreUsuario) {
        Usuario u = buscarPorNombre(nombreUsuario);
        // El rol se transforma en una "authority" ROLE_ADMINISTRADOR, ROLE_INVESTIGADOR o ROLE_VIGILANTE
        return new User(u.getNombreUsuario(), u.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + u.getRol().name())));
    }

    public Usuario buscarPorNombre(String nombreUsuario) {
        return usuarios.findByNombreUsuario(nombreUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("No existe el usuario " + nombreUsuario));
    }

    public List<Usuario> listar() {
        return usuarios.findAll();
    }

    /** Crea un usuario del tipo pedido (polimorfismo: se guarda como Usuario). */
    @Transactional
    public Usuario crear(UsuarioRequest datos) {
        if (usuarios.existsByNombreUsuario(datos.nombreUsuario())) {
            throw new DatoInvalidoException("Ya existe el usuario " + datos.nombreUsuario());
        }
        String hash = encoder.encode(datos.password());
        Usuario nuevo = switch (datos.rol()) {
            case ADMINISTRADOR -> new Administrador(datos.nombreUsuario(), hash);
            case INVESTIGADOR -> new Investigador(datos.nombreUsuario(), hash);
            case VIGILANTE -> {
                if (datos.vigilanteId() == null) {
                    throw new DatoInvalidoException("Un usuario vigilante necesita vigilanteId");
                }
                yield new UsuarioVigilante(datos.nombreUsuario(), hash, vigilanteService.buscar(datos.vigilanteId()));
            }
            case CHUSMA -> new Chusma(datos.nombreUsuario(), hash);
        };
        return usuarios.save(nuevo);
    }

    /** si no hay usuarios, se crea un administrador. */
    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void crearAdministradorInicial() {
        if (usuarios.count() == 0) {
            usuarios.save(new Administrador(adminInicial, encoder.encode(passwordInicial)));
        }
    }

    public Vigilante vigilanteDe(String nombreUsuario) {
        if (buscarPorNombre(nombreUsuario) instanceof UsuarioVigilante uv) {
            return uv.getVigilante();
        }
        throw new NoEncontradoException("El usuario no es un vigilante");
    }
}
