package seguridad.servicio;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import seguridad.dto.Requests.JuezRequest;
import seguridad.excepcion.DatoInvalidoException;
import seguridad.excepcion.NoEncontradoException;
import seguridad.modelo.Juez;
import seguridad.repositorio.JuezRepository;

@Service
public class JuezService {

    private final JuezRepository jueces;

    public JuezService(JuezRepository jueces) {
        this.jueces = jueces;
    }

    public List<Juez> listar() {
        return jueces.findAll();
    }

    public Juez buscar(Long id) {
        return jueces.findById(id)
                .orElseThrow(() -> new NoEncontradoException("No existe el juez " + id));
    }

    @Transactional
    public Juez crear(JuezRequest datos) {
        if (jueces.existsByClaveInterna(datos.claveInterna())) {
            throw new DatoInvalidoException("Ya existe un juez con clave " + datos.claveInterna());

        }
        Juez nuevo = new Juez(datos.claveInterna(), datos.nombre(), datos.aniosServicio());
        return jueces.save(nuevo);

    }

}
