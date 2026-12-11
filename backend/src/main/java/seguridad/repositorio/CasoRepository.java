package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Caso;
import java.util.List;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface CasoRepository extends JpaRepository<Caso, Long> {

    List<Caso> findByAsaltoPersonaId(Long personaId);
    boolean existsByAsaltoId(Long asaltoId);
}
