package seguridad.controlador;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import seguridad.dto.Requests.*;
import seguridad.modelo.*;
import seguridad.servicio.DelitoService;

import java.util.List;

/** Endpoints de bandas, personas detenidas, asaltos y casos. */
@RestController
@RequestMapping("/api")
public class DelitoController {

    private final DelitoService servicio;

    public DelitoController(DelitoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/bandas")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Banda> bandas() {
        return servicio.listarBandas();
    }

    @PostMapping("/bandas")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Banda crearBanda(@Valid @RequestBody BandaRequest datos) {
        return servicio.crearBanda(datos);
    }

    @PutMapping("/bandas/{id}/miembros")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Banda editarMiembros(@PathVariable Long id, @Valid @RequestBody MiembrosRequest datos) {
        return servicio.actualizarMiembros(id, datos);
    }

    @GetMapping("/personas")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<PersonaDetenida> personas() {
        return servicio.listarPersonas();
    }

    @GetMapping("/personas/{id}")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public PersonaDetenida persona(@PathVariable Long id) {
        return servicio.buscarPersona(id);
    }

    @PostMapping("/personas")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public PersonaDetenida crearPersona(@Valid @RequestBody PersonaRequest datos) {
        return servicio.crearPersona(datos);
    }

    /** Ej: /api/asaltos?sucursalId=3  o  /api/asaltos?personaId=5 */
    @GetMapping("/asaltos")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Asalto> asaltos(@RequestParam(required = false) Long sucursalId,
                                @RequestParam(required = false) Long personaId) {
        return servicio.listarAsaltos(sucursalId, personaId);
    }

    @PostMapping("/asaltos")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Asalto registrarAsalto(@Valid @RequestBody AsaltoRequest datos) {
        return servicio.registrarAsalto(datos);
    }

    @GetMapping("/casos")
    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'INVESTIGADOR','CHUSMA')")
    public List<Caso> casos(@RequestParam(required = false) Long personaId) {
        return servicio.listarCasos(personaId);
    }

    @PostMapping("/casos")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Caso registrarCaso(@Valid @RequestBody CasoRequest datos) {
        return servicio.registrarCaso(datos);
    }
    
    @PutMapping("/casos/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public Caso editarCaso(@PathVariable Long id, @Valid @RequestBody CasoEdicionRequest datos){
        return servicio.editarCaso(id, datos);
    }
    
}
