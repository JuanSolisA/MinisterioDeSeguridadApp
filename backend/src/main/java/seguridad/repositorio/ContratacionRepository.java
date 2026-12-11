package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Contratacion;
import java.util.List;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface ContratacionRepository extends JpaRepository<Contratacion, Long> {

    List<Contratacion> findByVigilanteId(Long vigilanteId);
    List<Contratacion> findBySucursalId(Long sucursalId);
}
