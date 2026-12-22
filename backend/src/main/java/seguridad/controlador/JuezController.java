package seguridad.controlador;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import seguridad.dto.Requests.JuezRequest;
import seguridad.modelo.Juez;
import seguridad.servicio.JuezService;

@RestController
@RequestMapping("/api/jueces")
public class JuezController {

    private final JuezService servicio;

    public JuezController(JuezService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Juez> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public Juez buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Juez crear(@Valid @RequestBody JuezRequest datos) {
        return servicio.crear(datos);
    }
}