package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Vigilante;
import java.util.Optional;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface VigilanteRepository extends JpaRepository<Vigilante, Long> {

    Optional<Vigilante> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
}
