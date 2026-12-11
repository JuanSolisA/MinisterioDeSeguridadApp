package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Juez;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface JuezRepository extends JpaRepository<Juez, Long> {

    boolean existsByClaveInterna(String claveInterna);
}
