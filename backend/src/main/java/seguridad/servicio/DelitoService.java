package seguridad.servicio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import seguridad.dto.Requests.*;
import seguridad.excepcion.DatoInvalidoException;
import seguridad.excepcion.NoEncontradoException;
import seguridad.modelo.*;
import seguridad.repositorio.*;

import java.util.List;

/** Lógica de bandas, personas detenidas, asaltos y casos judiciales. */
@Service
public class DelitoService {

    private final BandaRepository bandas;
    private final PersonaDetenidaRepository personas;
    private final AsaltoRepository asaltos;
    private final CasoRepository casos;
    private final JuezRepository jueces;
    private final EntidadService entidadService;

    public DelitoService(BandaRepository bandas, PersonaDetenidaRepository personas, AsaltoRepository asaltos,
                         CasoRepository casos, JuezRepository jueces, EntidadService entidadService) {
        this.bandas = bandas;
        this.personas = personas;
        this.asaltos = asaltos;
        this.casos = casos;
        this.jueces = jueces;
        this.entidadService = entidadService;
    }

    // ---------- Bandas ----------

    public List<Banda> listarBandas() {
        return bandas.findAll();
    }

    @Transactional
    public Banda crearBanda(BandaRequest datos) {
        if (bandas.existsByNumero(datos.numero())) {
            throw new DatoInvalidoException("Ya existe la banda número " + datos.numero());
        }
        return bandas.save(new Banda(datos.numero(), datos.cantidadMiembros()));
    }

    @Transactional
    public Banda actualizarMiembros(Long id, MiembrosRequest datos) {
        Banda banda = buscarBanda(id);
        banda.setCantidadMiembros(datos.cantidadMiembros());
        return bandas.save(banda);
    }

    private Banda buscarBanda(Long id) {
        return bandas.findById(id).orElseThrow(() -> new NoEncontradoException("No existe la banda " + id));
    }

    // ---------- Personas detenidas ----------

    public List<PersonaDetenida> listarPersonas() {
        return personas.findAll();
    }

    public PersonaDetenida buscarPersona(Long id) {
        return personas.findById(id).orElseThrow(() -> new NoEncontradoException("No existe la persona " + id));
    }

    @Transactional
    public PersonaDetenida crearPersona(PersonaRequest datos) {
        if (personas.existsByCodigo(datos.codigo())) {
            throw new DatoInvalidoException("Ya existe una persona con código " + datos.codigo());
        }
        Banda banda = datos.bandaId() == null ? null : buscarBanda(datos.bandaId());
        return personas.save(new PersonaDetenida(datos.codigo(), datos.nombreCompleto(), banda));
    }

    // ---------- Asaltos ----------

    /** Si se pasa una sucursal, filtra por ella; si no, devuelve todos. */
    public List<Asalto> listarAsaltos(Long sucursalId, Long personaId) {
        if (sucursalId != null) return asaltos.findBySucursalId(sucursalId);
        if (personaId != null) return asaltos.findByPersonaId(personaId);
        return asaltos.findAll();
    }

    /** Registra un asalto de una persona YA EXISTENTE (no se duplica la persona). */
    @Transactional
    public Asalto registrarAsalto(AsaltoRequest datos) {
        PersonaDetenida persona = buscarPersona(datos.personaId());
        Sucursal sucursal = entidadService.buscarSucursal(datos.sucursalId());
        return asaltos.save(new Asalto(persona, sucursal, datos.fecha()));
    }

    // ---------- Casos judiciales ----------

    public List<Caso> listarCasos(Long personaId) {
        return personaId == null ? casos.findAll() : casos.findByAsaltoPersonaId(personaId);
    }

    @Transactional
    public Caso registrarCaso(CasoRequest datos) {
        Asalto asalto = asaltos.findById(datos.asaltoId())
                .orElseThrow(() -> new NoEncontradoException("No existe el asalto " + datos.asaltoId()));
        if (casos.existsByAsaltoId(asalto.getId())) {
            throw new DatoInvalidoException("Ese asalto ya tiene un caso registrado");
        }
        Juez juez = jueces.findById(datos.juezId())
                .orElseThrow(() -> new NoEncontradoException("No existe el juez " + datos.juezId()));
        return casos.save(new Caso(asalto, juez, datos.condenado(), datos.mesesCondena()));
    }
    
    @Transactional
    public Caso editarCaso(Long id, CasoEdicionRequest datos){
        Caso caso = casos.findById(id).orElseThrow(() -> new NoEncontradoException("No existe el caso " + id));
        Juez juez = jueces.findById(datos.juezId()).orElseThrow(() -> new NoEncontradoException("No existe el juez " + datos.juezId()));
        caso.actualizar(juez, datos.condenado(), datos.mesesCondena());
        return casos.save(caso);
      
    }
    
    
}
