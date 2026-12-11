package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Banda;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface BandaRepository extends JpaRepository<Banda, Long> {

    boolean existsByNumero(int numero);
}
