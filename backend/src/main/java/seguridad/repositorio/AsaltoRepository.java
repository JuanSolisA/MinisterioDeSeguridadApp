package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Asalto;
import java.util.List;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface AsaltoRepository extends JpaRepository<Asalto, Long> {

    List<Asalto> findBySucursalId(Long sucursalId);
    List<Asalto> findByPersonaId(Long personaId);
}
