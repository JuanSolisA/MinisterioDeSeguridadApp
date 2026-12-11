package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.PersonaDetenida;
import java.util.Optional;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface PersonaDetenidaRepository extends JpaRepository<PersonaDetenida, Long> {

    Optional<PersonaDetenida> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
}
