package seguridad.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import seguridad.dto.Requests.EntidadRequest;
import seguridad.dto.Requests.SucursalRequest;
import seguridad.excepcion.DatoInvalidoException;
import seguridad.excepcion.NoEncontradoException;
import seguridad.modelo.Entidad;
import seguridad.modelo.Sucursal;
import seguridad.repositorio.EntidadRepository;
import seguridad.repositorio.SucursalRepository;

import java.util.List;

/** Lógica de negocio de entidades y sus sucursales. */
@Service
public class EntidadService {

    private final EntidadRepository entidades;
    private final SucursalRepository sucursales;

    // Spring "inyecta" los repositorios por el constructor
    public EntidadService(EntidadRepository entidades, SucursalRepository sucursales) {
        this.entidades = entidades;
        this.sucursales = sucursales;
    }

    public List<Entidad> listar() {
        return entidades.findAll();
    }

    public Entidad buscar(Long id) {
        return entidades.findById(id)
                .orElseThrow(() -> new NoEncontradoException("No existe la entidad " + id));
    }

    @Transactional
    public Entidad crear(EntidadRequest datos) {
        if (entidades.existsByCodigo(datos.codigo())) {
            throw new DatoInvalidoException("Ya existe una entidad con código " + datos.codigo());
        }
        return entidades.save(new Entidad(datos.codigo(), datos.domicilioCentral()));
    }

    public List<Sucursal> listarSucursales(Long entidadId) {
        buscar(entidadId);
        return sucursales.findByEntidadId(entidadId);
    }

    public List<Sucursal> listarTodasLasSucursales() {
        return sucursales.findAll();
    }

    public Sucursal buscarSucursal(Long id) {
        return sucursales.findById(id)
                .orElseThrow(() -> new NoEncontradoException("No existe la sucursal " + id));
    }

    @Transactional
    public Sucursal agregarSucursal(Long entidadId, SucursalRequest datos) {
        Entidad entidad = buscar(entidadId);
        if (sucursales.existsByCodigo(datos.codigo())) {
            throw new DatoInvalidoException("Ya existe una sucursal con código " + datos.codigo());
        }
        return sucursales.save(new Sucursal(datos.codigo(), datos.domicilio(), datos.cantidadEmpleados(), entidad));
    }
}
