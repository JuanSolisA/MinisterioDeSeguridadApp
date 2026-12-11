package seguridad.controlador;

import org.springframework.web.bind.annotation.*;
import seguridad.modelo.Contratacion;
import seguridad.modelo.Sucursal;
import seguridad.servicio.EntidadService;
import seguridad.servicio.VigilanteService;

import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final EntidadService entidadService;
    private final VigilanteService vigilanteService;

    public SucursalController(EntidadService entidadService, VigilanteService vigilanteService) {
        this.entidadService = entidadService;
        this.vigilanteService = vigilanteService;
    }

    @GetMapping
    public List<Sucursal> listar() {
        return entidadService.listarTodasLasSucursales();
    }

    @GetMapping("/{id}/contrataciones")
    public List<Contratacion> contrataciones(@PathVariable Long id) {
        entidadService.buscarSucursal(id);
        return vigilanteService.contratacionesDeSucursal(id);
    }
}
