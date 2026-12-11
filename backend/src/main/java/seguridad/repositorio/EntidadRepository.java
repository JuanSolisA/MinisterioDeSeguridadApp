package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Entidad;
import java.util.Optional;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface EntidadRepository extends JpaRepository<Entidad, Long> {

    Optional<Entidad> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
}
