package seguridad.controlador;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import seguridad.dto.Requests.UsuarioRequest;
import seguridad.modelo.Usuario;
import seguridad.modelo.Vigilante;
import seguridad.servicio.UsuarioService;
import seguridad.servicio.VigilanteService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final VigilanteService vigilanteService;

    public UsuarioController(UsuarioService usuarioService, VigilanteService vigilanteService) {
        this.usuarioService = usuarioService;
        this.vigilanteService = vigilanteService;
    }

    /** Lo usa el front para el login: si las credenciales están bien, devuelve quién es y su rol. */
    @GetMapping("/yo")
    public Map<String, Object> yo(Authentication auth) {
        Usuario u = usuarioService.buscarPorNombre(auth.getName());
        return Map.of("nombreUsuario", u.getNombreUsuario(), "rol", u.getRol());
    }

    /** El vigilante solo puede consultar su propia información. */
    @GetMapping("/mi-informacion")
    @PreAuthorize("hasRole('VIGILANTE')")
    public Map<String, Object> miInformacion(Authentication auth) {
        Vigilante v = usuarioService.vigilanteDe(auth.getName());
        return Map.of("vigilante", v, "contrataciones", vigilanteService.contratacionesDe(v.getId()));
    }

    @GetMapping("/usuarios")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    @PostMapping("/usuarios")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Usuario crear(@Valid @RequestBody UsuarioRequest datos) {
        return usuarioService.crear(datos);
    }
}
