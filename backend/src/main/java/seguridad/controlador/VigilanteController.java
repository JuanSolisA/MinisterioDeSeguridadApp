package seguridad.controlador;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import seguridad.dto.Requests.ContratacionRequest;
import seguridad.dto.Requests.VigilanteRequest;
import seguridad.modelo.Contratacion;
import seguridad.modelo.Vigilante;
import seguridad.servicio.VigilanteService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class VigilanteController {

    private final VigilanteService servicio;

    public VigilanteController(VigilanteService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/vigilantes")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Vigilante> listar() {
        return servicio.listar();
    }

    @GetMapping("/vigilantes/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public Vigilante buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @PostMapping("/vigilantes")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Vigilante crear(@Valid @RequestBody VigilanteRequest datos) {
        return servicio.crear(datos);
    }

    @GetMapping("/vigilantes/{id}/contrataciones")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Contratacion> contrataciones(@PathVariable Long id) {
        return servicio.contratacionesDe(id);
    }

    @PostMapping("/contrataciones")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Contratacion contratar(@Valid @RequestBody ContratacionRequest datos) {
        return servicio.contratar(datos);
    }
}
