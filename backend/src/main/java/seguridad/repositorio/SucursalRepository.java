package seguridad.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import seguridad.modelo.Sucursal;
import java.util.List;

/** Spring Data genera la implementación: save, findAll, findById, deleteById, etc. */
public interface SucursalRepository extends JpaRepository<Sucursal, Long> {

    List<Sucursal> findByEntidadId(Long entidadId);
    boolean existsByCodigo(String codigo);
}
