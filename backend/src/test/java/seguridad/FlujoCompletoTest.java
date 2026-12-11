package seguridad;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import seguridad.dto.Requests.*;
import seguridad.excepcion.DatoInvalidoException;
import seguridad.modelo.*;
import seguridad.repositorio.JuezRepository;
import seguridad.servicio.DelitoService;
import seguridad.servicio.EntidadService;
import seguridad.servicio.VigilanteService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/** Recorre el caso de uso completo contra una base en memoria (H2). */
@SpringBootTest
@Transactional
class FlujoCompletoTest {

    @Autowired EntidadService entidades;
    @Autowired VigilanteService vigilantes;
    @Autowired DelitoService delitos;
    @Autowired JuezRepository jueces;

    @Test
    void unVigilanteEnDosSucursalesYUnaPersonaConDosJuecesDistintos() {
        Entidad banco = entidades.crear(new EntidadRequest("BNA", "Bartolomé Mitre 326"));
        Sucursal s1 = entidades.agregarSucursal(banco.getId(), new SucursalRequest("BNA-01", "Rivadavia 100", 20));
        Sucursal s2 = entidades.agregarSucursal(banco.getId(), new SucursalRequest("BNA-02", "Corrientes 200", 15));

        Vigilante v = vigilantes.crear(new VigilanteRequest("V1", 35));
        vigilantes.contratar(new ContratacionRequest(v.getId(), s1.getId(), LocalDate.of(2026, 1, 10), true));
        vigilantes.contratar(new ContratacionRequest(v.getId(), s2.getId(), LocalDate.of(2026, 2, 5), false));
        assertEquals(2, vigilantes.contratacionesDe(v.getId()).size());

        Banda banda = delitos.crearBanda(new BandaRequest(7, 4));
        PersonaDetenida p = delitos.crearPersona(new PersonaRequest("P1", "Juan Pérez", banda.getId()));
        Asalto a1 = delitos.registrarAsalto(new AsaltoRequest(p.getId(), s1.getId(), LocalDate.of(2026, 3, 1)));
        Asalto a2 = delitos.registrarAsalto(new AsaltoRequest(p.getId(), s2.getId(), LocalDate.of(2026, 4, 1)));

        Juez j1 = jueces.save(new Juez("J1", "Dra. Gómez", 12));
        Juez j2 = jueces.save(new Juez("J2", "Dr. Ruiz", 5));
        delitos.registrarCaso(new CasoRequest(a1.getId(), j1.getId(), true, 36));
        delitos.registrarCaso(new CasoRequest(a2.getId(), j2.getId(), false, 99));

        assertEquals(2, delitos.listarCasos(p.getId()).size());
        assertEquals(0, delitos.listarCasos(p.getId()).get(1).getMesesCondena());
        assertThrows(DatoInvalidoException.class,
                () -> delitos.registrarCaso(new CasoRequest(a1.getId(), j2.getId(), true, 1)));
        assertThrows(DatoInvalidoException.class,
                () -> entidades.crear(new EntidadRequest("BNA", "otra")));
    }
}
