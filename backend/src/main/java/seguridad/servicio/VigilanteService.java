package seguridad.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import seguridad.dto.Requests.ContratacionRequest;
import seguridad.dto.Requests.VigilanteRequest;
import seguridad.excepcion.DatoInvalidoException;
import seguridad.excepcion.NoEncontradoException;
import seguridad.modelo.Contratacion;
import seguridad.modelo.Sucursal;
import seguridad.modelo.Vigilante;
import seguridad.repositorio.ContratacionRepository;
import seguridad.repositorio.VigilanteRepository;

import java.util.List;

/** Lógica de vigilantes y de sus contrataciones en sucursales. */
@Service
public class VigilanteService {

    private final VigilanteRepository vigilantes;
    private final ContratacionRepository contrataciones;
    private final EntidadService entidadService;

    public VigilanteService(VigilanteRepository vigilantes, ContratacionRepository contrataciones,
                            EntidadService entidadService) {
        this.vigilantes = vigilantes;
        this.contrataciones = contrataciones;
        this.entidadService = entidadService;
    }

    public List<Vigilante> listar() {
        return vigilantes.findAll();
    }

    public Vigilante buscar(Long id) {
        return vigilantes.findById(id)
                .orElseThrow(() -> new NoEncontradoException("No existe el vigilante " + id));
    }

    @Transactional
    public Vigilante crear(VigilanteRequest datos) {
        if (vigilantes.existsByCodigo(datos.codigo())) {
            throw new DatoInvalidoException("Ya existe un vigilante con código " + datos.codigo());
        }
        return vigilantes.save(new Vigilante(datos.codigo(), datos.edad()));
    }

    /** Contrata a un vigilante YA EXISTENTE para una sucursal en una fecha. */
    @Transactional
    public Contratacion contratar(ContratacionRequest datos) {
        Vigilante vigilante = buscar(datos.vigilanteId());
        Sucursal sucursal = entidadService.buscarSucursal(datos.sucursalId());
        return contrataciones.save(new Contratacion(vigilante, sucursal, datos.fecha(), datos.conArma()));
    }

    public List<Contratacion> contratacionesDe(Long vigilanteId) {
        buscar(vigilanteId);
        return contrataciones.findByVigilanteId(vigilanteId);
    }

    public List<Contratacion> contratacionesDeSucursal(Long sucursalId) {
        return contrataciones.findBySucursalId(sucursalId);
    }
}
