package seguridad.controlador;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import seguridad.dto.Requests.EntidadRequest;
import seguridad.dto.Requests.SucursalRequest;
import seguridad.modelo.Entidad;
import seguridad.modelo.Sucursal;
import seguridad.servicio.EntidadService;

import java.util.List;

/** Endpoints REST de entidades y sucursales. Recibe y devuelve JSON. */
@RestController
@RequestMapping("/api/entidades")
public class EntidadController {

    private final EntidadService servicio;

    public EntidadController(EntidadService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Entidad> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Entidad buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entidad crear(@Valid @RequestBody EntidadRequest datos) {
        return servicio.crear(datos);
    }

    @GetMapping("/{id}/sucursales")
    public List<Sucursal> sucursales(@PathVariable Long id) {
        return servicio.listarSucursales(id);
    }

    @PostMapping("/{id}/sucursales")
    @ResponseStatus(HttpStatus.CREATED)
    public Sucursal agregarSucursal(@PathVariable Long id, @Valid @RequestBody SucursalRequest datos) {
        return servicio.agregarSucursal(id, datos);
    }
}
